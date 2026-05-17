package com.mindmatrix.kutirakushala.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val orderId: String = "",
    val productName: String = "",
    val productEmoji: String = "📦",
    val productDesc: String = "",
    val qty: Int = 0,
    val unitPrice: Double = 0.0,
    val total: Double = 0.0,
    val status: String = "Confirmed",
    val statusEmoji: String = "✅",
    val buyerName: String = "",
    val buyerLocation: String = "",
    val buyerPhone: String = "",
    val orderDate: String = "",
    val category: String = "",
    val capacityStatus: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
