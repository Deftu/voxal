package dev.deftu.voxal.core.version

import org.gradle.api.JavaVersion

class ModernMinecraftVersion(
    val value: Int,
    private val extractedClassifier: String? = null,
    val build: Int? = null,
) : MinecraftVersion {
    enum class Classifier(val value: String) {
        SNAPSHOT("snapshot"),
        PRE_RELEASE("pre"),
        RELEASE_CANDIDATE("rc");
    }

    override val isRelease: Boolean = extractedClassifier == null
    override val isSnapshot: Boolean = extractedClassifier != null
    override val javaVersion: JavaVersion = JavaVersion.VERSION_25

    override val fabricId: String by lazy {
        buildString {
            append("${year}.${drop}")
            if (patch != 0) {
                append(".${patch}")
            }

            if (classifier != null && build != null) {
                val fabricClassifier = if (classifier == Classifier.SNAPSHOT) "alpha" else classifier.value
                append("-${fabricClassifier}.$build")
            }
        }
    }

    val year: Int = value / 10_000
    val drop: Int = value / 100 % 100
    val patch: Int = value % 100
    val classifier = Classifier.entries.firstOrNull { it.value == extractedClassifier }

    override fun compare(other: MinecraftVersion): Int {
        // These are the latest possible versions and the other types will always be older
        if (other !is ModernMinecraftVersion) {
            return 1
        }

        if (value != other.value) return value.compareTo(other.value)
        if (classifier == null && other.classifier != null) return 1
        if (classifier != null && other.classifier == null) return -1

        if (classifier != null && other.classifier != null) {
            if (classifier != other.classifier) return classifier.compareTo(other.classifier)
            return (build ?: 0).compareTo(other.build ?: 0)
        }

        return 0
    }

    override fun toString(): String = buildString {
        append(year).append('.').append(drop)
        if (patch != 0) append('.').append(patch)
        if (extractedClassifier != null && build != null) {
            append('-').append(extractedClassifier).append('-').append(build)
        }
    }
}