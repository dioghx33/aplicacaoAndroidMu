package com.example.myapplication.ui.grupos

import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.model.PersonagemGrupo
import com.example.myapplication.ui.mu.Mu
import com.example.myapplication.ui.mu.MuBody
import com.example.myapplication.ui.mu.MuButton
import com.example.myapplication.ui.mu.MuChip
import com.example.myapplication.ui.mu.MuDivider
import com.example.myapplication.ui.mu.MuGhostButton
import com.example.myapplication.ui.mu.MuLabel
import com.example.myapplication.ui.mu.MuPanel
import com.example.myapplication.ui.mu.MuTitle

@Composable
fun GruposListScreen(
    state: GruposUiState,
    onAbrir: (PersonagemGrupo) -> Unit,
    onCriar: (nome: String, email: String?, personagens: List<String>) -> Unit,
    onRemover: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var dialogAberto by remember { mutableStateOf(false) }
    var confirmarRemocao by remember { mutableStateOf<PersonagemGrupo?>(null) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        MuTitle("Grupos de Personagens")
        Spacer(Modifier.height(4.dp))
        MuLabel(
            "${state.grupos.size} party(s) registrada(s)",
            color = Mu.TextDim,
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        Spacer(Modifier.height(12.dp))

        MuButton(
            text = "+ Nova Party",
            onClick = { dialogAberto = true },
            modifier = Modifier.fillMaxWidth(),
        )
        MuDivider()

        when {
            state.carregandoLista -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                CircularProgressIndicator(color = Mu.Gold)
            }

            state.grupos.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                MuBody(
                    "Nenhuma party registrada.\nToque em \"Nova Party\" para começar.",
                    color = Mu.TextDim,
                )
            }

            else -> LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 8.dp),
            ) {
                items(state.grupos, key = { it.id }) { grupo ->
                    GrupoCard(
                        grupo = grupo,
                        onAbrir = { onAbrir(grupo) },
                        onRemover = { confirmarRemocao = grupo },
                    )
                }
            }
        }
    }

    if (dialogAberto) {
        NovoGrupoDialog(
            onDismiss = { dialogAberto = false },
            onConfirmar = onCriar,
        )
    }

    confirmarRemocao?.let { alvo ->
        androidx.compose.ui.window.Dialog(onDismissRequest = { confirmarRemocao = null }) {
            MuPanel(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    MuTitle("Remover")
                    MuDivider()
                    MuBody("Remover a party \"${alvo.nome}\"?")
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        MuGhostButton(
                            text = "Cancelar",
                            onClick = { confirmarRemocao = null },
                            modifier = Modifier.weight(1f),
                        )
                        MuButton(
                            text = "Remover",
                            onClick = {
                                onRemover(alvo.id)
                                confirmarRemocao = null
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GrupoCard(
    grupo: PersonagemGrupo,
    onAbrir: () -> Unit,
    onRemover: () -> Unit,
) {
    MuPanel(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onAbrir),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                MuLabel(grupo.nome, color = Mu.GoldBright)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    MuChip("${grupo.personagens.size} chars", Mu.Gold)
                    grupo.email?.let { MuChip("e-mail", Mu.Safe) }
                }
                Spacer(Modifier.height(6.dp))
                MuBody(
                    grupo.personagens.joinToString(", "),
                    color = Mu.TextDim,
                    maxLines = 1,
                )
            }
            Spacer(Modifier.height(0.dp))
            MuGhostButton(text = "🗑", onClick = onRemover)
        }
    }
}
