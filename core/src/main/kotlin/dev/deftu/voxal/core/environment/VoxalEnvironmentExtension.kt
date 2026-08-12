package dev.deftu.voxal.core.environment

import dev.deftu.voxal.core.Side
import dev.deftu.voxal.core.VoxalVersionConstraint
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.SetProperty
import org.gradle.kotlin.dsl.mapProperty
import org.gradle.kotlin.dsl.property
import org.gradle.kotlin.dsl.setProperty
import javax.inject.Inject

abstract class VoxalEnvironmentExtension @Inject constructor(objects: ObjectFactory) {
    val devAuthVersion: Property<VoxalVersionConstraint> = objects.property()
    val mixinExtrasVersion: Property<VoxalVersionConstraint> = objects.property()

    val runArguments: MapProperty<Side, MutableMap<String, String>> = objects.mapProperty()
    val disabledRunConfigs: SetProperty<Side> = objects.setProperty()
    val tweakClasses: MapProperty<Side, MutableList<String>> = objects.mapProperty()

    @JvmOverloads
    fun argument(key: String, value: String, side: Side = Side.COMMON) {
        val map = runArguments.getOrElse(mutableMapOf())
        map.getOrPut(side) { mutableMapOf() }[key] = value
        runArguments.set(map)
    }

    fun disableRunConfigs(side: Side) {
        val set = disabledRunConfigs.getOrElse(mutableSetOf())
        set.add(side)
        disabledRunConfigs.set(set)
    }

    @JvmOverloads
    fun tweaker(value: String, side: Side = Side.COMMON) {
        val map = tweakClasses.getOrElse(mutableMapOf())
        map.getOrPut(side) { mutableListOf() }.add(value)
        tweakClasses.set(map)
        argument("--tweakClass", value, side)
    }
}