package com.example.myapplication.data.local

import android.content.Context
import androidx.core.content.edit
import com.example.myapplication.data.model.PersonagemGrupo
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/** Persistência local (SharedPreferences + JSON) dos grupos de personagens. */
class GrupoPersonagensStore(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences("grupos_personagens", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val listType = object : TypeToken<List<PersonagemGrupo>>() {}.type

    fun listar(): List<PersonagemGrupo> {
        val json = prefs.getString(KEY, null) ?: return emptyList()
        return runCatching { gson.fromJson<List<PersonagemGrupo>>(json, listType) }
            .getOrNull()
            .orEmpty()
    }

    /** Insere ou atualiza (pelo id) e devolve a lista resultante. */
    fun salvar(grupo: PersonagemGrupo): List<PersonagemGrupo> {
        val atual = listar().filterNot { it.id == grupo.id }
        val nova = (atual + grupo).sortedBy { it.nome.lowercase() }
        persistir(nova)
        return nova
    }

    fun remover(id: String): List<PersonagemGrupo> {
        val nova = listar().filterNot { it.id == id }
        persistir(nova)
        return nova
    }

    private fun persistir(lista: List<PersonagemGrupo>) {
        prefs.edit { putString(KEY, gson.toJson(lista, listType)) }
    }

    private companion object {
        const val KEY = "grupos"
    }
}
