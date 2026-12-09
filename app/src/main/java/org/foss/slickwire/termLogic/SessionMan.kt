package org.foss.slickwire.termLogic

import android.util.Log
import com.termux.terminal.TerminalEmulator
import com.termux.terminal.TerminalSession
import com.termux.terminal.TerminalSessionClient

class SessionMan(
    private val onOutput: (String) -> Unit,
    private val onFinish: (exitCode: Int) -> Unit
): TerminalSessionClient {

    override fun onTextChanged(changedSession: TerminalSession) {
        val text = changedSession.emulator?.screen?.transcriptText ?: return
        onOutput(text)
    }

    override fun onSessionFinished(finishedSession: TerminalSession) {
        val finalOut = finishedSession.emulator?.screen?.transcriptText.orEmpty()
        onOutput(finalOut)
        onFinish(finishedSession.exitStatus)
    }


    // don't pay much attention to this a lot, boilerplate!
    override fun onTitleChanged(changedSession: TerminalSession) {}
    override fun onCopyTextToClipboard(session: TerminalSession, text: String) {}
    override fun onPasteTextFromClipboard(session: TerminalSession?) {}
    override fun onBell(session: TerminalSession) {}
    override fun onColorsChanged(session: TerminalSession) {}
    override fun onTerminalCursorStateChange(state: Boolean) {}
    override fun getTerminalCursorStyle(): Int = TerminalEmulator.DEFAULT_TERMINAL_CURSOR_STYLE

    override fun logError(tag: String?, message: String?) { Log.e(tag ?: "Term", message ?: "") }
    override fun logWarn(tag: String?, message: String?) { Log.w(tag ?: "Term", message ?: "") }
    override fun logInfo(tag: String?, message: String?) {}
    override fun logDebug(tag: String?, message: String?) {}
    override fun logVerbose(tag: String?, message: String?) {}
    override fun logStackTraceWithMessage(tag: String?, message: String?, e: Exception?) {
        Log.e(tag ?: "Term", message ?: "", e)
    }
    override fun logStackTrace(tag: String?, e: Exception?) {
        Log.e(tag ?: "Term", "Stack trace", e)
    }

}