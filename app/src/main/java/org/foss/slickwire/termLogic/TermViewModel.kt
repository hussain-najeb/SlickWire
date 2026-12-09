package org.foss.slickwire.termLogic

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.termux.terminal.TerminalSession
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.*


data class BubbleManager( // this class is for the individual bubble
    val id: UUID,
    val command: String,
    val running: Boolean = true,
    val output: String = "",
    val exitCode: Int? = null
)

const val columns = 20
const val rows = 20


class TermViewModel(application: Application): AndroidViewModel(application) {

    val cwd: String = getApplication<Application>().filesDir.absolutePath

    val env = arrayOf(
        "TERM=xterm-256color",
        "COLORTERM=truecolor",
        "HOME=$cwd",
        "TMPDIR=${getApplication<Application>().cacheDir.absolutePath}",
        "PATH=${System.getenv("PATH") ?: "/system/bin:/system/xbin"}",
        "LANG=C.UTF-8",
    )

    private val _state = MutableStateFlow<TermState>(TermState.Idle)
        val state = _state.asStateFlow()

    private val _messages = MutableStateFlow<List<BubbleManager>>(emptyList())
        val messages = _messages.asStateFlow()

    private val sessions = mutableMapOf<UUID, TerminalSession>()

    fun commandRunner(command: String) {
        val id = UUID.randomUUID()

        _state.value = TermState.CommandRunning

        _messages.update { it + BubbleManager(id = id, command = command) }

        val client = SessionMan(
            onOutput = { text ->
                _messages.update { list ->
                    list.map { if (it.id == id) it.copy(output = text) else it }
                }
            },
            onFinish = { code ->
                sessions.remove(id)
                _messages.update { list ->
                    list.map { if (it.id == id) it.copy(running = false, exitCode = code) else it }
                }
                _state.value =  if (sessions.isEmpty()) TermState.FinishedCommand else TermState.CommandRunning
            }
        )

        val session = TerminalSession(
            "/system/bin/sh",
            cwd,
            arrayOf("sh", "-c", command),
            env,
            2_000,
            client
        )
        sessions[id] = session
        session.updateSize(columns, rows, 0, 0)

    }

    override fun onCleared() {
        sessions.values.forEach { it.finishIfRunning() }
    }
}