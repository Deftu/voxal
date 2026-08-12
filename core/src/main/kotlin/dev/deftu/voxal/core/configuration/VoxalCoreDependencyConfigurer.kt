package dev.deftu.voxal.core.configuration

import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import org.gradle.api.Project
import org.gradle.api.artifacts.dsl.DependencyHandler
import javax.inject.Inject

abstract class VoxalCoreDependencyConfigurer : VoxalCoreConfigurer {
    @get:Inject
    abstract val project: Project

    @get:Inject
    abstract val dependencies: DependencyHandler

    override fun configure(extension: VoxalCoreExtension) {
        project.afterEvaluate {
            extension.dependencies.container.configureEach { dep ->
                val group = dep.group.orNull ?: return@configureEach // This might only be for metadata or releasing purposes
                val module = dep.module.get()
                val mavenVersion = dep.version.orNull?.asMaven()

                val notation = if (mavenVersion != null) "$group:$module:$mavenVersion" else "$group:$module"
                project.logger.lifecycle("Adding dependency: $notation to configuration ${dep.configurationName.get()}")
                dependencies.add(dep.configurationName.get(), notation)
            }
        }
    }
}