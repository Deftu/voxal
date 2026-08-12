package dev.deftu.voxal.metadata.metadata

import dev.deftu.voxal.core.VoxalVersionConstraint
import org.gradle.api.Named
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.kotlin.dsl.property
import javax.inject.Inject

abstract class ModDependency @Inject constructor(
    objects: ObjectFactory,
    @JvmField val name: String
) : Named {
    @get:Input
    @get:Optional
    @get:JvmName("getIsMandatory")
    val isMandatory: Property<Boolean> = objects.property()

    @get:Input
    val version: Property<VoxalVersionConstraint> = objects.property()

    @get:Input
    @get:Optional
    val ordering: Property<DependencyOrdering> = objects.property()

    @Input
    override fun getName(): String {
        return this.name
    }
}