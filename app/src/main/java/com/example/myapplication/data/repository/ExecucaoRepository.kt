package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.api.ExecucaoApi
import com.example.myapplication.data.remote.dto.ExecucaoBusca

interface ExecucaoRepository {
    suspend fun listar(): Result<List<ExecucaoBusca>>
}

class ExecucaoRepositoryImpl(
    private val api: ExecucaoApi,
) : ExecucaoRepository {

    override suspend fun listar(): Result<List<ExecucaoBusca>> =
        apiCall { api.listar() }
}
