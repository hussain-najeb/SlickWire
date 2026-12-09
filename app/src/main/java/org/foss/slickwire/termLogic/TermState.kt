package org.foss.slickwire.termLogic

sealed class TermState {
    data object Idle : TermState()
    data object Typing : TermState()
    data object CommandRunning : TermState()
    data object FinishedCommand : TermState()
}