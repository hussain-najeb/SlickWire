package org.foss.slickwire.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun UserBubble(userText: String) {

    val clipboard = LocalClipboard.current
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .padding(5.dp)
            .clip(RoundedCornerShape(8.dp))
            .fillMaxWidth()
            .background(Colors.inActiveSegButton)
    ) {
        Text(
            text = userText,
            modifier = Modifier.padding(9.dp),
            style = CompFonts.userText,
            color = Colors.white
        )
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
private fun UserTextButton() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        UserBubble(userText = "kernel something something about an outdated linux android kernel something something")
    }
}