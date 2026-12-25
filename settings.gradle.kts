pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
        // PICO Spatial SDK artifacts are published to the Volcengine Maven repository.
        maven {
            url = uri("https://artifact.bytedance.com/repository/Volcengine")
            name = "Volcengine"
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://artifact.bytedance.com/repository/Volcengine")
            name = "Volcengine"
        }
    }
}

rootProject.name = "SpatialFocus"
include(":app")
