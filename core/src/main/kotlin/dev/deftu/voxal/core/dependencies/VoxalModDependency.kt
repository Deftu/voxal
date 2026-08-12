package dev.deftu.voxal.core.dependencies

import dev.deftu.voxal.core.ModId
import dev.deftu.voxal.core.VoxalVersionConstraint
import org.gradle.api.Named
import org.gradle.api.NamedDomainObjectProvider
import org.gradle.api.artifacts.Configuration
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.Provider
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Optional
import javax.inject.Inject

abstract class VoxalModDependency @Inject constructor(name: String) : Named {
    @get:Input
    abstract val modId: Property<ModId>

    @get:Input
    abstract val group: Property<String>

    @get:Input
    abstract val module: Property<String>

    @get:Input
    @get:Optional
    abstract val version: Property<VoxalVersionConstraint>

    @get:Input
    abstract val intent: Property<DependencyIntent>

    @get:Input
    abstract val configurationName: Property<String>

    @get:Input
    abstract val extraMetadata: MapProperty<String, String>

    @Input
    override fun getName(): String {
        return modId.get().toString()
    }

    fun version(version: String) {
        this.version.set(VoxalVersionConstraint.raw(version))
    }

    fun version(constraint: VoxalVersionConstraint) {
        this.version.set(constraint)
    }

    fun version(provider: Provider<String>) {
        this.version.set(provider.map(VoxalVersionConstraint::raw))
    }

    fun required() {
        this.intent.set(DependencyIntent.REQUIRED)
    }

    fun optional() {
        this.intent.set(DependencyIntent.OPTIONAL)
    }

    fun included() {
        this.intent.set(DependencyIntent.INCLUDED)
    }

    fun testOnly() {
        this.intent.set(DependencyIntent.TEST)
    }

    fun configuration(name: String) {
        this.configurationName.set(name)
    }

    fun configuration(provider: NamedDomainObjectProvider<Configuration>) {
        this.configurationName.set(provider.name)
    }

    fun configuration(configuration: Configuration) {
        this.configurationName.set(configuration.name)
    }

    fun extra(name: String, value: String) {
        this.extraMetadata.put(name, value)
    }

    fun extra(name: String, provider: Provider<String>) {
        this.extraMetadata.put(name, provider)
    }
}