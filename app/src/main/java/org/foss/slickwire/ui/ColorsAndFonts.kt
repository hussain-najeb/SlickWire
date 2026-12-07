package org.foss.slickwire.ui

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import org.foss.slickwire.R

@Immutable
data class ColorPallet(
    val accent: Color = Color(0xFF3584E4), // this is blue
    val background: Color = Color(0xFF242424), // for background
    val white: Color = Color.White,
    val headerBar: Color = Color(0xFF303030), // for app top bar color
    val card: Color = Color(0x14FFFFFF), // card colors, container color at least
    val offWhiteColor: Color = Color(0x99FFFFFF),
    val separator: Color = Color(0x14FFFFFF), // color of separator line
)

val Colors = ColorPallet()

val AppFont = FontFamily(
    Font(R.font.adwaita_sans_regular, FontWeight.Normal), // 400
    Font(R.font.adwaita_sans_large,   FontWeight.Medium),    // 500
    Font(R.font.adwaita_sans_big,     FontWeight.SemiBold),  // 600
)

object CompFonts {
    val title1 = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 27.sp
    )
    val title2 = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp
    )
    val title3 = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp
    )
    val title4 = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp
    )
    val heading = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        textAlign = TextAlign.Center,
        )
    val body = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp
    )
    val captionHeading = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp
    )
    val caption = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    )
}