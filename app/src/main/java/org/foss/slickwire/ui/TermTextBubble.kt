package org.foss.slickwire.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.foss.slickwire.R
import org.foss.slickwire.termLogic.TermViewModel
import org.foss.slickwire.ui.buttons.StandardButton
import org.foss.slickwire.utils.Copy

@Composable
fun TermTextBubble(
    terminalText: String,
    viewModel: TermViewModel // TODO, add a longpress drop down that adds options like copy, rerun, and save maybe segkilling the thing
) {

    val clipboard = LocalClipboard.current
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .padding(5.dp)
                .clip(RoundedCornerShape(8.dp))
                .width(310.dp)
                .background(Colors.utilitiesColor)
        ) {
            Text(
                text = terminalText,
                modifier = Modifier.padding(9.dp),
                style = CompFonts.termText,
                color = Colors.white
            )
        }
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterEnd,
        ) {
            Row(
                modifier = Modifier.wrapContentSize(),
                horizontalArrangement = Arrangement.spacedBy(25.dp) // REMEMBER, "horizontal" IS LEFT TO RIGHT!
            ) {
                StandardButton(
                    modifier = Modifier.padding(4.dp),
                    image = R.drawable.copy,
                    onClick = { scope.launch { Copy(clipboard, terminalText) } }
                )
                StandardButton(
                    modifier = Modifier.padding(4.dp),
                    image = R.drawable.redo,
                    onClick = {}
                )
                StandardButton(
                    modifier = Modifier.padding(4.dp),
                    image = R.drawable.terminate,
                    onClick = {
                        viewModel.
                    }
                )
            }
        }
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
private fun TerminalBubble() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        TermTextBubble(terminalText = "kernel  android kernel something something")
    }
}