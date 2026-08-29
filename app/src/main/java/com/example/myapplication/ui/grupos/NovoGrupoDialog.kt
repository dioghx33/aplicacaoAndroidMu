package com.example.myapplication.ui.grupos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.material3.Text
import com.example.myapplication.ui.mu.Mu
import com.example.myapplication.ui.mu.MuBody
import com.example.myapplication.ui.mu.MuButton
import com.example.myapplication.ui.mu.MuDivider
import com.example.myapplication.ui.mu.MuGhostButton
import com.example.myapplication.ui.mu.MuLabel
import com.example.myapplication.ui.mu.MuPanel
import com.example.myapplication.ui.mu.MuTextField
import com.example.myapplication.ui.mu.MuTitle

@Composable
fun NovoGrupoDialog(
    onDismiss: () -> Unit,
    onConfirmar: (nome: String, email: String?, personagens: List<String>) -> Unit,
) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val personagens = remember { mutableStateListOf("") }

    val valido = nome.isNotBlank() && personagens.any { it.isNotBlank() }

    Dialog(onDismissRequest = onDismiss) {
        MuPanel(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .heightIn(max = 560.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                MuTitle("Nova Party")
                MuDivider()

                MuTextField(value = nome, onValueChange = { nome = it }, label = "Nome do grupo")
                MuTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "E-mail (opcional)",
                )

                Spacer(Modifier.height(2.dp))
                MuLabel("Personagens")

                personagens.forEachIndexed { index, valor ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        MuTextField(
                            value = valor,
                            onValueChange = { personagens[index] = it },
                            label = "Char ${index + 1}",
                            modifier = Modifier.weight(1f),
                        )
                        if (personagens.size > 1) {
                            Spacer(Modifier.width(8.dp))
                            Box(
                                modifier = Modifier.padding(top = 6.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                MuGhostButton(text = "X", onClick = { personagens.removeAt(index) })
                            }
                        }
                    }
                }

                MuGhostButton(
                    text = "+ Adicionar personagem",
                    onClick = { personagens.add("") },
                    modifier = Modifier.fillMaxWidth(),
                )

                MuDivider()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    MuGhostButton(
                        text = "Cancelar",
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                    )
                    MuButton(
                        text = "Criar",
                        onClick = {
                            onConfirmar(
                                nome,
                                email.ifBlank { null },
                                personagens.toList(),
                            )
                            onDismiss()
                        },
                        enabled = valido,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}
