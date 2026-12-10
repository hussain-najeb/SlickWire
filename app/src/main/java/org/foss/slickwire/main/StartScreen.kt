package org.foss.slickwire.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import org.foss.slickwire.ui.Colors
import org.foss.slickwire.ui.TerminalTextBox
import org.foss.slickwire.ui.TopBar

@Composable
fun StartScreen() {

    val navController = rememberNavController()

    TopBar(
        title = "Terminal",
        navController = navController,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Colors.background),
        ) {

            Box(
                modifier = Modifier
                    .padding(8.dp)

            ) {
                TerminalTextBox(
                    modifier =,
                    state =,
                    onSubmit =
                )
            }

        }
    }
}