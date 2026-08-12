package dev.deftu.voxal.metadata

import dev.deftu.voxal.core.ModId
import dev.deftu.voxal.core.dependencies.VoxalModDependency
import dev.deftu.voxal.core.version.MinecraftVersion
import dev.deftu.voxal.metadata.metadata.FabricMetadata
import dev.deftu.voxal.metadata.metadata.ForgeLikeInfo
import dev.deftu.voxal.metadata.metadata.ModContact
import dev.deftu.voxal.metadata.metadata.ModDependency
import dev.deftu.voxal.metadata.metadata.ModPerson
import org.gradle.api.DefaultTask
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Nested
import org.gradle.api.tasks.Optional
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.options.Option

@CacheableTask
abstract class GenerateMetadataTask : DefaultTask() {
    @get:OutputDirectory
    abstract val outputDirectory: DirectoryProperty

    @get:Input
    @get:Option(option = "modLoader", description = "The mod loader to generate metadata for [FABRIC, LEGACY_FORGE, MODERN_FORGE, NEOFORGE]")
    abstract val generatableModLoader: Property<GeneratableModLoader>

    @get:Input
    abstract val id: Property<ModId>

    @get:Input
    abstract val modName: Property<String>

    @get:Input
    abstract val version: Property<String>

    @get:Input
    @get:Optional
    abstract val modDescription: Property<String>

    @get:Input
    @get:Optional
    abstract val icon: Property<String>

    @get:Nested
    @get:Optional
    abstract val dependencies: NamedDomainObjectContainer<ModDependency>

    @get:Input
    @get:Optional
    abstract val license: Property<String>

    @get:Nested
    @get:Optional
    abstract val contact: Property<ModContact>

    @get:Nested
    @get:Optional
    abstract val people: NamedDomainObjectContainer<ModPerson>

    @get:Input
    @get:Optional
    abstract val mixins: ListProperty<String>

    @get:Nested
    @get:Optional
    abstract val fabric: Property<FabricMetadata>

    @get:Nested
    @get:Optional
    abstract val forgeLike: Property<ForgeLikeInfo>

    @get:Input
    abstract val minecraftVersion: Property<MinecraftVersion>

    @get:Input
    abstract val loaderVersion: Property<String>

    @get:Nested
    @get:Optional
    abstract val coreDependencies: NamedDomainObjectContainer<VoxalModDependency>

    @TaskAction
    fun generate() {
        val loader = generatableModLoader.get()
        val directory = outputDirectory.get().asFile
        directory.mkdirs()

        loader.metadataGenerator.generate(this, directory)
    }
}