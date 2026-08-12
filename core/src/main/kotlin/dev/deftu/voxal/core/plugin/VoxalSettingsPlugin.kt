package dev.deftu.voxal.core.plugin

import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings

class VoxalSettingsPlugin : Plugin<Settings> {
    override fun apply(target: Settings) {
        // Simply acts as a way to distribute the Voxal version across all subprojects
    }
}