package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.ExecucaoBusca
import retrofit2.http.GET

/** execucao-controller. */
interface ExecucaoApi {

    @GET("api/execucoes")
    suspend fun listar(): List<ExecucaoBusca>
}
