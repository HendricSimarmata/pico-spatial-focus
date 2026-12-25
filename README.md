# Spatial Focus

A calm spatial focus-timer room for PICO, built in native Kotlin with the
**PICO OS 6 Spatial SDK**. A floating timer panel, a volumetric task-card
board beside it, and gentle ambient scene choices — arranged around you in
the room instead of squeezed onto a phone screen.

Built for **Build with AI – PICO Space Program** (Track A: Android/Kotlin).

> Status: starter spatial implementation. The project structure, SDK setup
> and panels follow the official PICO Spatial SDK documentation, but it has
> **not yet been tested on a physical PICO headset**. Emulator verification
> is the next step (see below).

## Spatial panels

The app registers two native spatial panels (`WindowContainer`s) with
PICO OS 6, in `MainApp.kt`:

1. **Focus timer** — the default planar window container. A 25-minute focus
   timer with start/pause/reset and ambient scene selection
   (Quiet room, Rainy window, Night library).
2. **Task cards** — a volumetric window container opened from the timer
   panel through `LocalSpatialNavigator`. Task cards can be marked done;
   the board shows how many remain.

## How the PICO Spatial SDK is wired up

- **Dependencies** (`gradle/libs.versions.toml`, `app/build.gradle.kts`):
  the PICO Spatial SDK BOM manages all spatial artifact versions.

  ```kotlin
  implementation(platform("com.pico.spatial:bom:6.3.4"))
  implementation("com.pico.spatial.core:core")
  implementation("com.pico.spatial.foundation:foundation")
  implementation("com.pico.spatial.ui:foundation")
  implementation("com.pico.spatial.ui:platform")
  implementation("com.pico.spatial.ui:design")
  ```

  The artifacts resolve from the Volcengine Maven repository
  (`https://artifact.bytedance.com/repository/Volcengine`), declared in
  `settings.gradle.kts`. SDK 6.3.4 is the version the official docs
  recommend for PICO OS 6 v6.3.

- **Entry point** (`SpatialApplication.kt`): a spatial app does not start
  from a regular Activity UI. The `Application` calls the Spatial SDK
  `launch(::mainApp)`, and `mainApp` registers the window containers.

- **Launcher + manifest** (`LaunchActivity.kt`, `AndroidManifest.xml`):
  the launcher activity extends `SpatialLaunchActivity`, and its
  `pico.spatial.windowcontainer.*` meta-data declares the default spatial
  window container (id, style, default size in dp, resize behaviour,
  world scale, caption bar, material background).

- **Targets**: `compileSdk 36`, `minSdk 35` (PICO OS 6), `arm64-v8a`.
  The Spatial UI bundles its own Compose runtime, so the stock
  `androidx.compose` artifacts are excluded in `app/build.gradle.kts`.

## Project layout

```
app/src/main/
  AndroidManifest.xml                  spatial window-container declaration
  java/com/hendricsimarmata/spatialfocus/
    SpatialApplication.kt              Spatial SDK entry point (launch)
    LaunchActivity.kt                  SpatialLaunchActivity stub
    MainApp.kt                         timer panel + volumetric task board
    FocusTimer.kt                      timer state
    TaskCard.kt                        task cards + board
    AmbientScene.kt                    ambient scene choices
```

## Build and run

Prerequisites:

- Android Studio with the **PICO Spatial Plugin** (6.3.x, matching the
  SDK's major.minor version) and JDK 17+
- Android SDK Platform 36
- PICO Emulator (PICO OS 6) or a PICO OS 6 device

```bash
./gradlew :app:assembleDebug
```

Then run the `app` configuration from Android Studio onto the PICO
Emulator, or install the APK with adb:

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

The timer panel should appear as a floating spatial window; "Open task
cards" opens the volumetric task board beside it.

## Roadmap

- Verify in the PICO Emulator and record a demo
- Break timer (25/5 presets) and session history
- Ambient scene panels with spatial audio
- Persist task cards between sessions

## References

- Create and run a spatial project (official PICO docs):
  https://developer.picoxr.com/document/spatial-sdk/create-your-first-spatial-app/
