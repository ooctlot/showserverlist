pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/releases")
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10"
    id("dev.kikugie.loom-back-compat") version "0.4.3"
}

rootProject.name = "showserverlist"

stonecutter {
    create(rootProject) {
        versions("1.21.11", "26.1.2", "26.2", "26.3")
        vcsVersion = "26.3"
    }
}
