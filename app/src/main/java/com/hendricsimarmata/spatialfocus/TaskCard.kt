package com.hendricsimarmata.spatialfocus

/** A task card arranged around the user in the focus room. */
data class TaskCard(
    val title: String,
    val estimatedMinutes: Int = 25,
    var done: Boolean = false
) {
    fun toggle() { done = !done }
}

class TaskBoard {
    private val cards = mutableListOf<TaskCard>()
    fun add(card: TaskCard) { cards += card }
    fun remaining(): List<TaskCard> = cards.filter { !it.done }
    fun all(): List<TaskCard> = cards.toList()
}
