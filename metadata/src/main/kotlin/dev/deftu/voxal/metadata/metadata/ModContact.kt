package dev.deftu.voxal.metadata.metadata

import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional

abstract class ModContact {
    @get:Input
    @get:Optional
    abstract val extraFields: MapProperty<String, String>

    @get:Input
    @get:Optional
    abstract val email: Property<String>

    @get:Input
    @get:Optional
    abstract val irc: Property<String>

    @get:Input
    @get:Optional
    abstract val homepage: Property<String>

    @get:Input
    @get:Optional
    abstract val issues: Property<String>

    @get:Input
    @get:Optional
    abstract val sources: Property<String>

    fun field(name: String, value: String) {
        extraFields.put(name, value)
    }
}