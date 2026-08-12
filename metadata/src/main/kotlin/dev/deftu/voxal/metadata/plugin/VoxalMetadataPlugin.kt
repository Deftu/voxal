package dev.deftu.voxal.metadata.plugin

import dev.deftu.kit.core.plugin.KitCorePlugin
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import dev.deftu.voxal.core.plugin.VoxalCorePlugin
import dev.deftu.voxal.metadata.GeneratableModLoader
import dev.deftu.voxal.metadata.GenerateMetadataTask
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import net.peanuuutz.tomlkt.Toml
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.kotlin.dsl.findByType
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.register

class VoxalMetadataPlugin : Plugin<Project> {
    companion object {
        const val GROUP_NAME = "voxal"
        const val EXTENSION_NAME = "metadata"
        const val TASK_NAME = "generateMetadata"

        @OptIn(ExperimentalSerializationApi::class)
        val json = Json {
            ignoreUnknownKeys = true
            encodeDefaults = true
            explicitNulls = false
            prettyPrint = true
            prettyPrintIndent = " ".repeat(4)
        }

        val toml = Toml {
            ignoreUnknownKeys = true
        }
    }

    override fun apply(target: Project) {
        target.plugins.apply(KitCorePlugin::class.java)
        target.plugins.apply(VoxalCorePlugin::class.java)

        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val extension = coreExtension.extensions.create(EXTENSION_NAME, VoxalMetadataExtension::class.java)
        includeGeneratedResources(target = target, extension = extension)

        val generateMetadataTask = target.tasks.register<GenerateMetadataTask>(TASK_NAME) {
            group = GROUP_NAME
            description = "Generates the mod metadata for your given mod loader"

            val minecraftVersion = coreExtension.minecraftVersion.get()
            val modLoader = coreExtension.modLoader.get()
            generatableModLoader.set(GeneratableModLoader.from(modLoader, minecraftVersion))
            id.set(extension.id)
            modName.set(extension.name)
            version.set(extension.version)
            modDescription.set(extension.description)
            icon.set(extension.icon)
            dependencies.addAll(extension.dependencies)
            license.set(extension.license)
            contact.set(extension.contact)
            people.addAll(extension.people)
            mixins.set(extension.mixins)
            fabric.set(extension.fabric)
            forgeLike.set(extension.forgeLike)

            // Injected properties
            this.minecraftVersion.set(minecraftVersion)
            loaderVersion.set(coreExtension.loaderVersion)
            coreDependencies.addAll(coreExtension.dependencies.container)

            outputDirectory.set(extension.generatedResourcesDirectory)
        }

        target.tasks.named("processResources").configure { task ->
            task.dependsOn(generateMetadataTask)
        }
    }

    private fun includeGeneratedResources(target: Project, extension: VoxalMetadataExtension) {
        val sourceSets = target.extensions.findByType<SourceSetContainer>()
        if (sourceSets == null) {
            target.logger.warn("Source sets not found, skipping resource inclusion")
            return
        }

        val mainSourceSet = sourceSets.findByName("main")
        if (mainSourceSet == null) {
            target.logger.warn("Main source set not found, skipping resource inclusion")
            return
        }

        mainSourceSet.resources.srcDir(extension.generatedResourcesDirectory)
    }
}
