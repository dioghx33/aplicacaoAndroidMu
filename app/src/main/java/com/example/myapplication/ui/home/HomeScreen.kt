package com.example.myapplication.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.grupos.GruposListScreen
import com.example.myapplication.ui.grupos.GrupoDetalheScreen
import com.example.myapplication.ui.grupos.GruposViewModel
import com.example.myapplication.ui.mu.Mu
import com.example.myapplication.ui.mu.MuBackground
import com.example.myapplication.ui.mu.MuBody
import com.example.myapplication.ui.mu.MuDivider
import com.example.myapplication.ui.mu.MuGhostButton
import com.example.myapplication.ui.mu.MuLabel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onLogout: () -> Unit,
    viewModel: GruposViewModel = viewModel(),
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val listaState by viewModel.lista.collectAsState()
    val detalheState by viewModel.detalhe.collectAsState()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Mu.Panel,
                drawerContentColor = Mu.Parchment,
                modifier = Modifier.width(292.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth()
                        .background(Mu.PanelFill)
                        .padding(20.dp),
                ) {
                    Text(
                        text = "MENU",
                        fontFamily = FontFamily.Serif,
                        fontSize = 30.sp,
                        letterSpacing = 8.sp,
                        color = Mu.GoldBright,
                    )
                    MuLabel("Invocador", color = Mu.TextDim)
                    MuDivider()
                    Spacer(Modifier.height(8.dp))

                    DrawerItem(
                        titulo = "Grupo de Personagens",
                        selecionado = true,
                        onClick = { scope.launch { drawerState.close() } },
                    )

                    Spacer(Modifier.weight(1f))
                    MuDivider()
                    MuGhostButton(
                        text = "Sair",
                        onClick = {
                            scope.launch { drawerState.close() }
                            onLogout()
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        },
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "MU SEASON II",
                            fontFamily = FontFamily.Serif,
                            letterSpacing = 4.sp,
                            color = Mu.GoldBright,
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Text(
                                text = "☰",
                                color = Mu.Gold,
                                fontSize = 22.sp,
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Mu.Night.copy(alpha = 0.85f),
                        scrolledContainerColor = Mu.Night,
                    ),
                )
            },
        ) { inner ->
            MuBackground(modifier = Modifier.padding(inner)) {
                Box(Modifier.fillMaxSize()) {
                    if (detalheState.grupo != null) {
                        GrupoDetalheScreen(
                            state = detalheState,
                            onVoltar = viewModel::fecharDetalhe,
                            onRecarregar = viewModel::recarregarDetalhe,
                        )
                    } else {
                        GruposListScreen(
                            state = listaState,
                            onAbrir = viewModel::abrirDetalhe,
                            onCriar = viewModel::criarGrupo,
                            onRemover = viewModel::removerGrupo,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DrawerItem(titulo: String, selecionado: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(
                if (selecionado) Mu.Gold.copy(alpha = 0.14f) else Color.Transparent,
                Mu.ChipShape,
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 14.dp),
    ) {
        Column {
            Text(
                text = titulo,
                fontFamily = FontFamily.Serif,
                fontSize = 16.sp,
                letterSpacing = 1.sp,
                color = if (selecionado) Mu.GoldBright else Mu.Parchment,
            )
            if (selecionado) {
                Spacer(Modifier.height(4.dp))
                MuBody("Parties e fichas de personagem", color = Mu.TextDim, maxLines = 1)
            }
        }
    }
}
