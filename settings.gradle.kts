pluginManagement {
    includeBuild("build-logic")

    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "KIBA SDK POC"
rootProject.buildFileName = "build.gradle.kts"

include(":app")
