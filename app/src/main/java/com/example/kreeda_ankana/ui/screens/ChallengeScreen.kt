package com.example.kreeda_ankana.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreeda_ankana.data.model.ChallengePost
import com.example.kreeda_ankana.data.model.Team
import com.example.kreeda_ankana.ui.viewmodel.ChallengeViewModel

@Composable
fun ChallengeScreen(viewModel: ChallengeViewModel, myTeam: Team?) {
    val challenges by viewModel.challenges.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Post Challenge")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(text = "Challenge Board", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            items(challenges) { post ->
                ChallengeItem(post, viewModel, myTeam)
            }
        }
    }

    if (showAddDialog) {
        AddChallengeDialog(
            onDismiss = { showAddDialog = false },
            onPost = { message ->
                viewModel.postChallenge(message, myTeam)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun ChallengeItem(post: ChallengePost, viewModel: ChallengeViewModel, myTeam: Team?) {
    val replies by viewModel.getReplies(post.id).collectAsState()
    var replyText by remember { mutableStateOf("") }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = post.teamName, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(text = post.sportType, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = post.message)
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            
            replies.forEach { reply ->
                Text(text = "${reply.teamName}: ${reply.message}", fontSize = 14.sp)
            }
            
            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                TextField(
                    value = replyText,
                    onValueChange = { replyText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Reply...") },
                    maxLines = 1
                )
                TextButton(onClick = {
                    if (replyText.isNotBlank()) {
                        viewModel.replyToChallenge(post.id, replyText, myTeam)
                        replyText = ""
                    }
                }) {
                    Text("Send")
                }
            }
        }
    }
}

@Composable
fun AddChallengeDialog(onDismiss: () -> Unit, onPost: (String) -> Unit) {
    var message by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Challenge") },
        text = {
            TextField(
                value = message,
                onValueChange = { message = it },
                label = { Text("What's your challenge?") }
            )
        },
        confirmButton = {
            Button(onClick = { if (message.isNotBlank()) onPost(message) }) {
                Text("Post")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
