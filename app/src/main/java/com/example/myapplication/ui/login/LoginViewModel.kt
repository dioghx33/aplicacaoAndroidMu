package com.example.myapplication.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.ServiceLocator
import com.example.myapplication.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val username: String = "",
    val senha: String = "",
    val carregando: Boolean = false,
    val erro: String? = null,
    val autenticado: Boolean = false,
) {
    val podeEntrar: Boolean get() = username.isNotBlank() && senha.isNotBlank() && !carregando
}

class LoginViewModel(
    private val authRepository: AuthRepository = ServiceLocator.authRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState(autenticado = authRepository.isLoggedIn()))
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun onUsername(v: String) = _state.update { it.copy(username = v, erro = null) }
    fun onSenha(v: String) = _state.update { it.copy(senha = v, erro = null) }

    fun entrar() {
        val s = _state.value
        if (!s.podeEntrar) return
        _state.update { it.copy(carregando = true, erro = null) }
        viewModelScope.launch {
            authRepository.login(s.username.trim(), s.senha)
                .onSuccess { resp ->
                    if (resp.token.isNullOrBlank()) {
                        _state.update { it.copy(carregando = false, erro = "Resposta sem token.") }
                    } else {
                        _state.update { it.copy(carregando = false, autenticado = true) }
                    }
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(carregando = false, erro = e.message ?: "Falha ao entrar.")
                    }
                }
        }
    }
}
