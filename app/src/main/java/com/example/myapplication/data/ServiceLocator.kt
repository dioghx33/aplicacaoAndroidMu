package com.example.myapplication.data

import android.content.Context
import com.example.myapplication.data.local.GrupoPersonagensStore
import com.example.myapplication.data.remote.ApiClient
import com.example.myapplication.data.remote.SharedPrefsTokenStore
import com.example.myapplication.data.remote.TokenStore
import com.example.myapplication.data.repository.AuthRepository
import com.example.myapplication.data.repository.AuthRepositoryImpl
import com.example.myapplication.data.repository.ContasRepository
import com.example.myapplication.data.repository.ContasRepositoryImpl
import com.example.myapplication.data.repository.GrupoPersonagensRepository
import com.example.myapplication.data.repository.GrupoPersonagensRepositoryImpl
import com.example.myapplication.data.repository.ExecucaoRepository
import com.example.myapplication.data.repository.ExecucaoRepositoryImpl
import com.example.myapplication.data.repository.GrupoRepository
import com.example.myapplication.data.repository.GrupoRepositoryImpl
import com.example.myapplication.data.repository.GuildRepository
import com.example.myapplication.data.repository.GuildRepositoryImpl
import com.example.myapplication.data.repository.SafeZoneRepository
import com.example.myapplication.data.repository.SafeZoneRepositoryImpl
import com.example.myapplication.data.repository.UsuarioRepository
import com.example.myapplication.data.repository.UsuarioRepositoryImpl

/**
 * Composição manual de dependências. Chamar [init] uma vez (ex.: numa
 * subclasse de [android.app.Application]) antes de usar os repositórios.
 * Trocar por Hilt/Koin quando o projeto crescer.
 */
object ServiceLocator {

    @Volatile
    private var apiClient: ApiClient? = null

    lateinit var tokenStore: TokenStore
        private set

    private lateinit var grupoPersonagensStore: GrupoPersonagensStore

    fun init(
        context: Context,
        baseUrl: String = ApiClient.DEFAULT_BASE_URL,
        enableLogging: Boolean = true,
    ) {
        if (apiClient != null) return
        synchronized(this) {
            if (apiClient != null) return
            tokenStore = SharedPrefsTokenStore(context)
            grupoPersonagensStore = GrupoPersonagensStore(context)
            apiClient = ApiClient(
                baseUrl = baseUrl,
                tokenStore = tokenStore,
                enableLogging = enableLogging,
            )
        }
    }

    private val client: ApiClient
        get() = apiClient ?: error("ServiceLocator.init() não foi chamado")

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(client.authApi, tokenStore)
    }
    val usuarioRepository: UsuarioRepository by lazy {
        UsuarioRepositoryImpl(client.usuarioApi)
    }
    val safeZoneRepository: SafeZoneRepository by lazy {
        SafeZoneRepositoryImpl(client.safeZoneApi)
    }
    val guildRepository: GuildRepository by lazy {
        GuildRepositoryImpl(client.guildApi)
    }
    val grupoRepository: GrupoRepository by lazy {
        GrupoRepositoryImpl(client.grupoApi)
    }
    val contasRepository: ContasRepository by lazy {
        ContasRepositoryImpl(client.contasApi)
    }
    val execucaoRepository: ExecucaoRepository by lazy {
        ExecucaoRepositoryImpl(client.execucaoApi)
    }
    val grupoPersonagensRepository: GrupoPersonagensRepository by lazy {
        GrupoPersonagensRepositoryImpl(grupoPersonagensStore, client.grupoApi)
    }
}
