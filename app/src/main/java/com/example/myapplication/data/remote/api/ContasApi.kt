package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.CharacterProfileHistorico
import com.example.myapplication.data.remote.dto.ExecucaoBusca
import com.example.myapplication.data.remote.dto.VerificarContasRequest
import com.example.myapplication.data.remote.dto.VerificarContasResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/** contas-controller. */
interface ContasApi {

    @POST("api/contas/verificar")
    suspend fun verificar(@Body request: VerificarContasRequest): VerificarContasResponse

    @GET("api/contas/{nomeChar}/historico")
    suspend fun historico(@Path("nomeChar") nomeChar: String): List<CharacterProfileHistorico>

    @GET("api/contas/{nomeChar}/execucoes")
    suspend fun execucoes(@Path("nomeChar") nomeChar: String): List<ExecucaoBusca>
}
