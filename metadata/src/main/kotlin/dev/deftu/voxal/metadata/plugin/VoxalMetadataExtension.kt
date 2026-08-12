package dev.deftu.voxal.metadata.plugin

import dev.deftu.voxal.core.ModId
import dev.deftu.voxal.metadata.metadata.FabricMetadata
import dev.deftu.voxal.metadata.metadata.ForgeLikeInfo
import dev.deftu.voxal.metadata.metadata.ModContact
import dev.deftu.voxal.metadata.metadata.ModDependency
import dev.deftu.voxal.metadata.metadata.ModPerson
import dev.deftu.voxal.metadata.metadata.ModPersonContainer
import dev.deftu.voxal.metadata.resolveDirCreating
import org.gradle.api.Action
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.Project
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import org.gradle.kotlin.dsl.*
import org.gradle.kotlin.dsl.newInstance
import java.io.File
import javax.inject.Inject

abstract class VoxalMetadataExtension @Inject constructor(
    private val project: Project,
    private val objects: ObjectFactory
) {
    val generatedResourcesDirectory: File by lazy {
        project.layout.buildDirectory.get().asFile
            .resolveDirCreating("generated")
            .resolveDirCreating("resources")
    }

    private val peopleContainer = objects.newInstance<ModPersonContainer>()

    @get:Input
    abstract val id: Property<ModId>

    @get:Input
    abstract val name: Property<String>

    @get:Input
    abstract val version: Property<String>

    @get:Input
    @get:Optional
    abstract val description: Property<String>

    @get:Input
    @get:Optional
    abstract val icon: Property<String>

    @get:Input
    @get:Optional
    abstract val dependencies: NamedDomainObjectContainer<ModDependency>

    @get:Input
    @get:Optional
    abstract val license: Property<String>

    @get:Input
    @get:Optional
    abstract val contact: Property<ModContact>

    @get:Input
    @get:Optional
    val people: NamedDomainObjectContainer<ModPerson>
        get() = peopleContainer.container

    @get:Input
    @get:Optional
    abstract val mixins: ListProperty<String>

    @get:Input
    @get:Optional
    abstract val fabric: Property<FabricMetadata>

    @get:Input
    @get:Optional
    abstract val forgeLike: Property<ForgeLikeInfo>

    init {
        contact.convention(objects.newInstance<ModContact>())
        fabric.convention(objects.newInstance<FabricMetadata>())
        forgeLike.convention(objects.newInstance<ForgeLikeInfo>())
    }

    fun dependencies(action: Action<NamedDomainObjectContainer<ModDependency>>) {
        action.execute(dependencies)
    }

    fun dependency(id: String, action: Action<ModDependency> = Action {  }) {
        dependencies.create(id, action)
    }

    fun contact(action: Action<ModContact>) {
        contact.orNull?.let(action::execute)
    }

    fun fabric(action: Action<FabricMetadata>) {
        fabric.orNull?.let(action::execute)
    }

    fun forgeLike(action: Action<ForgeLikeInfo>) {
        forgeLike.orNull?.let(action::execute)
    }

    fun people(action: Action<ModPersonContainer>) {
        action.execute(peopleContainer)
    }
}