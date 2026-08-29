package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.api.GrupoApi
import com.example.myapplication.data.remote.dto.GrupoResumoDTO
import com.example.myapplication.data.remote.dto.GrupoUsuarioRequest
import com.example.myapplication.data.remote.dto.VerificarContasRequest
import com.example.myapplication.data.remote.dto.VerificarContasResponse

interface GrupoRepository {
    /** POST /api/grupos — registra/atualiza o grupo do usuário e devolve os perfis. */
    suspend fun registrarMeuGrupo(request: GrupoUsuarioRequest): Result<VerificarContasResponse>
    /** POST /api/grupos/verificar — verificação avulsa. */
    suspend fun verificar(request: VerificarContasRequest): Result<VerificarContasResponse>
    /** GET /api/grupos/{codigo}. */
    suspend fun obter(codigo: String): Result<VerificarContasResponse>
    /** GET /api/grupos/meus. */
    suspend fun meusGrupos(): Result<List<GrupoResumoDTO>>
    /** GET /api/grupos/meus/{codigo}. */
    suspend fun meuGrupo(codigo: String): Result<VerificarContasResponse>
}

class GrupoRepositoryImpl(
    private val api: GrupoApi,
) : GrupoRepository {

    override suspend fun registrarMeuGrupo(
        request: GrupoUsuarioRequest,
    ): Result<VerificarContasResponse> = apiCall { api.registrarMeuGrupo(request) }

    override suspend fun verificar(
        request: VerificarContasRequest,
    ): Result<VerificarContasResponse> = apiCall { api.verificar(request) }

    override suspend fun obter(codigo: String): Result<VerificarContasResponse> =
        apiCall { api.obter(codigo) }

    override suspend fun meusGrupos(): Result<List<GrupoResumoDTO>> =
        apiCall { api.meusGrupos() }

    override suspend fun meuGrupo(codigo: String): Result<VerificarContasResponse> =
        apiCall { api.meuGrupo(codigo) }
}
