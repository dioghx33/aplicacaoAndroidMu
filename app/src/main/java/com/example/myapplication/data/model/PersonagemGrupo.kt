package com.example.myapplication.data.model

import java.util.UUID

/**
 * Grupo de personagens criado pelo usuário. Persistido localmente
 * (o backend não expõe um CRUD de grupos, apenas a verificação).
 *
 * @param id usado como `id` em [com.example.myapplication.data.remote.dto.VerificarContasRequest].
 */
data class PersonagemGrupo(
    val id: String = UUID.randomUUID().toString(),
    val nome: String,
    val personagens: List<String> = emptyList(),
    val email: String? = null,
)
