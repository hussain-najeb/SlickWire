package org.foss.slickwire.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun <T> SegButtons(
    modifier: Modifier = Modifier,
    options: List<Pair<T, String>>,
    selectedOption: T,
    onValueChange: (T) -> Unit,
    enabled: Boolean = true
) {
    val selectedIndex = options.indexOfFirst { it.first == selectedOption }

    BoxWithConstraints(
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(9.dp))
            .background(Colors.inActiveSegButton)
            .padding(5.dp)
            .selectableGroup()
    ) {
        val segmentWidth = maxWidth / options.size
        val indicatorOffset by animateDpAsState(
            targetValue = segmentWidth * selectedIndex.coerceAtLeast(0),
            animationSpec = tween(200, easing = FastOutSlowInEasing)
        )
        if (selectedIndex >= 0) {
            Box(modifier = Modifier.matchParentSize()) {
                Box( modifier = Modifier
                        .offset(x = indicatorOffset)
                        .width(segmentWidth)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(6.dp))
                        .background(Colors.activeSegButton)
                )
            }
        }
        Row {
            options.forEach { option ->
                val value = option.first
                Box(
                    Modifier
                        .weight(1f)
                        .height(38.dp)
                        .selectable(
                            selected = value == selectedOption,
                            enabled = enabled,
                            role = Role.RadioButton,
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onValueChange(value) },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = option.second,
                        style = CompFonts.normalCardText,
                        color = if (enabled) Colors.white else Colors.white.copy(alpha = 0.4f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
fun ExampleSegButton() {
    val options = listOf(
        "something" to "Something",
        "added" to "Added",
        "third" to "Third"
    )
    var selected by remember { mutableStateOf("something") }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        SegButtons(
            options = options,
            selectedOption = selected,
            onValueChange = { selected = it }
        )
    }
}