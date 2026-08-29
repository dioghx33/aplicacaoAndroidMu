package com.example.myapplication.data.remote.api

import com.example.myapplication.data.remote.dto.LoginRequest
import com.example.myapplication.data.remote.dto.LoginResponse
import com.example.myapplication.data.remote.dto.RegistrarUsuarioRequest
import com.example.myapplication.data.remote.dto.UsuarioDTO
import retrofit2.http.Body
import retrofit2.http.POST

/** auth-controller. Endpoints públicos (sem bearerAuth). */
interface AuthApi {

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("api/auth/registrar")
    suspend fun registrar(@Body request: RegistrarUsuarioRequest): UsuarioDTO
}
