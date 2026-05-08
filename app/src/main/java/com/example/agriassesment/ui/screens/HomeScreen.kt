package com.example.agriassesment.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.agriassesment.ui.theme.AGRIASSESMENTTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onScanClick: () -> Unit,
    onPreventionClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var showVetDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("ShambaDoc", style = MaterialTheme.typography.titleLarge)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                modifier = Modifier.size(12.dp),
                                tint = Color.Gray
                            )
                            Text(
                                "Kiambu County",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = "Alerts", 
                            tint = Color(0xFFD32F2F)
                        )
                    }
                    IconButton(onClick = onLogoutClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "Logout"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // FMD Alert Banner
            item {
                Card(
                    onClick = onPreventionClick,
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFD32F2F)),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "🔴 FMD OUTBREAK: 8 cases reported in Githunguri this week. Tap to learn prevention.",
                            color = Color.White,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Scan Button
            item {
                Button(
                    onClick = onScanClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp),
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                ) {
                    Icon(imageVector = Icons.Default.CameraAlt, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Scan Animal for Disease", fontSize = 18.sp)
                }
            }

            // My Herd Health
            item {
                Text("My Herd Health", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    HerdCard("5 Cows", "🟢 4 Healthy\n🔴 1 Sick", Modifier.weight(1f))
                    HerdCard("12 Goats", "🟢 All Healthy", Modifier.weight(1f))
                    Card(
                        modifier = Modifier
                            .weight(0.8f)
                            .height(100.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Add Animal +", textAlign = TextAlign.Center)
                        }
                    }
                }
            }

            // Community Alerts
            item {
                Text("Community Alerts", style = MaterialTheme.typography.titleMedium)
            }

            items(listOf(
                "FMD case reported 5km away - 2hrs ago",
                "Lumpy Skin Disease trend rising in your area"
            )) { alert ->
                ListItem(
                    headlineContent = { Text(alert) },
                    leadingContent = { Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFFF8F00)) }
                )
            }

            // Talk to Vet
            item {
                OutlinedButton(
                    onClick = { showVetDialog = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Talk to Vet for 20 KES")
                }
            }
        }

        if (showVetDialog) {
            AlertDialog(
                onDismissRequest = { showVetDialog = false },
                confirmButton = {
                    TextButton(onClick = { showVetDialog = false }) {
                        Text("Sawa")
                    }
                },
                title = { Text("M-Pesa Payment") },
                text = { Text("Coming soon: M-Pesa payment integration.") }
            )
        }
    }
}

@Composable
fun HerdCard(title: String, status: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(100.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.Center) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(status, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    AGRIASSESMENTTheme {
        HomeScreen(onScanClick = {}, onPreventionClick = {}, onLogoutClick = {})
    }
}
