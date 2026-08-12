package dev.deftu.voxal.core.version

object MinecraftVersionParser {
    private val MODERN_REGEX = "^(?<drop>\\d{2,})\\.(?<minor>\\d+)(?:\\.(?<patch>\\d+))?(?:-(?<classifier>snapshot|pre|rc)-(?<build>\\d+))?$".toRegex(RegexOption.IGNORE_CASE)
    private val RELEASE_REGEX = "^1\\.(?<minor>\\d+)(?:\\.(?<patch>\\d+))?(?:[- ]?(?<classifier>pre|rc|Pre-Release)[ ]?(?:(?<revision>\\d+))?)?$".toRegex(RegexOption.IGNORE_CASE)
    private val SNAPSHOT_REGEX = "^(?<year>\\d{2})w(?<week>\\d{2})(?<revision>[a-z])$".toRegex(RegexOption.IGNORE_CASE)

    fun parse(version: String): MinecraftVersion {
        return tryParseModern(version)
            ?: tryParseRelease(version)
            ?: tryParseSnapshot(version)
            ?: throw IllegalArgumentException("Could not parse '$version' as a valid Minecraft version.")
    }

    fun hasMinecraftVersion(value: String): Boolean {
        return MODERN_REGEX.containsMatchIn(value) || RELEASE_REGEX.containsMatchIn(value) || SNAPSHOT_REGEX.containsMatchIn(value)
    }

    private fun tryParseModern(version: String): ModernMinecraftVersion? {
        val match = MODERN_REGEX.find(version) ?: return null
        val groups = match.groups

        val drop = groups["drop"]!!.value.toInt()
        val minor = groups["minor"]!!.value.toInt()
        val patch = groups["patch"]?.value?.toInt() ?: 0
        val classifier = groups["classifier"]?.value?.lowercase()
        val build = groups["build"]?.value?.toInt()

        val rawValue = (drop * 10_000) + (minor * 100) + patch
        return ModernMinecraftVersion(rawValue, classifier, build)
    }

    private fun tryParseRelease(version: String): ReleaseMinecraftVersion? {
        val match = RELEASE_REGEX.find(version) ?: return null
        val groups = match.groups

        val minor = groups["minor"]!!.value.toInt()
        val patch = groups["patch"]?.value?.toInt() ?: 0
        val classifier = groups["classifier"]?.value
        val revision = groups["revision"]?.value?.toInt()

        val rawValue = (1 * 10_000) + (minor * 100) + patch
        return ReleaseMinecraftVersion(rawValue, classifier, revision)
    }

    private fun tryParseSnapshot(version: String): SnapshotMinecraftVersion? {
        val match = SNAPSHOT_REGEX.find(version) ?: return null
        val groups = match.groups

        val year = groups["year"]!!.value.toInt()
        val week = groups["week"]!!.value.toInt()
        val revision = groups["revision"]!!.value

        return SnapshotMinecraftVersion(year, week, revision)
    }
}