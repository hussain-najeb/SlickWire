package org.foss.slickwire.main

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import org.foss.slickwire.termLogic.TermViewModel
import org.foss.slickwire.ui.*

@Composable
fun StartScreen(
    state: TermViewModel = viewModel()
) {

    val navController = rememberNavController() // add this in an app navigator later as a source of truth


    val textState = rememberTextFieldState()
    val messages by state.messages.collectAsStateWithLifecycle()


    TopBar(
        title = "Terminal",
        navController = navController,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .background(Colors.background)
                .fillMaxSize()
                .consumeWindowInsets(innerPadding)
                .imePadding(),
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(messages, key = { it.id }) { bubble ->
                    UserBubble(userText = bubble.command)

                    AnimatedVisibility(
                        visible = bubble.output.isNotEmpty() || bubble.running
                    ) {
                        TermTextBubble(terminalText = bubble.output)
                    }
                }
            }

            TerminalTextBox(
                modifier = Modifier.padding(15.dp),
                state = textState,
                onSubmit = {
                    val cmd = textState.text.toString().trim()
                    if (cmd.isNotEmpty()) {
                        state.commandRunner(cmd)
                        textState.clearText()
                    }
                }
            )
        }
    }
}