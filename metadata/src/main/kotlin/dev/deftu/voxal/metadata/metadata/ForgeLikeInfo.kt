package dev.deftu.voxal.metadata.metadata

import dev.deftu.voxal.core.VoxalVersionConstraint
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.kotlin.dsl.property
import javax.inject.Inject

abstract class ForgeLikeInfo @Inject constructor(private val objects: ObjectFactory) {
    @get:Input
    @get:Optional
    val loader: Property<String> = objects.property()

    @get:Input
    @get:Optional
    val loaderVersion: Property<VoxalVersionConstraint> = objects.property()

    @get:Input
    @get:Optional
    @get:JvmName("getIsClientOnly")
    val isClientOnly: Property<Boolean> = objects.property()
}