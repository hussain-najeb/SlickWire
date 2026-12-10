package org.foss.slickwire.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun UserBubble(text: String) {

    Box(
        modifier = Modifier
            .padding(5.dp)
            .clip(RoundedCornerShape(8.dp))
            .fillMaxWidth()
            .background(Colors.activeComponents)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(9.dp),
            style = CompFonts.userText,
            maxLines = 10,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF222226)
@Composable
fun UserTextButton() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        UserBubble(text = "kernel something something about an outdated linux android kernel")
    }
}