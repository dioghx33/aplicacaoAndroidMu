package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.CriarUsuarioRequest
import com.example.myapplication.data.remote.dto.UsuarioDTO
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/** usuario-controller. */
interface UsuarioApi {

    @GET("api/usuarios")
    suspend fun listar(): List<UsuarioDTO>

    @POST("api/usuarios")
    suspend fun criar(@Body request: CriarUsuarioRequest): UsuarioDTO
}
