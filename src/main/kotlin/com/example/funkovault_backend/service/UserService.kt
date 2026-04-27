package com.example.funkovault_backend.service

import com.example.funkovault_backend.model.User
import com.example.funkovault_backend.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository
) {
    fun findAll(): List<User> = userRepository.findAll()

    fun findById(id: Long): User = userRepository.findById(id)
        .orElseThrow { RuntimeException("Usuário não encontrado.") }

    fun save(user: User): User = userRepository.save(user)
    fun delete(id: Long) = userRepository.deleteById(id)
}
