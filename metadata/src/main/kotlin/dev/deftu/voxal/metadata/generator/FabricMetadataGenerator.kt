package dev.deftu.voxal.metadata.generator

import dev.deftu.voxal.metadata.generator.models.FabricModJsonV1
import dev.deftu.voxal.metadata.generator.models.FabricPerson
import dev.deftu.voxal.metadata.metadata.ModContact
import dev.deftu.voxal.metadata.metadata.ModPerson
import dev.deftu.voxal.metadata.plugin.VoxalMetadataPlugin
import dev.deftu.voxal.metadata.resolveFileCreating
import kotlinx.serialization.encodeToString

val FabricMetadataGenerator: MetadataGenerator = MetadataGenerator { task, resourcesDir ->
    // We can only support one mod for Fabric. Others will be ignored and the user has already been warned about it
    val fabric = task.fabric.orNull
    val contact = task.contact.orNull

    val data = FabricModJsonV1(
        id = task.id.get().value,
        version = task.version.get(),
        name = task.modName.get(),
        description = task.modDescription.orNull,
        icon = task.icon.orNull,
        license = task.license.orNull,

        contact = mapContact(contact),

        authors = mapPeople(task.people.filter { !it.isContributor.get() }),
        contributors = mapPeople(task.people.filter { it.isContributor.get() }),

        mixins = task.mixins.orNull,
        environment = fabric?.environment?.orNull?.descriptor,

        entrypoints = fabric?.entrypoints?.orNull?.mapValues { (_, entries) ->
            entries.get().map { it.path.get() }
        },

        depends = buildMap {
            put("minecraft", "~${task.minecraftVersion.get().fabricId}")
            task.loaderVersion.orNull?.let { put("fabricloader", ">=$it") }

            task.coreDependencies.forEach { put(it.modId.get().value, it.version.get().asSemver()) }
            task.dependencies.forEach { put(it.name, it.version.get().asSemver()) }
        }.takeIf { it.isNotEmpty() }
    )

    val file = resourcesDir.resolveFileCreating("fabric.mod.json")
    file.writeText(VoxalMetadataPlugin.json.encodeToString(data))
}

private fun mapContact(contact: ModContact?): Map<String, String>? {
    if (contact == null) return null
    return buildMap {
        contact.email.orNull?.let { put("email", it) }
        contact.irc.orNull?.let { put("irc", it) }
        contact.homepage.orNull?.let { put("homepage", it) }
        contact.issues.orNull?.let { put("issues", it) }
        contact.sources.orNull?.let { put("sources", it) }
        contact.extraFields.orNull?.forEach { (k, v) -> put(k, v) }
    }.takeIf { it.isNotEmpty() }
}

private fun mapPeople(people: List<ModPerson>): List<FabricPerson>? {
    return people.map { person ->
        val contactMap = mapContact(person.contact.orNull)
        if (contactMap != null) {
            FabricPerson.Detailed(name = person.name, contact = contactMap)
        } else {
            FabricPerson.Simple(name = person.name)
        }
    }.takeIf { it.isNotEmpty() }
}