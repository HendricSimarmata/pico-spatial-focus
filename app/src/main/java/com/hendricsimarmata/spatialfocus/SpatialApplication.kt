package com.hendricsimarmata.spatialfocus

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch

/**
 * PICO Spatial SDK entry point.
 *
 * A spatial app does not start from a regular Activity UI. The Application
 * hands the spatial app scope to [mainApp], which registers the window
 * containers (spatial panels) that PICO OS 6 places around the user.
 */
class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
