package dev.deftu.voxal.metadata.metadata

import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional

interface FabricEntrypointInfo {
    @get:Input
    val type: Property<String>

    @get:Input
    val path: Property<String>

    @get:Input
    @get:Optional
    val adapter: Property<String>
}