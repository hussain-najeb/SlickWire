package org.foss.slickwire.ui.buttons

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonShapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.foss.slickwire.R
import org.foss.slickwire.ui.Colors



@Composable
fun StandardButton(
    modifier: Modifier = Modifier,
    image: Int,
    onClick: () -> Unit,
) {
    val [inter, pressed] = presserVals()
    val color by animateColorAsState(
        targetValue = if (pressed) Colors.lightComp else Colors.transparent,
        animationSpec = tween(150)
    )

    IconButton(
        modifier = modifier
            .size(40.dp)
            .hoverable(inter),
        onClick = onClick,
        shapes = IconButtonShapes(RoundedCornerShape(6.dp)),
        colors = IconButtonColors(
            containerColor = color,
            contentColor = Colors.white,
            disabledContainerColor = Color.Unspecified,
            disabledContentColor = Color.Unspecified
        ),
        interactionSource = inter
    ) {
        Icon(
            painterResource(image),
            contentDescription = null,
            tint = Colors.white
        )
    }
}

@Composable
fun presserVals(): Pair<MutableInteractionSource, Boolean> {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    return interactionSource to pressed
}


@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
fun ExampleStandardButton() {
    Column(modifier = Modifier.fillMaxSize().padding(40.dp)) {
        StandardButton(
            image = R.drawable.back_button,
            onClick = {

            }
        )
    }
}