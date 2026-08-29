package com.example.myapplication.data.remote

import okhttp3.Interceptor
import okhttp3.Response

/**
 * Adiciona `Authorization: Bearer <token>` quando há token guardado.
 * Os endpoints sob /api/auth/ são ignorados (são públicos).
 */
class AuthInterceptor(private val tokenStore: TokenStore) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val token = tokenStore.token

        if (token.isNullOrBlank() || request.url.encodedPath.contains("/api/auth/")) {
            return chain.proceed(request)
        }

        val authenticated = request.newBuilder()
            .header("Authorization", "Bearer $token")
            .build()
        return chain.proceed(authenticated)
    }
}
