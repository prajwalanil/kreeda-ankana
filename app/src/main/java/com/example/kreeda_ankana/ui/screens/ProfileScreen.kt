package com.example.kreeda_ankana.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreeda_ankana.ui.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel) {
    val myTeam by viewModel.myTeam.collectAsState()

    var name by remember(myTeam) { mutableStateOf(myTeam?.name ?: "") }
    var village by remember(myTeam) { mutableStateOf(myTeam?.village ?: "") }
    var captain by remember(myTeam) { mutableStateOf(myTeam?.captain ?: "") }
    var sport by remember(myTeam) { mutableStateOf(myTeam?.sportPreference ?: "") }
    var contact by remember(myTeam) { mutableStateOf(myTeam?.contactNumber ?: "") }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Team Profile", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        TextField(value = name, onValueChange = { name = it }, label = { Text("Team Name") }, modifier = Modifier.fillMaxWidth())
        TextField(value = village, onValueChange = { village = it }, label = { Text("Village Name") }, modifier = Modifier.fillMaxWidth())
        TextField(value = captain, onValueChange = { captain = it }, label = { Text("Captain Name") }, modifier = Modifier.fillMaxWidth())
        TextField(value = sport, onValueChange = { sport = it }, label = { Text("Preferred Sport (e.g. Volleyball)") }, modifier = Modifier.fillMaxWidth())
        TextField(value = contact, onValueChange = { contact = it }, label = { Text("Contact Number") }, modifier = Modifier.fillMaxWidth())

        Button(
            onClick = { viewModel.saveProfile(name, village, captain, sport, contact) },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text("Save Profile")
        }
        
        if (myTeam != null) {
            Text(text = "Profile Saved!", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        }
    }
}
