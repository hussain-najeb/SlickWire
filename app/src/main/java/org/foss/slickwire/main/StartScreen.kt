package org.foss.slickwire.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Colors.background),
        ) {

            TerminalTextBox(
                modifier = ,
                state = ,
                onSubmit =
            )




        }
    }
}