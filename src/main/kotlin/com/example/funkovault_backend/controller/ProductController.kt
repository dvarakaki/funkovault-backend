package com.example.funkovault_backend.controller

import com.example.funkovault_backend.model.Product
import com.example.funkovault_backend.service.ProductService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/products")
class ProductController(
    private val productService: ProductService
) {

    @GetMapping
    fun findAll(): List<Product> = productService.findAll()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): ResponseEntity<Product> {
        return ResponseEntity.ok(productService.findById(id))
    }

    @PostMapping
    fun save(@RequestBody product: Product): ResponseEntity<Product> {
        return ResponseEntity.ok(productService.save(product))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        productService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
