package com.hendricsimarmata.spatialfocus

/** Gentle ambient panels for the quiet focus room. */
enum class AmbientScene(val displayName: String, val panelCount: Int) {
    QUIET_ROOM("Quiet room", 3),
    RAINY_WINDOW("Rainy window", 4),
    NIGHT_LIBRARY("Night library", 5)
}

class SceneController {
    var current: AmbientScene = AmbientScene.QUIET_ROOM
        private set
    fun select(scene: AmbientScene) { current = scene }
}
