package com.example.myapplication.data.remote.dto

enum class TipoExecucao { PERSONAGEM, GUILDA, GRUPO }

enum class StatusExecucao { PENDENTE, EM_EXECUCAO, SUCESSO, FALHA }

/** Item de GET /api/execucoes e GET /api/contas/{nomeChar}/execucoes. */
data class ExecucaoBusca(
    val id: Long? = null,
    val tipo: TipoExecucao? = null,
    val referencia: String? = null,
    val status: StatusExecucao? = null,
    val origem: String? = null,
    /** ISO-8601 date-time. */
    val criadoEm: String? = null,
    /** ISO-8601 date-time. */
    val atualizadoEm: String? = null,
    val mensagemErro: String? = null,
)
