package dev.deftu.voxal.metadata.metadata

import org.gradle.api.Action
import org.gradle.api.Named
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.kotlin.dsl.property
import javax.inject.Inject

abstract class ModPerson @Inject constructor(
    objects: ObjectFactory,
    @JvmField val name: String
) : Named {
    @get:Input
    @get:JvmName("getIsContributor")
    val isContributor: Property<Boolean> = objects.property()

    @get:Input
    @get:Optional
    val contact: Property<ModContact> = objects.property()

    fun contact(action: Action<ModContact>) {
        contact.orNull?.let(action::execute)
    }

    @Input
    override fun getName(): String {
        return this.name
    }
}