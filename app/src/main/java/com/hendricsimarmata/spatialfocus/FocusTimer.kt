package com.hendricsimarmata.spatialfocus

/** Core state for the floating focus timer panel. */
class FocusTimer(private val durationMinutes: Int = 25) {
    var remainingSeconds: Int = durationMinutes * 60
        private set
    var isRunning: Boolean = false
        private set

    fun start() { isRunning = true }
    fun pause() { isRunning = false }
    fun reset() {
        remainingSeconds = durationMinutes * 60
        isRunning = false
    }
    fun tick() {
        if (isRunning && remainingSeconds > 0) remainingSeconds--
        if (remainingSeconds == 0) isRunning = false
    }
    fun label(): String = "%02d:%02d".format(remainingSeconds / 60, remainingSeconds % 60)
}
