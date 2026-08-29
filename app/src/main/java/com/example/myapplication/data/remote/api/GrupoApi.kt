package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.GrupoResumoDTO
import com.example.myapplication.data.remote.dto.GrupoUsuarioRequest
import com.example.myapplication.data.remote.dto.VerificarContasRequest
import com.example.myapplication.data.remote.dto.VerificarContasResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/** grupo-controller. */
interface GrupoApi {

    /** Registra/atualiza o grupo do usuário logado e devolve os perfis. */
    @POST("api/grupos")
    suspend fun registrarMeuGrupo(@Body request: GrupoUsuarioRequest): VerificarContasResponse

    /** Verificação avulsa (sem vínculo com o usuário). */
    @POST("api/grupos/verificar")
    suspend fun verificar(@Body request: VerificarContasRequest): VerificarContasResponse

    @GET("api/grupos/{codigo}")
    suspend fun obter(@Path("codigo") codigo: String): VerificarContasResponse

    /** Resumo dos grupos registrados pelo usuário logado. */
    @GET("api/grupos/meus")
    suspend fun meusGrupos(): List<GrupoResumoDTO>

    @GET("api/grupos/meus/{codigo}")
    suspend fun meuGrupo(@Path("codigo") codigo: String): VerificarContasResponse
}
