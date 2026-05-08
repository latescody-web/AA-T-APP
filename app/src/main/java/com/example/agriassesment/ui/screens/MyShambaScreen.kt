package com.example.agriassesment.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.agriassesment.Model.Animal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyShambaScreen(viewModel: AnimalViewModel) {
    val animals by viewModel.allAnimals.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("My Shamba / Mifugo Yangu") }) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = Color(0xFF2E7D32)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Animal", tint = Color.White)
            }
        }
    ) { padding ->
        if (animals.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No animals added yet. Tap + to add.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "Your Animals (Wanyama Wako)",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                items(animals) { animal ->
                    val isSick = animal.condition.contains("Sick", ignoreCase = true)
                    ListItem(
                        headlineContent = { Text("ID: ${animal.id} (${animal.species})") },
                        supportingContent = { Text("Last scan: ${animal.lastScan}") },
                        leadingContent = {
                            if (animal.imageUri != null) {
                                AsyncImage(
                                    model = animal.imageUri,
                                    contentDescription = null,
                                    modifier = Modifier.size(56.dp).background(Color.LightGray, RoundedCornerShape(8.dp)),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    Icons.Default.Pets,
                                    contentDescription = null,
                                    tint = if (isSick) Color(0xFFD32F2F) else Color(0xFF2E7D32),
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        },
                        trailingContent = {
                            Text(
                                animal.condition,
                                color = if (isSick) Color(0xFFD32F2F) else Color(0xFF2E7D32),
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddAnimalDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { animal ->
                viewModel.addAnimal(animal)
                showAddDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddAnimalDialog(onDismiss: () -> Unit, onConfirm: (Animal) -> Unit) {
    var id by remember { mutableStateOf("") }
    var species by remember { mutableStateOf("") }
    var condition by remember { mutableStateOf("") }
    var lastScan by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> imageUri = uri }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Add New Animal", style = MaterialTheme.typography.headlineSmall)

                OutlinedTextField(value = id, onValueChange = { id = it }, label = { Text("Animal ID (e.g. Cow #5)") })
                OutlinedTextField(value = species, onValueChange = { species = it }, label = { Text("Species (e.g. Cow, Goat)") })
                OutlinedTextField(value = condition, onValueChange = { condition = it }, label = { Text("Condition (e.g. Healthy, Sick)") })
                OutlinedTextField(value = lastScan, onValueChange = { lastScan = it }, label = { Text("Recent Scan (e.g. Today)") })

                Button(
                    onClick = { galleryLauncher.launch("image/*") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Icon(Icons.Default.Image, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(if (imageUri == null) "Select Image" else "Image Selected")
                }

                if (imageUri != null) {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = null,
                        modifier = Modifier.size(100.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) { Text("Cancel") }
                    Button(
                        onClick = {
                            if (id.isNotBlank()) {
                                onConfirm(Animal(id, species, condition, lastScan, imageUri?.toString()))
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                    ) {
                        Text("Save")
                    }
                }
            }
        }
    }
}
