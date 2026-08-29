package com.example.myapplication.ui.mu

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Paleta e estilos inspirados na interface do MU Online (Season 2):
 * pedra escura, pergaminho, molduras douradas/bronze e brasa/sangue.
 */
object Mu {
    val Night = Color(0xFF07060A)
    val Abyss = Color(0xFF0E0B12)
    val DeepBrown = Color(0xFF1B120A)
    val Panel = Color(0xFF130E0A)
    val PanelRaised = Color(0xFF1E1712)

    val Bronze = Color(0xFF6E4A22)
    val Gold = Color(0xFFC7A24B)
    val GoldBright = Color(0xFFF3DD95)

    val Blood = Color(0xFF6E1A12)
    val Ember = Color(0xFFC4451F)
    val EmberBright = Color(0xFFEE7B3C)

    val Parchment = Color(0xFFEADCBB)
    val TextDim = Color(0xFF9E8A63)

    val Online = Color(0xFF66C060)
    val Offline = Color(0xFF9E3B2E)
    val Safe = Color(0xFF4FA3C7)

    /** Molduras do MU são quase retas, com um leve chanfro. */
    val PanelShape = CutCornerShape(6.dp)
    val ButtonShape = CutCornerShape(4.dp)
    val ChipShape = RoundedCornerShape(2.dp)

    val GoldBorder = Brush.verticalGradient(listOf(GoldBright, Gold, Bronze))
    val EmberBorder = Brush.verticalGradient(listOf(EmberBright, Ember, Blood))

    val PanelFill =
        Brush.verticalGradient(listOf(PanelRaised.copy(alpha = 0.92f), Panel.copy(alpha = 0.94f)))
    val ButtonFill = Brush.verticalGradient(listOf(Color(0xFF3A2A18), Color(0xFF1C130B)))
    val ButtonFillPressed = Brush.verticalGradient(listOf(Color(0xFF52351C), Color(0xFF2A1B0E)))

    val TitleStyle = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        letterSpacing = 3.sp,
        color = GoldBright,
        shadow = Shadow(color = Ember, blurRadius = 24f),
    )

    val LabelStyle = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        letterSpacing = 2.sp,
        color = Gold,
    )

    val BodyStyle = TextStyle(
        fontFamily = FontFamily.Serif,
        fontSize = 14.sp,
        color = Parchment,
    )
}
