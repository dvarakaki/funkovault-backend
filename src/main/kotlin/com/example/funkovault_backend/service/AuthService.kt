package com.example.funkovault_backend.service

import com.example.funkovault_backend.config.JwtService
import com.example.funkovault_backend.dto.LoginRequest
import com.example.funkovault_backend.dto.RegisterRequest
import com.example.funkovault_backend.model.User
import com.example.funkovault_backend.repository.UserRepository
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val jwtService: JwtService,
    private val passwordEncoder: BCryptPasswordEncoder
) {

    fun register(request: RegisterRequest): String {
        if (userRepository.findByEmail(request.email) != null) {
            throw RuntimeException("E-mail já cadastrado")
        }

        val user = User(
            name = request.name,
            email = request.email,
            password = passwordEncoder.encode(request.password)
        )

        userRepository.save(user)
        return jwtService.generateToken(user.email)
    }

    fun login(request: LoginRequest): String {
        val user = userRepository.findByEmail(request.email)
            ?: throw RuntimeException("Usuário não encontrado")

        if (!passwordEncoder.matches(request.password, user.password)) {
            throw RuntimeException("Senha incorreta")
        }

        return jwtService.generateToken(user.email)
    }
}
