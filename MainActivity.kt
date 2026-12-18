package com.akashai.creative

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AkashAiApp() }
    }
}

@Composable
fun AkashAiApp() {
    var prompt by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("ছবি বা ভিডিও বেছে নিয়ে নির্দেশনা লিখুন।") }
    MaterialTheme {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("AKASH AI", style = MaterialTheme.typography.headlineLarge)
            Text("AI Photo & Video Studio", style = MaterialTheme.typography.titleMedium)
            Text("Photo Editor", style = MaterialTheme.typography.titleLarge)
            Text("Video Editor", style = MaterialTheme.typography.titleLarge)
            Text("Photo to Video", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(value = prompt, onValueChange = { prompt = it },
                label = { Text("আপনার এডিট নির্দেশনা লিখুন") }, modifier = Modifier.fillMaxWidth(),
                minLines = 3)
            Button(onClick = { status = if (prompt.isBlank()) "আগে এডিট নির্দেশনা লিখুন।" else "প্রজেক্ট প্রস্তুত। বাস্তব AI এডিটিং চালু করতে AI সার্ভিস সংযোগ প্রয়োজন।" },
                modifier = Modifier.fillMaxWidth()) { Text("Prepare Edit") }
            Text(status)
            Text("My Projects  •  Settings")
            Text("নোট: এটি প্রাথমিক UI প্রজেক্ট। এখনো AI generation বা cloud history যুক্ত নেই।")
        }
    }
}
