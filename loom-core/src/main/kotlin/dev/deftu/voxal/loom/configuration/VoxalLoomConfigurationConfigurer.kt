package dev.deftu.voxal.loom.configuration

import dev.deftu.voxal.core.plugin.VoxalConfigurations
import dev.deftu.voxal.core.plugin.VoxalCoreExtension
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

abstract class VoxalLoomConfigurationConfigurer : VoxalLoomConfigurer {
    override fun configure(target: Project) {
        val coreExtension = target.extensions.getByType<VoxalCoreExtension>()
        val configs = target.configurations

        target.afterEvaluate {
            val isUnobfuscated = coreExtension.isUnobfuscated.get()
            val implementation = if (isUnobfuscated) "implementation" else "modImplementation"
            val api = if (isUnobfuscated) "api" else "modApi"
            val compileOnly = if (isUnobfuscated) "compileOnly" else "modCompileOnly"
            val runtimeOnly = if (isUnobfuscated) "runtimeOnly" else "modRuntimeOnly"

            configs.named(implementation).configure { cfg ->
                cfg.extendsFrom(configs.getByName(VoxalConfigurations.IMPLEMENTATION))
            }

            configs.named(api).configure { cfg ->
                cfg.extendsFrom(configs.getByName(VoxalConfigurations.API))
            }

            configs.named(compileOnly).configure { cfg ->
                cfg.extendsFrom(configs.getByName(VoxalConfigurations.COMPILE_ONLY))
            }

            configs.named(runtimeOnly).configure { cfg ->
                cfg.extendsFrom(configs.getByName(VoxalConfigurations.RUNTIME_ONLY))
            }
        }
    }
}