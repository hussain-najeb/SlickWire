package org.foss.slickwire.termLogic

sealed class TermStateMan { // app wide state manager
    data object Idle : TermStateMan()
    data object TermRunning : TermStateMan()
    data object TermDone : TermStateMan()
} // TODO. add functionality to it, as when the term is done , have save history options and
    // delete and all that then this refreshes all the screen back to idle