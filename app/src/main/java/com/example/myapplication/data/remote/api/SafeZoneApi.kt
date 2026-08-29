package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.SafeZone
import com.example.myapplication.data.remote.dto.SafeZoneRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/** safe-zone-controller. */
interface SafeZoneApi {

    @POST("api/safezones")
    suspend fun cadastrar(@Body request: SafeZoneRequest): SafeZone

    @GET("api/safezones/{mapa}")
    suspend fun listar(@Path("mapa") mapa: String): List<SafeZone>
}
