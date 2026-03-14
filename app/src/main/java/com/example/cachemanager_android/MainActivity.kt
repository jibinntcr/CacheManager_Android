package com.example.cachemanager_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cachemanager_android.ui.theme.CacheManager_AndroidTheme
import java.io.File

// Professional Neutral Colors
val DarkBlue = Color(0xFF1A237E)
val AccentRed = Color(0xFFD32F2F)
val LightGray = Color(0xFFF5F5F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CacheManager_AndroidTheme {
                CacheManagerDemo()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CacheManagerDemo() {
    val context = LocalContext.current
    var userInput by remember { mutableStateOf("") }
    var cachedData by remember { mutableStateOf("No cached data available.") }
    var statusText by remember { mutableStateOf("Ready") }
    val cacheFileName = "temp_data.txt"

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Cache Manager Demo", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DarkBlue)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(LightGray)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Temporary Storage Management", style = MaterialTheme.typography.titleMedium, color = DarkBlue)

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = userInput,
                onValueChange = { userInput = it },
                label = { Text("Enter temporary content") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Row 1: Save and Read
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = {
                        if (userInput.isNotBlank()) {
                            try {
                                val file = File(context.cacheDir, cacheFileName)
                                file.writeText(userInput)
                                userInput = ""
                                statusText = "Saved to cacheDir"
                            } catch (e: Exception) {
                                statusText = "Save failed"
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = DarkBlue)
                ) {
                    Text("Cache Data")
                }

                Button(
                    onClick = {
                        try {
                            val file = File(context.cacheDir, cacheFileName)
                            if (file.exists()) {
                                cachedData = file.readText()
                                statusText = "Cache read success"
                            } else {
                                cachedData = "Cache file not found."
                            }
                        } catch (e: Exception) {
                            statusText = "Read failed"
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = DarkBlue)
                ) {
                    Text("Read Cache")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Logic: DELETE BUTTON
            Button(
                onClick = {
                    try {
                        val file = File(context.cacheDir, cacheFileName)
                        if (file.exists()) {
                            val deleted = file.delete() // Deletes the file from cacheDir
                            if (deleted) {
                                cachedData = "Cache cleared."
                                statusText = "File deleted successfully"
                            } else {
                                statusText = "Deletion failed"
                            }
                        } else {
                            statusText = "No file to delete"
                        }
                    } catch (e: Exception) {
                        statusText = "Error during deletion"
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Clear Cache File")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Status: $statusText", fontWeight = FontWeight.Bold, color = DarkBlue, modifier = Modifier.align(Alignment.Start))

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier.fillMaxWidth().heightIn(min = 120.dp),
                color = Color.White,
                shape = RoundedCornerShape(12.dp),
                shadowElevation = 2.dp
            ) {
                Text(
                    text = cachedData,
                    modifier = Modifier.padding(16.dp),
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                    fontSize = 14.sp
                )
            }
        }
    }
}