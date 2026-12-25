package com.hendricsimarmata.spatialfocus

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Text
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.Form
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.pico.spatial.ui.foundation.dsl.VolumeAlignment
import com.pico.spatial.ui.foundation.dsl.WindowContainer
import com.pico.spatial.ui.foundation.dsl.WindowContainerSize
import com.pico.spatial.ui.platform.containers.LocalSpatialNavigator
import com.pico.spatial.ui.platform.resize.ContainerResizeType
import com.pico.spatial.ui.platform.resize.VolumeBasePanelType
import kotlinx.coroutines.delay

/** Id of the companion task-board panel, opened from the timer panel. */
private const val TASK_BOARD_ID = "TaskBoard"

/**
 * Spatial Focus registers two native spatial panels with PICO OS 6:
 *
 * 1. The default planar window container — the floating focus timer.
 * 2. A volumetric window container — the task-card board that sits beside
 *    the timer in the room, opened through [LocalSpatialNavigator].
 */
fun mainApp(scope: SpatialAppScope) = with(scope) {
    DefaultWindowContainer {
        PicoTheme { FocusTimerPanel() }
    }
    WindowContainer(
        id = TASK_BOARD_ID,
        form = Form.Volumetric,
        defaultSize = WindowContainerSize(720.dp, 560.dp, 420.dp),
        resizeType = ContainerResizeType.ContentSize,
        volumeAlignment = VolumeAlignment.Tilted,
        defaultVolumeBasePanelType = VolumeBasePanelType.Default,
        enableMaterialBackground = true,
    ) {
        PicoTheme { TaskBoardPanel() }
    }
}

@Composable
private fun FocusTimerPanel() {
    val navigator = LocalSpatialNavigator.current
    val timer = remember { FocusTimer(durationMinutes = 25) }
    var label by remember { mutableStateOf(timer.label()) }
    var running by remember { mutableStateOf(false) }
    var scene by remember { mutableStateOf(AmbientScene.QUIET_ROOM) }

    LaunchedEffect(running) {
        while (running) {
            delay(1_000L)
            timer.tick()
            label = timer.label()
            if (!timer.isRunning) running = false
        }
    }

    Column(
        Modifier.fillMaxSize().padding(40.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Text("Spatial Focus")
        Text(scene.displayName)
        Text(label)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                if (running) timer.pause() else timer.start()
                running = timer.isRunning
            }) {
                Text(if (running) "Pause" else "Start focus")
            }
            Button(onClick = {
                timer.reset()
                running = false
                label = timer.label()
            }) {
                Text("Reset")
            }
            Button(onClick = { navigator.openWindowContainer(TASK_BOARD_ID, tag = "tasks") }) {
                Text("Open task cards")
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AmbientScene.entries.forEach { option ->
                Button(onClick = { scene = option }) {
                    Text(option.displayName)
                }
            }
        }
    }
}

@Composable
private fun TaskBoardPanel() {
    val navigator = LocalSpatialNavigator.current
    val board = remember {
        TaskBoard().apply {
            add(TaskCard("Read one chapter", estimatedMinutes = 25))
            add(TaskCard("Review notes", estimatedMinutes = 15))
            add(TaskCard("Plan tomorrow", estimatedMinutes = 10))
        }
    }
    // Recomposition trigger when a card is toggled.
    var revision by remember { mutableStateOf(0) }
    val cards = remember(revision) { board.all() }

    Column(
        Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("Task cards")
        cards.forEach { card ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    card.toggle()
                    revision++
                }) {
                    Text(if (card.done) "Done" else "To do")
                }
                Text("${card.title} · ${card.estimatedMinutes} min")
            }
        }
        Text("${board.remaining().size} remaining")
        Button(onClick = { navigator.closeWindowContainer() }) {
            Text("Close task cards")
        }
    }
}
