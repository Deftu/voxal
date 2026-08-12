package dev.deftu.voxal.core.version.manifest

import dev.deftu.kit.core.utils.globalCacheDirectory
import kotlinx.serialization.json.Json
import org.gradle.api.Project
import java.time.OffsetDateTime
import java.util.concurrent.ConcurrentHashMap

object MojangManifestHandler {
    private val cachedVersionReleaseTimes = ConcurrentHashMap<String, OffsetDateTime>()
    private var isManifestLoaded = false

    private val jsonParser = Json { ignoreUnknownKeys = true }

    fun initialize(project: Project) {
        if (isManifestLoaded) return

        val manifestJsonString = project.providers.of(MojangManifestValueSource::class.java) { spec ->
            spec.parameters.cacheDirectory.set(project.globalCacheDirectory.resolve("voxal"))
        }.orNull
        if (manifestJsonString != null) {
            val manifest = jsonParser.decodeFromString<MojangVersionManifest>(manifestJsonString)
            for (entry in manifest.versions) {
                cachedVersionReleaseTimes[entry.id] = OffsetDateTime.parse(entry.releaseTime)
            }
        }

        isManifestLoaded = true
    }

    fun getReleaseTime(id: String): OffsetDateTime {
        return cachedVersionReleaseTimes[id] ?: OffsetDateTime.MIN
    }
}