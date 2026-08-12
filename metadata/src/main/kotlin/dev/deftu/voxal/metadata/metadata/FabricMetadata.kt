package dev.deftu.voxal.metadata.metadata

import org.gradle.api.Action
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.kotlin.dsl.listProperty
import org.gradle.kotlin.dsl.newInstance
import javax.inject.Inject

abstract class FabricMetadata @Inject constructor(
    private val objects: ObjectFactory
) {
    @get:Input
    @get:Optional
    abstract val environment: Property<Environment>

    @get:Input
    @get:Optional
    abstract val entrypoints: MapProperty<String, ListProperty<FabricEntrypointInfo>>

    fun entrypoint(type: String, action: Action<FabricEntrypointInfo>) {
        val map = entrypoints.getOrElse(emptyMap()).toMutableMap()
        val list = map.getOrPut(type) { objects.listProperty<FabricEntrypointInfo>() }
        val newInstance = objects.newInstance(FabricEntrypointInfo::class)
        action.execute(newInstance)
        list.add(newInstance)
        entrypoints.set(map)
    }

    fun entrypoint(type: String, path: String, action: Action<FabricEntrypointInfo> = Action {  }) {
        entrypoint(type) { info ->
            info.path.set(path)
            action.execute(info)
        }
    }
}