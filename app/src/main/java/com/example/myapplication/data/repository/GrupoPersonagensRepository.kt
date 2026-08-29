package com.example.myapplication.data.repository

import com.example.myapplication.data.local.GrupoPersonagensStore
import com.example.myapplication.data.model.PersonagemGrupo
import com.example.myapplication.data.remote.api.GrupoApi
import com.example.myapplication.data.remote.dto.CharacterRequest
import com.example.myapplication.data.remote.dto.GrupoResumoDTO
import com.example.myapplication.data.remote.dto.GrupoUsuarioRequest
import com.example.myapplication.data.remote.dto.VerificarContasResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Une o cadastro local dos grupos ([GrupoPersonagensStore]) com o backend:
 * o nome amigável e a lista de personagens ficam no dispositivo (o resumo
 * remoto não os traz), enquanto os perfis vêm de POST /api/grupos, que
 * também registra o grupo sob o usuário logado (aparece em /api/grupos/meus).
 */
interface GrupoPersonagensRepository {
    suspend fun listar(): List<PersonagemGrupo>
    suspend fun salvar(grupo: PersonagemGrupo): List<PersonagemGrupo>
    suspend fun remover(id: String): List<PersonagemGrupo>
    /** Registra o grupo no backend e devolve os perfis atualizados. */
    suspend fun carregarPerfis(grupo: PersonagemGrupo): Result<VerificarContasResponse>
    /** Resumo dos grupos do usuário logado no backend. */
    suspend fun meusGruposRemotos(): Result<List<GrupoResumoDTO>>
}

class GrupoPersonagensRepositoryImpl(
    private val store: GrupoPersonagensStore,
    private val api: GrupoApi,
) : GrupoPersonagensRepository {

    override suspend fun listar(): List<PersonagemGrupo> =
        withContext(Dispatchers.IO) { store.listar() }

    override suspend fun salvar(grupo: PersonagemGrupo): List<PersonagemGrupo> =
        withContext(Dispatchers.IO) { store.salvar(grupo) }

    override suspend fun remover(id: String): List<PersonagemGrupo> =
        withContext(Dispatchers.IO) { store.remover(id) }

    override suspend fun carregarPerfis(
        grupo: PersonagemGrupo,
    ): Result<VerificarContasResponse> = apiCall {
        api.registrarMeuGrupo(
            GrupoUsuarioRequest(
                codigo = grupo.id,
                characters = grupo.personagens.map { CharacterRequest(it) },
            )
        )
    }

    override suspend fun meusGruposRemotos(): Result<List<GrupoResumoDTO>> =
        apiCall { api.meusGrupos() }
}
