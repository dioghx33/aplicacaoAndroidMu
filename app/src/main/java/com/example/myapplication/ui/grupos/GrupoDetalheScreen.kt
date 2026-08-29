package com.example.myapplication.ui.grupos

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.mu.Mu
import com.example.myapplication.ui.mu.MuBody
import com.example.myapplication.ui.mu.MuButton
import com.example.myapplication.ui.mu.MuChip
import com.example.myapplication.ui.mu.MuDivider
import com.example.myapplication.ui.mu.MuGhostButton
import com.example.myapplication.ui.mu.MuLabel
import com.example.myapplication.ui.mu.MuTitle

@Composable
fun GrupoDetalheScreen(
    state: DetalheUiState,
    onVoltar: () -> Unit,
    onRecarregar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val grupo = state.grupo ?: return
    BackHandler(onBack = onVoltar)

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            MuGhostButton(text = "‹ Voltar", onClick = onVoltar)
            Spacer(Modifier.weight(1f))
            MuGhostButton(text = "↻", onClick = onRecarregar)
        }
        Spacer(Modifier.height(8.dp))
        MuTitle(grupo.nome)
        Spacer(Modifier.height(2.dp))
        MuLabel(
            "${grupo.personagens.size} personagens",
            color = Mu.TextDim,
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        MuDivider()

        when {
            state.carregando -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Mu.Gold)
                    Spacer(Modifier.height(12.dp))
                    MuBody("Consultando o continente...", color = Mu.TextDim)
                }
            }

            state.erro != null -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    MuBody("⚔  ${state.erro}", color = Mu.EmberBright)
                    MuButton(text = "Tentar de novo", onClick = onRecarregar)
                }
            }

            state.perfis.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                MuBody("Nenhum perfil retornado.", color = Mu.TextDim)
            }

            else -> LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                items(state.perfis, key = { it.nomeChar ?: it.hashCode().toString() }) { perfil ->
                    CharacterProfileCard(perfil)
                }
            }
        }
    }
}
