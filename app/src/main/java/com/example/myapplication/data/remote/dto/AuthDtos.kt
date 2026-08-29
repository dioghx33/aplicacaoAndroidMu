package com.example.myapplication.data.remote.dto

/** Corpo de POST /api/auth/login. */
data class LoginRequest(
    val username: String,
    val senha: String,
)

/** Corpo de POST /api/auth/registrar (endpoint público). */
data class RegistrarUsuarioRequest(
    val username: String,
    val senha: String,
    val email: String,
)

/** Resposta de POST /api/auth/login. */
data class LoginResponse(
    val token: String? = null,
    val tipo: String? = null,
    val perfil: String? = null,
)
