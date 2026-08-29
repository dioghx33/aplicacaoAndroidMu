package com.example.myapplication.data.remote.dto

/** Corpo de POST /api/usuarios. */
data class CriarUsuarioRequest(
    val username: String,
    val senha: String,
    val perfil: String,
)

/** Item retornado por GET /api/usuarios e POST /api/usuarios. */
data class UsuarioDTO(
    val id: Long? = null,
    val username: String? = null,
    val email: String? = null,
    val perfil: String? = null,
    val ativo: Boolean? = null,
    /** ISO-8601 date-time. */
    val criadoEm: String? = null,
)
