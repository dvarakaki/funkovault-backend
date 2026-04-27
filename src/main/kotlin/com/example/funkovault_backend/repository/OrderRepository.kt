package com.example.funkovault_backend.repository

import com.example.funkovault_backend.model.Order
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderRepository : JpaRepository<Order, Long> {

    fun findByUserId(userId: Long): List<Order>
}
