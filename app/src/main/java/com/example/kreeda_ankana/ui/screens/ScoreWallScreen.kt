package com.example.kreeda_ankana.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreeda_ankana.data.model.MatchResult
import com.example.kreeda_ankana.ui.viewmodel.ScoreWallViewModel

@Composable
fun ScoreWallScreen(viewModel: ScoreWallViewModel) {
    val results by viewModel.results.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            Button(onClick = { showAddDialog = true }) {
                Text("Post Result")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(text = "Score Wall", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            items(results) { result ->
                MatchResultItem(result)
            }
        }
    }

    if (showAddDialog) {
        AddMatchResultDialog(
            onDismiss = { showAddDialog = false },
            onPost = { teamA, teamB, sA, sB, sport, winner ->
                viewModel.postResult(teamA, teamB, sA, sB, sport, winner)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun MatchResultItem(result: MatchResult) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = result.sportType, fontSize = 12.sp, color = Color.Gray)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = result.teamA, fontWeight = FontWeight.Bold)
                    Text(text = result.scoreA.toString(), fontSize = 24.sp)
                }
                Text(text = "VS", fontWeight = FontWeight.ExtraBold)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = result.teamB, fontWeight = FontWeight.Bold)
                    Text(text = result.scoreB.toString(), fontSize = 24.sp)
                }
            }
            Text(
                text = "Winner: ${result.winner}",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(text = result.date, fontSize = 10.sp, modifier = Modifier.align(Alignment.End))
        }
    }
}

@Composable
fun AddMatchResultDialog(onDismiss: () -> Unit, onPost: (String, String, Int, Int, String, String) -> Unit) {
    var teamA by remember { mutableStateOf("") }
    var teamB by remember { mutableStateOf("") }
    var scoreA by remember { mutableStateOf("0") }
    var scoreB by remember { mutableStateOf("0") }
    var sport by remember { mutableStateOf("") }
    var winner by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Post Match Result") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TextField(value = teamA, onValueChange = { teamA = it }, label = { Text("Team A") })
                TextField(value = teamB, onValueChange = { teamB = it }, label = { Text("Team B") })
                TextField(value = scoreA, onValueChange = { scoreA = it }, label = { Text("Score A") })
                TextField(value = scoreB, onValueChange = { scoreB = it }, label = { Text("Score B") })
                TextField(value = sport, onValueChange = { sport = it }, label = { Text("Sport") })
                TextField(value = winner, onValueChange = { winner = it }, label = { Text("Winner") })
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onPost(teamA, teamB, scoreA.toIntOrNull() ?: 0, scoreB.toIntOrNull() ?: 0, sport, winner)
                }
            ) {
                Text("Post")
            }
        }
    )
}
