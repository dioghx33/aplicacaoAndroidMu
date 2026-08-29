package com.example.myapplication.data.remote

import android.content.Context
import androidx.core.content.edit

/** Guarda o token JWT usado pelo [AuthInterceptor]. */
interface TokenStore {
    var token: String?
    fun clear()
}

/** Implementação persistida em SharedPreferences. */
class SharedPrefsTokenStore(context: Context) : TokenStore {

    private val prefs = context.applicationContext
        .getSharedPreferences("auth", Context.MODE_PRIVATE)

    override var token: String?
        get() = prefs.getString(KEY_TOKEN, null)
        set(value) = prefs.edit {
            if (value == null) remove(KEY_TOKEN) else putString(KEY_TOKEN, value)
        }

    override fun clear() {
        prefs.edit { remove(KEY_TOKEN) }
    }

    private companion object {
        const val KEY_TOKEN = "jwt"
    }
}

/** Implementação em memória, útil para testes. */
class InMemoryTokenStore(override var token: String? = null) : TokenStore {
    override fun clear() {
        token = null
    }
}
