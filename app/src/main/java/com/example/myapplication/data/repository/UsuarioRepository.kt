package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.api.UsuarioApi
import com.example.myapplication.data.remote.dto.CriarUsuarioRequest
import com.example.myapplication.data.remote.dto.UsuarioDTO

interface UsuarioRepository {
    suspend fun listar(): Result<List<UsuarioDTO>>
    suspend fun criar(request: CriarUsuarioRequest): Result<UsuarioDTO>
}

class UsuarioRepositoryImpl(
    private val api: UsuarioApi,
) : UsuarioRepository {

    override suspend fun listar(): Result<List<UsuarioDTO>> =
        apiCall { api.listar() }

    override suspend fun criar(request: CriarUsuarioRequest): Result<UsuarioDTO> =
        apiCall { api.criar(request) }
}
