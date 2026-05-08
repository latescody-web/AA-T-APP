package com.example.agriassesment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.agriassesment.data.DiseaseRepository

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DiagnosisResultScreen(caseId: String, onBackClick: () -> Unit) {
    val animalCase = DiseaseRepository.mockCases.find { it.id == caseId } ?: DiseaseRepository.mockCases[0]
    
    val severityColor = when (animalCase.severity) {
        "Severe" -> Color(0xFFD32F2F)
        "Moderate" -> Color(0xFFFF8F00)
        else -> Color(0xFF2E7D32)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diagnosis Result") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
            // Header Info
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = severityColor.copy(alpha = 0.1f))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = animalCase.diagnosis,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = severityColor
                            )
                            Badge(containerColor = severityColor) {
                                Text(animalCase.severity, color = Color.White, modifier = Modifier.padding(4.dp))
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Confidence: ${animalCase.confidence}%",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            "${animalCase.animalId} • ${animalCase.date}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            }

            // Symptoms
            item {
                Text("Symptoms Detected", style = MaterialTheme.typography.titleMedium)
            }
            item {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    animalCase.symptoms.forEach { symptom ->
                        SuggestionChip(
                            onClick = { },
                            label = { Text(symptom) },
                            colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color.White)
                        )
                    }
                }
            }

            // Treatment Steps
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            "Hatua za Kuchukua (Steps to Take)",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF2E7D32)
                        )
                        Spacer(Modifier.height(8.dp))
                        animalCase.treatment.forEachIndexed { index, step ->
                            Row(Modifier.padding(vertical = 4.dp)) {
                                Text("${index + 1}. ", fontWeight = FontWeight.Bold)
                                Text(step)
                            }
                        }
                    }
                }
            }

            // Spread Risk
            item {
                ListItem(
                    headlineContent = { Text("Risk of Spread") },
                    supportingContent = { Text(animalCase.spreadRisk) },
                    leadingContent = { Icon(Icons.Default.Warning, contentDescription = null, tint = severityColor) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                )
            }

            // Photos taken
            item {
                Text("Photos Taken", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    animalCase.photos.forEach { _ ->
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .background(Color.LightGray, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Image, contentDescription = null, tint = Color.Gray)
                        }
                    }
                }
            }

            // Actions
            item {
                Spacer(Modifier.height(16.dp))
                if (animalCase.vetNeeded) {
                    Button(
                        onClick = { /* navigate to vets */ },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Contact Local Vet Immediately")
                    }
                }
                
                OutlinedButton(
                    onClick = onBackClick,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Done / Maliza")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FlowRow(
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    content: @Composable FlowRowScope.() -> Unit
) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
        verticalArrangement = verticalArrangement,
        content = content
    )
}
