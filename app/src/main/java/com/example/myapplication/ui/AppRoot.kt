package com.example.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.myapplication.data.ServiceLocator
import com.example.myapplication.ui.home.HomeScreen
import com.example.myapplication.ui.login.LoginScreen
import com.example.myapplication.ui.mu.Mu

/** Ponto de entrada da UI: alterna entre login e área autenticada. */
@Composable
fun AppRoot() {
    var logado by rememberSaveable {
        mutableStateOf(ServiceLocator.authRepository.isLoggedIn())
    }

    Box(Modifier.fillMaxSize().background(Mu.Night)) {
        if (logado) {
            HomeScreen(
                onLogout = {
                    ServiceLocator.authRepository.logout()
                    logado = false
                },
            )
        } else {
            LoginScreen(onAutenticado = { logado = true })
        }
    }
}
