package dev.deftu.voxal.core.version

import org.gradle.api.JavaVersion

class ReleaseMinecraftVersion(
    val value: Int,
    private val extractedClassifier: String? = null,
    val revision: Int? = null,
) : LegacyMinecraftVersion {
    enum class Classifier(vararg val value: String) {
        PRE_RELEASE("pre", "Pre Release"),
        RELEASE_CANDIDATE("rc");
    }

    override val isRelease: Boolean = extractedClassifier == null
    override val isSnapshot: Boolean = false
    override val javaVersion: JavaVersion
        get() = when {
            minor >= 21 -> JavaVersion.VERSION_21
            minor == 20 && patch >= 5  -> JavaVersion.VERSION_21
            minor >= 18 -> JavaVersion.VERSION_17
            minor >= 17 -> JavaVersion.VERSION_16
            else -> JavaVersion.VERSION_1_8
        }

    override val fabricId: String by lazy {
        buildString {
            append(major).append('.').append(minor)
            if (patch != 0) append('.').append(patch)

            if (classifier != null && revision != null) {
                val fabricClassifier = if (classifier == Classifier.PRE_RELEASE) "beta" else "rc"
                append("-${fabricClassifier}.$revision")
            }
        }
    }

    val major: Int = value / 10_000
    val minor: Int = value / 100 % 100
    val patch: Int = value % 100
    val classifier = Classifier.entries.firstOrNull { it.value.contains(extractedClassifier ?: "") }

    override fun compare(other: MinecraftVersion): Int {
        // If it ain't legacy, don't even bother, this is definitely older
        if (other !is LegacyMinecraftVersion) return -1

        // We can't tell if a snapshot is newer or older unless we use actual release times
        if (other is SnapshotMinecraftVersion) return releaseTime.compareTo(other.releaseTime)

        other as ReleaseMinecraftVersion
        if (value != other.value) return value.compareTo(other.value)
        if (classifier == null && other.classifier != null) return 1
        if (classifier != null && other.classifier == null) return -1

        if (classifier != null && other.classifier != null) {
            if (classifier != other.classifier) return classifier.compareTo(other.classifier)
            return (revision ?: 0).compareTo(other.revision ?: 0)
        }

        return 0
    }

    override fun toString(): String = buildString {
        append(major).append('.').append(minor)
        if (patch != 0) append('.').append(patch)

        if (classifier != null) {
            // Keep Mojang's weird "Pre-Release" spacing intact if it was provided that way
            if (extractedClassifier == "Pre-Release") {
                append(" Pre-Release ")
            } else {
                append('-').append(classifier.value.first())
            }

            revision?.let(::append)
        }
    }
}