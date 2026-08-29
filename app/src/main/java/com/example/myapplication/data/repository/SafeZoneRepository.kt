package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.api.SafeZoneApi
import com.example.myapplication.data.remote.dto.SafeZone
import com.example.myapplication.data.remote.dto.SafeZoneRequest

interface SafeZoneRepository {
    suspend fun cadastrar(request: SafeZoneRequest): Result<SafeZone>
    suspend fun listarPorMapa(mapa: String): Result<List<SafeZone>>
}

class SafeZoneRepositoryImpl(
    private val api: SafeZoneApi,
) : SafeZoneRepository {

    override suspend fun cadastrar(request: SafeZoneRequest): Result<SafeZone> =
        apiCall { api.cadastrar(request) }

    override suspend fun listarPorMapa(mapa: String): Result<List<SafeZone>> =
        apiCall { api.listar(mapa) }
}
