package com.example.funkovault_backend.model

import jakarta.persistence.*

@Entity
@Table(name = "products")
data class Product(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val name: String = "",
    val series: String = "",
    val number: String = "",
    val price: Double = 0.0,
    val badge: String = "",
    val stockQty: Int = 0,
    val imageUrl: String = ""
)
