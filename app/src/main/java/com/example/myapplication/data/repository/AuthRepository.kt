package com.example.myapplication.data.repository

import com.example.myapplication.data.remote.TokenStore
import com.example.myapplication.data.remote.api.AuthApi
import com.example.myapplication.data.remote.dto.LoginRequest
import com.example.myapplication.data.remote.dto.LoginResponse
import com.example.myapplication.data.remote.dto.RegistrarUsuarioRequest
import com.example.myapplication.data.remote.dto.UsuarioDTO

interface AuthRepository {
    /** Faz login e, em caso de sucesso, guarda o token no [TokenStore]. */
    suspend fun login(username: String, senha: String): Result<LoginResponse>
    /** Cria uma conta nova (não autentica; chame [login] em seguida). */
    suspend fun registrar(username: String, senha: String, email: String): Result<UsuarioDTO>
    fun logout()
    fun isLoggedIn(): Boolean
}

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val tokenStore: TokenStore,
) : AuthRepository {

    override suspend fun login(username: String, senha: String): Result<LoginResponse> =
        apiCall { api.login(LoginRequest(username, senha)) }
            .onSuccess { response -> tokenStore.token = response.token }

    override suspend fun registrar(
        username: String,
        senha: String,
        email: String,
    ): Result<UsuarioDTO> =
        apiCall { api.registrar(RegistrarUsuarioRequest(username, senha, email)) }

    override fun logout() = tokenStore.clear()

    override fun isLoggedIn(): Boolean = !tokenStore.token.isNullOrBlank()
}
