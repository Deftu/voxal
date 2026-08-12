package dev.deftu.voxal.core.version.manifest

import org.gradle.api.provider.Property
import org.gradle.api.provider.ValueSource
import org.gradle.api.provider.ValueSourceParameters
import java.io.File
import java.net.URI

abstract class MojangManifestValueSource : ValueSource<String, MojangManifestValueSource.Params> {
    interface Params : ValueSourceParameters {
        val cacheDirectory: Property<File>
    }

    override fun obtain(): String? {
        val cacheFile = parameters.cacheDirectory.get().resolve("minecraft_versions.json")
        if (cacheFile.exists() && cacheFile.length() > 0) {
            return cacheFile.readText()
        }

        return try {
            val body = URI("https://launchermeta.mojang.com/mc/game/version_manifest_v2.json").toURL().readText()
            cacheFile.parentFile?.mkdirs()
            cacheFile.writeText(body)
            body
        } catch (e: Exception) {
            null
        }
    }
}