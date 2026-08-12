package dev.deftu.voxal.core.dependencies

import dev.deftu.voxal.core.ModId
import dev.deftu.voxal.core.plugin.VoxalConfigurations
import org.gradle.api.Action
import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.newInstance
import javax.inject.Inject

abstract class ModDependencies @Inject constructor(private val objects: ObjectFactory) {
    val container: NamedDomainObjectContainer<VoxalModDependency> = objects.domainObjectContainer(VoxalModDependency::class.java) { name ->
        objects.newInstance<VoxalModDependency>(name).apply {
            modId.convention(ModId(name))
            module.convention(name)
            intent.convention(DependencyIntent.REQUIRED)
            configurationName.convention(VoxalConfigurations.IMPLEMENTATION)
        }
    }

    fun mod(
        provider: Provider<MinimalExternalModuleDependency>,
        action: Action<VoxalModDependency> = Action {  }
    ) {
        val name = provider.get().module.name

        container.create(name) { dep ->
            dep.group.set(provider.map { it.module.group })
            dep.module.set(provider.map { it.module.name })

            val requiredVersion = provider.get().versionConstraint.requiredVersion
            if (requiredVersion.isNotBlank()) {
                dep.version(requiredVersion)
            }

            action.execute(dep)
        }
    }

    fun mod(name: String, action: Action<VoxalModDependency> = Action {  }) {
        container.create(name) { dep ->
            action.execute(dep)
        }
    }
}