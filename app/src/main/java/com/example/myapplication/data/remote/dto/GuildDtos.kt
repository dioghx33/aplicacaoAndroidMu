package com.example.myapplication.data.remote.dto

/** Guilda individual dentro de VerificarGuildasRequest. */
data class GuildRequest(
    val nomeGuilda: String,
)

/** Corpo de POST /api/guildas/verificar. */
data class VerificarGuildasRequest(
    val id: String? = null,
    val guilds: List<GuildRequest> = emptyList(),
)

/** Resposta de POST /api/guildas/verificar. */
data class RegistrarGuildasResponse(
    val id: String? = null,
    val guilds: List<RegistroGuildaDTO> = emptyList(),
)

data class RegistroGuildaDTO(
    val nomeGuilda: String? = null,
    val status: String? = null,
    val mensagem: String? = null,
)

/** Resposta de GET /api/guildas/{nomeGuilda}. */
data class GuildProfileDTO(
    val nomeGuilda: String? = null,
    val encontrado: Boolean? = null,
    val mestre: String? = null,
    val pontuacao: String? = null,
    val totalMembros: String? = null,
    val membros: List<CharacterProfileDTO> = emptyList(),
    val mensagemErro: String? = null,
)

/** Bloco de guilda embutido em CharacterProfileDTO. */
data class GuildInfoDTO(
    val nome: String? = null,
    val mestre: String? = null,
    val pontuacao: String? = null,
    val membros: String? = null,
)
