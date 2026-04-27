package com.example.funkovault_backend.service

import com.example.funkovault_backend.model.Product
import com.example.funkovault_backend.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(
    private val productRepository: ProductRepository
) {

    fun findAll(): List<Product> = productRepository.findAll()

    fun findById(id: Long): Product = productRepository.findById(id)
        .orElseThrow { RuntimeException("Produto não encontrado") }

    fun save(product: Product): Product = productRepository.save(product)

    fun delete(id: Long) = productRepository.deleteById(id)
}
