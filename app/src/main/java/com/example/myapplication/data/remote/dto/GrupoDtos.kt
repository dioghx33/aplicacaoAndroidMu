package com.example.myapplication.data.remote.dto

/** Corpo de POST /api/grupos (registrar/atualizar o grupo do usuário logado). */
data class GrupoUsuarioRequest(
    val codigo: String,
    val characters: List<CharacterRequest> = emptyList(),
)

/** Item de GET /api/grupos/meus. */
data class GrupoResumoDTO(
    val codigo: String? = null,
    val ativo: Boolean? = null,
    val totalPersonagens: Long? = null,
    /** ISO-8601 date-time. */
    val ultimaExecucaoEm: String? = null,
    val ultimoStatus: String? = null,
)
