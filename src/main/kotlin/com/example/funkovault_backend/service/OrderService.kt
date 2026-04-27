package com.example.funkovault_backend.service

import com.example.funkovault_backend.model.Order
import com.example.funkovault_backend.repository.OrderRepository
import org.springframework.stereotype.Service

@Service
class OrderService(
    private val orderRepository: OrderRepository
) {

    fun findAll(): List<Order> = orderRepository.findAll()

    fun findById(id: Long): Order = orderRepository.findById(id)
        .orElseThrow { RuntimeException("Pedido não encontrado") }

    fun findByUserId(userId: Long): List<Order> = orderRepository.findByUserId(userId)

    fun save(order: Order): Order = orderRepository.save(order)

    fun delete(id: Long) = orderRepository.deleteById(id)
}
