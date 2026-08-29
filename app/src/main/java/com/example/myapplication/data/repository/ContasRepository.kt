package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.api.ContasApi
import com.example.myapplication.data.remote.dto.CharacterProfileHistorico
import com.example.myapplication.data.remote.dto.ExecucaoBusca
import com.example.myapplication.data.remote.dto.VerificarContasRequest
import com.example.myapplication.data.remote.dto.VerificarContasResponse

interface ContasRepository {
    suspend fun verificar(request: VerificarContasRequest): Result<VerificarContasResponse>
    suspend fun historico(nomeChar: String): Result<List<CharacterProfileHistorico>>
    suspend fun execucoes(nomeChar: String): Result<List<ExecucaoBusca>>
}

class ContasRepositoryImpl(
    private val api: ContasApi,
) : ContasRepository {

    override suspend fun verificar(
        request: VerificarContasRequest,
    ): Result<VerificarContasResponse> = apiCall { api.verificar(request) }

    override suspend fun historico(nomeChar: String): Result<List<CharacterProfileHistorico>> =
        apiCall { api.historico(nomeChar) }

    override suspend fun execucoes(nomeChar: String): Result<List<ExecucaoBusca>> =
        apiCall { api.execucoes(nomeChar) }
}
