package org.foss.slickwire.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TerminalTextBox(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    onSubmit: () -> Unit = {}
) {

    var focused by remember { mutableStateOf(false) }
    val color by animateColorAsState(
        targetValue = if (focused) Colors.activeComponents else Colors.transparent,
        animationSpec = tween(150)
    )

    BasicTextField(
        state = state,
        textStyle = CompFonts.textField,
        cursorBrush = SolidColor(Colors.activeComponents),
        lineLimits = TextFieldLineLimits.MultiLine(maxHeightInLines = 5),
        keyboardOptions = KeyboardOptions(
            autoCorrectEnabled = false,
            imeAction = ImeAction.Done
        ),
        onKeyboardAction = KeyboardActionHandler { onSubmit() },
        modifier = modifier
            .onFocusChanged { focused = it.isFocused }
            .fillMaxWidth(),
        decorator = { inner ->
            Box(
                Modifier
                    .fillMaxWidth()
                    .heightIn(min = 60.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Colors.card)
                    .border(
                        width = if (focused) 2.dp else 0.dp,
                        color = color,
                        shape = RoundedCornerShape(6.dp),
                    )
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (state.text.isEmpty()) {
                    Text(
                        "Type Command",
                        style = CompFonts.textField,
                        color = Color.White.copy(alpha = 0.5f)
                    )
                }
                inner()
            }
        },
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
fun ExampleTextField() {
    val state = TextFieldState()
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        TerminalTextBox(state = state, onSubmit = { } )
    }
}

