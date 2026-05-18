package com.example.kreeda_ankana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kreeda_ankana.data.local.AppDatabase
import com.example.kreeda_ankana.data.repository.SportsRepository
import com.example.kreeda_ankana.ui.screens.*
import com.example.kreeda_ankana.ui.theme.KreedaAnkanaTheme
import com.example.kreeda_ankana.ui.viewmodel.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(this)
        val repository = SportsRepository(database.teamDao(), database.matchResultDao())
        val factory = ViewModelFactory(repository)

        setContent {
            KreedaAnkanaTheme {
                MainApp(factory)
            }
        }
    }
}

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Booking : Screen("booking", "Book Slot", Icons.Default.DateRange)
    object Challenges : Screen("challenges", "Challenges", Icons.AutoMirrored.Filled.Send)
    object ScoreWall : Screen("score_wall", "Score Wall", Icons.AutoMirrored.Filled.List)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@Composable
fun MainApp(factory: ViewModelFactory) {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Home,
        Screen.Booking,
        Screen.Challenges,
        Screen.ScoreWall,
        Screen.Profile
    )

    // Common ViewModels or state
    val profileViewModel: ProfileViewModel = viewModel(factory = factory)
    val myTeam by profileViewModel.myTeam.collectAsState()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToBooking = { navController.navigate(Screen.Booking.route) },
                    onNavigateToChallenges = { navController.navigate(Screen.Challenges.route) }
                )
            }
            composable(Screen.Booking.route) {
                val bookingViewModel: BookingViewModel = viewModel(factory = factory)
                BookingScreen(bookingViewModel, myTeam)
            }
            composable(Screen.Challenges.route) {
                val challengeViewModel: ChallengeViewModel = viewModel(factory = factory)
                ChallengeScreen(challengeViewModel, myTeam)
            }
            composable(Screen.ScoreWall.route) {
                val scoreWallViewModel: ScoreWallViewModel = viewModel(factory = factory)
                ScoreWallScreen(scoreWallViewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(profileViewModel)
            }
        }
    }
}
