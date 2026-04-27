package com.example.funkovault_backend.model

import jakarta.persistence.*

@Entity
@Table(name = "orders")
data class Order(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val userId: Long = 0,
    val status: String = "PENDING",
    val total: Double = 0.0,

    @OneToMany(cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    val items: List<OrderItem> = mutableListOf()
)
