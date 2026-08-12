package dev.deftu.voxal.metadata.metadata

import org.gradle.api.Action
import org.gradle.api.model.ObjectFactory
import org.gradle.kotlin.dsl.domainObjectContainer
import javax.inject.Inject

abstract class ModPersonContainer @Inject constructor(private val objects: ObjectFactory) {
    val container = objects.domainObjectContainer(ModPerson::class)

    fun author(
        name: String,
        action: Action<ModContact>? = null
    ) {
        person(name, isContributor = false, action)
    }

    fun contributor(
        name: String,
        action: Action<ModContact>? = null
    ) {
        person(name, isContributor = true, action)
    }

    fun person(
        name: String,
        isContributor: Boolean,
        action: Action<ModContact>? = null
    ) {
        container.maybeCreate(name).also { person ->
            person.isContributor.set(isContributor)
            if (action != null) {
                person.contact.set(objects.newInstance(ModContact::class.java))
                action.execute(person.contact.get())
            }
        }
    }
}