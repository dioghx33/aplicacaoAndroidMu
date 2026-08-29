package com.example.myapplication.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.Text
import com.example.myapplication.ui.mu.Mu
import com.example.myapplication.ui.mu.MuBackground
import com.example.myapplication.ui.mu.MuBody
import com.example.myapplication.ui.mu.MuButton
import com.example.myapplication.ui.mu.MuDivider
import com.example.myapplication.ui.mu.MuLabel
import com.example.myapplication.ui.mu.MuPanel
import com.example.myapplication.ui.mu.MuTextField
import com.example.myapplication.ui.mu.MuTitle

@Composable
fun LoginScreen(
    onAutenticado: () -> Unit,
    viewModel: LoginViewModel = viewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.autenticado) {
        if (state.autenticado) onAutenticado()
    }

    MuBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Spacer(Modifier.height(48.dp))

            Text(
                text = "MU",
                fontFamily = FontFamily.Serif,
                fontSize = 72.sp,
                letterSpacing = 12.sp,
                color = Mu.GoldBright,
                textAlign = TextAlign.Center,
            )
            MuTitle("Season II")
            Spacer(Modifier.height(6.dp))
            MuLabel("Continente Perdido", color = Mu.TextDim)

            Spacer(Modifier.height(40.dp))

            MuPanel(modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    MuLabel("Acesso do Invocador")
                    MuDivider()

                    MuTextField(
                        value = state.username,
                        onValueChange = viewModel::onUsername,
                        label = "Usuário",
                    )
                    MuTextField(
                        value = state.senha,
                        onValueChange = viewModel::onSenha,
                        label = "Senha",
                        isPassword = true,
                    )

                    state.erro?.let { msg ->
                        MuBody("⚔  $msg", color = Mu.EmberBright)
                    }

                    Spacer(Modifier.height(4.dp))

                    MuButton(
                        text = "Entrar",
                        onClick = viewModel::entrar,
                        enabled = state.podeEntrar,
                        loading = state.carregando,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            Spacer(Modifier.height(28.dp))
            MuBody(
                "Servidor: 10.0.2.2:8080",
                color = Mu.TextDim,
                modifier = Modifier.padding(bottom = 24.dp),
            )
        }
    }
}
