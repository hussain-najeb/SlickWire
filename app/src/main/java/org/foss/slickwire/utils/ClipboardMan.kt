package org.foss.slickwire.utils

import android.content.ClipData
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.Clipboard

suspend fun Copy(clipboard: Clipboard, text: String) {
    val clipData = ClipData.newPlainText("copy command", text)
    clipboard.setClipEntry(ClipEntry(clipData))
}

suspend fun Paste(clipboard: Clipboard): String? {
    return clipboard.getClipEntry()
        ?.clipData
        ?.takeIf { it.itemCount > 0 }
        ?.getItemAt(0)
        ?.text
        ?.toString()
}
