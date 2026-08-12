package dev.deftu.voxal.core.configuration

import dev.deftu.voxal.core.plugin.VoxalCoreExtension

interface VoxalCoreConfigurer {
    fun configure(extension: VoxalCoreExtension)
}