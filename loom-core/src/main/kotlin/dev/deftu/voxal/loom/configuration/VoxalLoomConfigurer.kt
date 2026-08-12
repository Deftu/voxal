package dev.deftu.voxal.loom.configuration

import org.gradle.api.Project

interface VoxalLoomConfigurer {
    fun configure(target: Project)
}