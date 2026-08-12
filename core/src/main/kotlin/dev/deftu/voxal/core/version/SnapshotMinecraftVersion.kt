package dev.deftu.voxal.core.version

import org.gradle.api.JavaVersion

class SnapshotMinecraftVersion(
    val year: Int,
    val week: Int,
    val revision: String,
) : LegacyMinecraftVersion {
    override val isRelease: Boolean = false
    override val isSnapshot: Boolean = true
    override val javaVersion: JavaVersion
        get() = when {
            year >= 24 && week >= 14 -> JavaVersion.VERSION_21 // 24w14a+
            year >= 21 && week >= 19 -> JavaVersion.VERSION_17 // 21w19a+
            year >= 20 && week >= 45 -> JavaVersion.VERSION_16 // 20w45a+
            else -> JavaVersion.VERSION_1_8
        }

    override val fabricId: String by lazy {
        "alpha.$year.$week.$revision"
    }

    override fun compare(other: MinecraftVersion): Int {
        // If it ain't legacy, don't even bother, this is definitely older
        if (other !is LegacyMinecraftVersion) return -1

        // We can't tell if a release is newer or older unless we use actual release times
        if (other is ReleaseMinecraftVersion) return releaseTime.compareTo(other.releaseTime)

        other as SnapshotMinecraftVersion
        if (year != other.year) return year.compareTo(other.year)
        if (week != other.week) return week.compareTo(other.week)
        if (revision != other.revision) return revision.compareTo(other.revision)

        return 0
    }

    /**
     * Returns a padded string of the snapshot version, f.ex: 25w01a
     */
    override fun toString(): String {
        return buildString {
            append(year)
            append("w")
            append(week.toString().padStart(2, '0'))
            append(revision)
        }
    }

    /**
     * Alphabetical indexing approach to convert the revision string to a number for comparison purposes
     */
    private fun revisionToNumber(): Int {
        return revision.fold(0) { acc, char -> acc + char.code }
    }
}