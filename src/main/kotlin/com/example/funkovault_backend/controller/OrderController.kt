package com.example.funkovault_backend.controller

import com.example.funkovault_backend.model.Order
import com.example.funkovault_backend.service.OrderService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/orders")
class OrderController(
    private val orderService: OrderService
) {

    @GetMapping
    fun findAll(): List<Order> = orderService.findAll()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): ResponseEntity<Order> {
        return ResponseEntity.ok(orderService.findById(id))
    }

    @GetMapping("/user/{userId}")
    fun findByUserId(@PathVariable userId: Long): List<Order> {
        return orderService.findByUserId(userId)
    }

    @PostMapping
    fun save(@RequestBody order: Order): ResponseEntity<Order> {
        return ResponseEntity.ok(orderService.save(order))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        orderService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
