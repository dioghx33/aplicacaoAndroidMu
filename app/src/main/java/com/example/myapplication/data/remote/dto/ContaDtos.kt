package com.example.myapplication.data.remote.dto

/** Personagem individual dentro de VerificarContasRequest. */
data class CharacterRequest(
    val nomeChar: String,
)

/**
 * Corpo de POST /api/contas/verificar e POST /api/grupos/verificar.
 */
data class VerificarContasRequest(
    val id: String? = null,
    val characters: List<CharacterRequest> = emptyList(),
    val email: String? = null,
)

/**
 * Resposta de POST /api/contas/verificar, dos endpoints de /api/grupos
 * (verificar, registrar, {codigo}, meus/{codigo}).
 */
data class VerificarContasResponse(
    val id: String? = null,
    val characters: List<CharacterProfileDTO> = emptyList(),
)

data class CharacterProfileDTO(
    val nomeChar: String? = null,
    val encontrado: Boolean? = null,
    val avatarUrl: String? = null,
    val classe: String? = null,
    val online: Boolean? = null,
    val statusTexto: String? = null,
    val resets: String? = null,
    val level: String? = null,
    val mapa: String? = null,
    val mapaCoordenadas: String? = null,
    val emSafeZone: Boolean? = null,
    val guilda: GuildInfoDTO? = null,
    val mensagemErro: String? = null,
)

/** Item de GET /api/contas/{nomeChar}/historico. */
data class CharacterProfileHistorico(
    val id: Long? = null,
    val characterId: Long? = null,
    val nrSeq: Long? = null,
    val nomeCharExibicao: String? = null,
    val encontrado: Boolean? = null,
    val classe: String? = null,
    val online: Boolean? = null,
    val resets: String? = null,
    val level: String? = null,
    val mapa: String? = null,
    val mapaCoordenadas: String? = null,
    val emSafeZone: Boolean? = null,
    val guildId: Long? = null,
    val mensagemErro: String? = null,
    /** ISO-8601 date-time. */
    val registradoEm: String? = null,
)
