package org.foss.slickwire.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import org.foss.slickwire.R
import org.foss.slickwire.ui.buttons.StandardButton

@Composable
fun TopBar(
    modifier: Modifier = Modifier,
    title: String,
    image: Int? = null,
    onClick: (() -> Unit)? = null,
    snackbarHost: (@Composable () -> Unit)? = null,
    navController: NavController,
    content: @Composable (PaddingValues) -> Unit
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(
        rememberTopAppBarState(),
        canScroll = { true }
    )

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = Color.Unspecified,
        snackbarHost = snackbarHost ?: {},
        topBar = {
            Column {
                MediumTopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Colors.headerBar,
                        scrolledContainerColor = Colors.headerBar,
                        navigationIconContentColor = Colors.white,
                        titleContentColor = Colors.white,
                        actionIconContentColor = Colors.white
                    ),
                    scrollBehavior = scrollBehavior,
                    title = {
                        Text(
                            text = title,
                            style = CompFonts.heading,
                            modifier = Modifier.padding(8.dp),
                            softWrap = true,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    },
                    navigationIcon = {
                        BackButton(navController)
                    },
                    actions = { if (onClick != null && image != null) StandardButton(image = image, onClick = onClick) }
                )
                HorizontalDivider(
                    thickness = 1.dp,
                    color = Colors.separator
                )
            }
        },
        content = content
    )
}


@Composable
private fun BackButton(navController: NavController) {

    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val color by animateColorAsState(
        targetValue = if (pressed) Colors.highlightedPressed else Colors.transparent,
        animationSpec = tween(150)
    )

    IconButton(
        modifier = Modifier.size(36.dp),
        onClick = { navController.popBackStack() },
        shapes = IconButtonShapes(RoundedCornerShape(6.dp)),
        colors = IconButtonColors(
            containerColor = color,
            contentColor = Colors.white,
            disabledContainerColor = Color.Unspecified,
            disabledContentColor = Color.Unspecified
        ),
        interactionSource = interaction
    ) {
        Icon(
            painterResource(R.drawable.back_button),
            contentDescription = null,
            tint = Colors.white
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
fun exampleTopBar() {

    val navController = rememberNavController()
    Column(modifier = Modifier.fillMaxSize().padding(40.dp)) {
        TopBar(
            title = "something about a title",
            navController = navController,
            image = R.drawable.back_button,
            onClick = {}
        ) {

        }
    }


}