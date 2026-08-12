package dev.deftu.voxal.metadata.generator

import dev.deftu.voxal.metadata.GenerateMetadataTask
import java.io.File

fun interface MetadataGenerator {
    fun generate(
        extension: GenerateMetadataTask,
        resourcesDir: File
    )
}
