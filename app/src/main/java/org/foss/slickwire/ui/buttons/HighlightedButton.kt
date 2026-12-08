package org.foss.slickwire.ui.buttons

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonShapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.foss.slickwire.ui.Colors
import org.foss.slickwire.ui.CompFonts

@Composable
fun HighButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit
) {
    val [inter, pressed] = presserVals()

    val color by animateColorAsState(
        targetValue = if (pressed) Colors.offWhiteColor else Colors.highlightedButton,
        animationSpec = tween(150)
    )
    Button(
        modifier = modifier.heightIn(40.dp),
        onClick = onClick,
        shapes = ButtonShapes(shape = RoundedCornerShape(6.dp), pressedShape = RoundedCornerShape(6.dp)),
        colors = ButtonColors(
            containerColor = color,
            contentColor = Colors.highlightedButton,
            disabledContainerColor = Color.Unspecified,
            disabledContentColor = Color.Unspecified
        ),
        interactionSource = inter
    ) {
        Text(
            text = text,
            color = Colors.background,
            style = CompFonts.button
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
fun ExampleHighButton() {
    Column(modifier = Modifier.fillMaxSize().padding(40.dp)) {
        HighButton(
            text = "Code",
            onClick = {

            }
        )
    }
}