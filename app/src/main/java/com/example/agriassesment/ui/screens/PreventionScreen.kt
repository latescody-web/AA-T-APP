package com.example.agriassesment.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PreventionScreen(onBackClick: () -> Unit) {
    val preventionSteps = listOf(
        "Isolate new animals for 2 weeks before joining the herd.",
        "Restrict movement of people and vehicles during outbreaks.",
        "Disinfect footwear and equipment with soda ash solution.",
        "Vaccinate animals every 6 months as advised by your local vet.",
        "Report any suspicious blisters or lameness immediately.",
        "Keep cattle, goats, and sheep separate if possible."
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("FMD Prevention Tips") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    "Kinga ni bora kuliko tiba (Prevention is better than cure)",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )
            }

            items(preventionSteps) { step ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                ) {
                    Row(Modifier.padding(16.dp)) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32))
                        Spacer(Modifier.width(12.dp))
                        Text(step, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
            
            item {
                Spacer(Modifier.height(24.dp))
                Text(
                    "FMD is a highly contagious viral disease. It spreads through air, saliva, and contaminated feed.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}
