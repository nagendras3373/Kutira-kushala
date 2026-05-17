package com.mindmatrix.kutirakushala.data.models

data class Business(
    val id: String = "",
    val name: String = "",
    val ownerId: String = "",
    val skillArea: String = "",
    val location: String = "",
    val description: String = "",
    val dailyCapacity: String = "",
    val contactNumber: String = "",
    val availabilityStatus: String = "Ready to take orders", // "Ready", "Available this week", "Full"
    val profileImageUrl: String = "",
    val workplaceImages: List<String> = emptyList(),
    val imageResId: Int? = null
)

data class Product(
    val id: String = "",
    val businessId: String = "",
    val name: String = "",
    val description: String = "",
    val wholesalePrice: Double = 0.0,
    val availableQuantity: Int = 0,
    val category: String = "",
    val imageUrl: String = "",
    val imageResId: Int? = null,
    val availabilityStatus: String = "Ready to take orders"
)

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String = "Buyer" // "Entrepreneur" or "Buyer"
)
