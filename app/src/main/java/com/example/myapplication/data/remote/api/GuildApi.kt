package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.GuildProfileDTO
import com.example.myapplication.data.remote.dto.RegistrarGuildasResponse
import com.example.myapplication.data.remote.dto.VerificarGuildasRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/** guild-controller. */
interface GuildApi {

    @POST("api/guildas/verificar")
    suspend fun verificar(@Body request: VerificarGuildasRequest): RegistrarGuildasResponse

    @GET("api/guildas/{nomeGuilda}")
    suspend fun obter(@Path("nomeGuilda") nomeGuilda: String): GuildProfileDTO
}
