package com.example.myapplication.ui.grupos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.ServiceLocator
import com.example.myapplication.data.model.PersonagemGrupo
import com.example.myapplication.data.remote.dto.CharacterProfileDTO
import com.example.myapplication.data.repository.GrupoPersonagensRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GruposUiState(
    val grupos: List<PersonagemGrupo> = emptyList(),
    val carregandoLista: Boolean = true,
)

data class DetalheUiState(
    val grupo: PersonagemGrupo? = null,
    val carregando: Boolean = false,
    val erro: String? = null,
    val perfis: List<CharacterProfileDTO> = emptyList(),
)

class GruposViewModel(
    private val repository: GrupoPersonagensRepository = ServiceLocator.grupoPersonagensRepository,
) : ViewModel() {

    private val _lista = MutableStateFlow(GruposUiState())
    val lista: StateFlow<GruposUiState> = _lista.asStateFlow()

    private val _detalhe = MutableStateFlow(DetalheUiState())
    val detalhe: StateFlow<DetalheUiState> = _detalhe.asStateFlow()

    init {
        carregarGrupos()
    }

    fun carregarGrupos() {
        _lista.update { it.copy(carregandoLista = true) }
        viewModelScope.launch {
            val grupos = repository.listar()
            _lista.update { GruposUiState(grupos = grupos, carregandoLista = false) }
        }
    }

    fun criarGrupo(nome: String, email: String?, personagens: List<String>) {
        val limpos = personagens.map { it.trim() }.filter { it.isNotEmpty() }.distinct()
        if (nome.isBlank() || limpos.isEmpty()) return
        viewModelScope.launch {
            val novos = repository.salvar(
                PersonagemGrupo(
                    nome = nome.trim(),
                    email = email?.trim()?.ifBlank { null },
                    personagens = limpos,
                )
            )
            _lista.update { it.copy(grupos = novos) }
        }
    }

    fun removerGrupo(id: String) {
        viewModelScope.launch {
            val novos = repository.remover(id)
            _lista.update { it.copy(grupos = novos) }
            if (_detalhe.value.grupo?.id == id) fecharDetalhe()
        }
    }

    fun abrirDetalhe(grupo: PersonagemGrupo) {
        _detalhe.value = DetalheUiState(grupo = grupo, carregando = true)
        recarregarDetalhe()
    }

    fun recarregarDetalhe() {
        val grupo = _detalhe.value.grupo ?: return
        _detalhe.update { it.copy(carregando = true, erro = null) }
        viewModelScope.launch {
            repository.carregarPerfis(grupo)
                .onSuccess { resp ->
                    _detalhe.update {
                        it.copy(carregando = false, perfis = resp.characters, erro = null)
                    }
                }
                .onFailure { e ->
                    _detalhe.update {
                        it.copy(carregando = false, erro = e.message ?: "Falha ao consultar o grupo.")
                    }
                }
        }
    }

    fun fecharDetalhe() {
        _detalhe.value = DetalheUiState()
    }
}
