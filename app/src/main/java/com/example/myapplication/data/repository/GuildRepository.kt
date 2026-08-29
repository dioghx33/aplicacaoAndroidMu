package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.api.GuildApi
import com.example.myapplication.data.remote.dto.GuildProfileDTO
import com.example.myapplication.data.remote.dto.RegistrarGuildasResponse
import com.example.myapplication.data.remote.dto.VerificarGuildasRequest

interface GuildRepository {
    suspend fun verificar(request: VerificarGuildasRequest): Result<RegistrarGuildasResponse>
    suspend fun obter(nomeGuilda: String): Result<GuildProfileDTO>
}

class GuildRepositoryImpl(
    private val api: GuildApi,
) : GuildRepository {

    override suspend fun verificar(
        request: VerificarGuildasRequest,
    ): Result<RegistrarGuildasResponse> = apiCall { api.verificar(request) }

    override suspend fun obter(nomeGuilda: String): Result<GuildProfileDTO> =
        apiCall { api.obter(nomeGuilda) }
}
