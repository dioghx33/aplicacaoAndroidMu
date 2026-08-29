package com.example.myapplication.ui.mu

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable

/** Moldura de pedra com borda dourada dupla, no espírito das janelas do MU. */
@Composable
fun MuPanel(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    ember: Boolean = false,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .clip(Mu.PanelShape)
            .background(Mu.PanelFill, Mu.PanelShape)
            .border(BorderStroke(1.dp, if (ember) Mu.EmberBorder else Mu.GoldBorder), Mu.PanelShape)
            .padding(2.dp)
            .border(BorderStroke(1.dp, Mu.Bronze.copy(alpha = 0.6f)), Mu.PanelShape)
            .padding(contentPadding),
    ) { content() }
}

/** Botão dourado com relevo e estado pressionado, estilo "OK / Cancelar" do MU. */
@Composable
fun MuButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    ember: Boolean = true,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val active = enabled && !loading

    Box(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(Mu.ButtonShape)
            .background(if (pressed) Mu.ButtonFillPressed else Mu.ButtonFill, Mu.ButtonShape)
            .border(BorderStroke(1.5.dp, if (ember) Mu.EmberBorder else Mu.GoldBorder), Mu.ButtonShape)
            .alpha(if (active) 1f else 0.45f)
            .clickable(
                interactionSource = interaction,
                indication = null,
                enabled = active,
                onClick = onClick,
            )
            .padding(horizontal = 22.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color = Mu.GoldBright,
                strokeWidth = 2.dp,
            )
        } else {
            Text(
                text = text.uppercase(),
                fontFamily = FontFamily.Serif,
                color = Mu.GoldBright,
                letterSpacing = 2.sp,
                fontSize = 15.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/** Botão "fantasma" (apenas contorno), para ações secundárias. */
@Composable
fun MuGhostButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Box(
        modifier = modifier
            .heightIn(min = 44.dp)
            .clip(Mu.ButtonShape)
            .border(BorderStroke(1.dp, Mu.Gold.copy(alpha = 0.7f)), Mu.ButtonShape)
            .alpha(if (enabled) 1f else 0.4f)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text.uppercase(),
            fontFamily = FontFamily.Serif,
            color = Mu.Gold,
            letterSpacing = 1.5.sp,
            fontSize = 13.sp,
            maxLines = 1,
        )
    }
}

@Composable
fun MuTitle(text: String, modifier: Modifier = Modifier) {
    Text(text = text.uppercase(), style = Mu.TitleStyle, textAlign = TextAlign.Center, modifier = modifier)
}

@Composable
fun MuLabel(text: String, modifier: Modifier = Modifier, color: Color = Mu.Gold) {
    Text(text = text.uppercase(), style = Mu.LabelStyle.copy(color = color), modifier = modifier)
}

@Composable
fun MuBody(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Mu.Parchment,
    maxLines: Int = Int.MAX_VALUE,
) {
    Text(
        text = text,
        style = Mu.BodyStyle.copy(color = color),
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier,
    )
}

/** Selo/etiqueta compacta (online, safe-zone, classe...). */
@Composable
fun MuChip(text: String, color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(Mu.ChipShape)
            .background(color.copy(alpha = 0.16f), Mu.ChipShape)
            .border(BorderStroke(1.dp, color.copy(alpha = 0.7f)), Mu.ChipShape)
            .padding(horizontal = 8.dp, vertical = 3.dp),
    ) {
        Text(
            text = text.uppercase(),
            fontFamily = FontFamily.Serif,
            fontSize = 10.sp,
            letterSpacing = 1.sp,
            color = color,
        )
    }
}

@Composable
fun MuTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    isPassword: Boolean = false,
    trailing: @Composable (() -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontFamily = FontFamily.Serif, letterSpacing = 1.sp) },
        singleLine = singleLine,
        trailingIcon = trailing,
        visualTransformation = if (isPassword) {
            androidx.compose.ui.text.input.PasswordVisualTransformation()
        } else {
            androidx.compose.ui.text.input.VisualTransformation.None
        },
        shape = CutCornerShape(4.dp),
        textStyle = Mu.BodyStyle,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Mu.Panel.copy(alpha = 0.85f),
            unfocusedContainerColor = Mu.Panel.copy(alpha = 0.75f),
            disabledContainerColor = Mu.Panel.copy(alpha = 0.5f),
            focusedIndicatorColor = Mu.Gold,
            unfocusedIndicatorColor = Mu.Bronze,
            cursorColor = Mu.GoldBright,
            focusedLabelColor = Mu.GoldBright,
            unfocusedLabelColor = Mu.TextDim,
            focusedTextColor = Mu.Parchment,
            unfocusedTextColor = Mu.Parchment,
        ),
        modifier = modifier.fillMaxWidth(),
    )
}

@Composable
fun MuDivider(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .heightIn(min = 1.dp)
            .background(Mu.GoldBorder),
    )
}

/** Linha "rótulo → valor" para as fichas de personagem. */
@Composable
fun MuStat(label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        MuLabel(label, color = Mu.TextDim)
        MuBody(value.ifBlank { "—" }, color = Mu.Parchment, maxLines = 1)
    }
}

/** Espaço reservado para ações no rodapé de um painel. */
@Composable
fun MuButtonRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}
