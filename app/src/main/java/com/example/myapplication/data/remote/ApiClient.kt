package com.example.myapplication.data.remote

import com.example.myapplication.data.remote.api.AuthApi
import com.example.myapplication.data.remote.api.ContasApi
import com.example.myapplication.data.remote.api.ExecucaoApi
import com.example.myapplication.data.remote.api.GrupoApi
import com.example.myapplication.data.remote.api.GuildApi
import com.example.myapplication.data.remote.api.SafeZoneApi
import com.example.myapplication.data.remote.api.UsuarioApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Monta o Retrofit e expõe cada serviço da API.
 *
 * @param baseUrl deve terminar com `/`. No emulador o host da máquina é
 *   `http://10.0.2.2:8080/` (não `localhost`).
 */
class ApiClient(
    baseUrl: String = DEFAULT_BASE_URL,
    tokenStore: TokenStore,
    enableLogging: Boolean = true,
) {

    private val okHttpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(AuthInterceptor(tokenStore))
        .apply {
            if (enableLogging) {
                addInterceptor(
                    HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    }
                )
            }
        }
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authApi: AuthApi by lazy { retrofit.create(AuthApi::class.java) }
    val usuarioApi: UsuarioApi by lazy { retrofit.create(UsuarioApi::class.java) }
    val safeZoneApi: SafeZoneApi by lazy { retrofit.create(SafeZoneApi::class.java) }
    val guildApi: GuildApi by lazy { retrofit.create(GuildApi::class.java) }
    val grupoApi: GrupoApi by lazy { retrofit.create(GrupoApi::class.java) }
    val contasApi: ContasApi by lazy { retrofit.create(ContasApi::class.java) }
    val execucaoApi: ExecucaoApi by lazy { retrofit.create(ExecucaoApi::class.java) }

    companion object {
        const val DEFAULT_BASE_URL = "http://10.0.2.2:8080/"
    }
}
