package com.example.funkovault_backend.model

import jakarta.persistence.*

@Entity
@Table(name = "order_items")
data class OrderItem(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val productId: Long = 0,
    val quantity: Int = 0,
    val price: Double = 0.0
)
