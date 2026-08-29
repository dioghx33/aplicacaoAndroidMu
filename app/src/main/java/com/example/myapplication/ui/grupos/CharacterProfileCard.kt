package com.example.myapplication.ui.grupos

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import coil.compose.AsyncImage
import com.example.myapplication.data.remote.dto.CharacterProfileDTO
import com.example.myapplication.ui.mu.Mu
import com.example.myapplication.ui.mu.MuBody
import com.example.myapplication.ui.mu.MuChip
import com.example.myapplication.ui.mu.MuDivider
import com.example.myapplication.ui.mu.MuLabel
import com.example.myapplication.ui.mu.MuPanel
import com.example.myapplication.ui.mu.MuStat

@Composable
fun CharacterProfileCard(perfil: CharacterProfileDTO, modifier: Modifier = Modifier) {
    var expandido by remember { mutableStateOf(false) }
    val encontrado = perfil.encontrado == true

    MuPanel(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expandido = !expandido },
        ember = perfil.online == true,
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Retrato(url = perfil.avatarUrl, classe = perfil.classe)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        text = perfil.nomeChar ?: "—",
                        fontFamily = FontFamily.Serif,
                        fontSize = 17.sp,
                        letterSpacing = 1.sp,
                        color = if (encontrado) Mu.GoldBright else Mu.Offline,
                    )
                    Spacer(Modifier.height(2.dp))
                    MuBody(
                        listOfNotNull(
                            perfil.classe?.takeIf { it.isNotBlank() },
                            perfil.level?.takeIf { it.isNotBlank() }?.let { "Lv $it" },
                            perfil.resets?.takeIf { it.isNotBlank() }?.let { "$it resets" },
                        ).joinToString("  •  ").ifBlank { "sem dados" },
                        color = Mu.TextDim,
                        maxLines = 1,
                    )
                }
                Text(
                    text = if (expandido) "▲" else "▼",
                    color = Mu.Gold,
                    fontSize = 12.sp,
                )
            }

            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (!encontrado) {
                    MuChip("não encontrado", Mu.Offline)
                } else {
                    MuChip(
                        if (perfil.online == true) "online" else "offline",
                        if (perfil.online == true) Mu.Online else Mu.Offline,
                    )
                    if (perfil.emSafeZone == true) MuChip("safe zone", Mu.Safe)
                    perfil.guilda?.nome?.takeIf { it.isNotBlank() }?.let { MuChip(it, Mu.Gold) }
                }
            }

            AnimatedVisibility(visible = expandido) {
                Column {
                    MuDivider()
                    MuStat("Status", perfil.statusTexto ?: "—")
                    MuStat("Mapa", perfil.mapa ?: "—")
                    MuStat("Coordenadas", perfil.mapaCoordenadas ?: "—")
                    MuStat("Safe zone", if (perfil.emSafeZone == true) "Sim" else "Não")

                    perfil.guilda?.let { g ->
                        Spacer(Modifier.height(8.dp))
                        MuLabel("Guilda")
                        MuStat("Nome", g.nome ?: "—")
                        MuStat("Mestre", g.mestre ?: "—")
                        MuStat("Pontuação", g.pontuacao ?: "—")
                        MuStat("Membros", g.membros ?: "—")
                    }

                    perfil.mensagemErro?.takeIf { it.isNotBlank() }?.let {
                        Spacer(Modifier.height(8.dp))
                        MuBody("⚠  $it", color = Mu.EmberBright)
                    }
                }
            }
        }
    }
}

@Composable
private fun Retrato(url: String?, classe: String?) {
    val shape = CutCornerShape(4.dp)
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(shape)
            .background(Mu.Night, shape),
        contentAlignment = Alignment.Center,
    ) {
        if (!url.isNullOrBlank()) {
            AsyncImage(
                model = url,
                contentDescription = classe,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(56.dp),
            )
        } else {
            Text(
                text = (classe?.firstOrNull() ?: '?').uppercase(),
                fontFamily = FontFamily.Serif,
                color = Mu.Gold,
                fontSize = 22.sp,
            )
        }
    }
}
