package com.example.agriassesment.data

import com.example.agriassesment.R

data class AnimalCase(
    val id: String,
    val animalType: String, // "Cow", "Goat", "Sheep"
    val animalId: String, // "Cow #3"
    val date: String,
    val diagnosis: String,
    val confidence: Int, // 0-100
    val severity: String, // "Mild", "Moderate", "Severe"
    val symptoms: List<String>,
    val photos: List<Int>, // Use drawable placeholders
    val treatment: List<String>,
    val spreadRisk: String,
    val vetNeeded: Boolean
)

data class Vet(
    val id: String,
    val name: String,
    val specialty: String,
    val rating: Double,
    val distance: String,
    val location: String,
    val phone: String,
    val available: Boolean
)

object DiseaseRepository {
    // Note: R.drawable.xxx will fail to compile if images are missing.
    // Using android.R.drawable placeholders for safety in this environment.
    val mockCases = listOf(
        AnimalCase(
            id = "1",
            animalType = "Cow",
            animalId = "Cow #5",
            date = "4 May 2026",
            diagnosis = "Foot and Mouth Disease",
            confidence = 91,
            severity = "Severe",
            symptoms = listOf("Blisters on tongue", "Lameness", "Excess salivation", "Fever"),
            photos = listOf(android.R.drawable.ic_menu_camera, android.R.drawable.ic_menu_gallery),
            treatment = listOf("Isolate immediately", "Disinfect shed with soda ash", "Contact vet - notifiable disease"),
            spreadRisk = "Very High - spreads via air, saliva, vehicles",
            vetNeeded = true
        ),
        AnimalCase(
            id = "2",
            animalType = "Goat",
            animalId = "Goat #12",
            date = "1 May 2026",
            diagnosis = "Orf - Not FMD",
            confidence = 78,
            severity = "Mild",
            symptoms = listOf("Scabs on lips", "No lameness", "Eating normally"),
            photos = listOf(android.R.drawable.ic_menu_camera),
            treatment = listOf("Apply iodine", "Separate from herd", "Usually heals in 4 weeks"),
            spreadRisk = "Moderate - direct contact only",
            vetNeeded = false
        )
    )

    val mockVets = listOf(
        Vet("1", "Dr. Wanjiku Kamau", "Livestock", 4.8, "1.2km", "Kiambu Town", "0712345678", true),
        Vet("2", "Dr. John Mutua", "Govt Vet Officer", 4.6, "3.5km", "Githunguri Sub-County", "0723456789", true),
        Vet("3", "Githunguri Vet Clinic", "Clinic", 4.9, "4.1km", "Githunguri", "0734567890", false)
    )
}
