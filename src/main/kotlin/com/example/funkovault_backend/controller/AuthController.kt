package com.example.funkovault_backend.controller

import com.example.funkovault_backend.dto.LoginRequest
import com.example.funkovault_backend.dto.RegisterRequest
import com.example.funkovault_backend.service.AuthService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService
) {

    @PostMapping("/register")
    fun register(@RequestBody request: RegisterRequest): ResponseEntity<Map<String, String>> {
        val token = authService.register(request)
        return ResponseEntity.ok(mapOf("token" to token))
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<Map<String, String>> {
        val token = authService.login(request)
        return ResponseEntity.ok(mapOf("token" to token))
    }
}
