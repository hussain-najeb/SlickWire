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
    val background: Color = Color(0xFF222226), // for background, this also is used in the text for the highlight button
    val headerBar: Color = Color(0xFF343437), // for app top bar color
    val card: Color = Color(0xFF343437), // card colors, container color at least
    val separator: Color = Color(0xFF202025), // color of separator line
    val lightComp: Color = Color(0xFF434347), // for components who are not pressed but need to be highlighted
    val pressedComponents: Color = Color(0xFF565659), // for buttons that need to be a curtain color when pressed
    val highlightedButton: Color = Color(0xFFebebee), // default color for high priority buttons
    val activeComponents: Color = Color(0xFF7f8a96), // this is for the focused items that need to seem activated
    val utilitiesColor: Color = Color(0xFF28282c), // for something like the sidebar or the dropdown or some utility boxes
    val white: Color = Color.White,
    val offWhiteColor: Color = Color(0x99FFFFFF),
    val activeSegButton: Color = Color(0xff6d6d6f),
    val inActiveSegButton: Color = Color(0xFF48484b),
    val transparent: Color = Color.Transparent,
)

val Colors = ColorPallet()

val AppFont = FontFamily(
    Font(R.font.adwaita_sans_regular, FontWeight.Normal), // 400
    Font(R.font.adwaita_sans_large,   FontWeight.Medium),    // 500
    Font(R.font.adwaita_sans_big,     FontWeight.SemiBold),  // 600
)

val JetbrainsMono = FontFamily(
    Font(
        resId = R.font.jetbrainsmono_regular,
        weight = FontWeight.Normal
    )
)

// component fonts
object CompFonts {
    val largeText = TextStyle( // title1
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 27.sp
    )
    val labelText = TextStyle( // title2
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp
    )
    val largeCardsText = TextStyle( // title4,
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp
    )
    val heading = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        textAlign = TextAlign.Center,
        )

    val userText = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        textAlign = TextAlign.End,

    )

    val termText = TextStyle(
        fontFamily = JetbrainsMono,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        textAlign = TextAlign.Start
    )

    val normalCardText = TextStyle( // body
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp
    )
    val cardDescriptionText = TextStyle( // caption
        fontFamily = AppFont,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    )
    val button = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Medium,
        fontSize = 15.sp,
    )
    val textField = TextStyle(
        fontFamily = AppFont,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        color = Colors.white,
        textAlign = TextAlign.Start
    )
}