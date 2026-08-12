package dev.deftu.voxal.core

import org.gradle.api.JavaVersion

/**
 * Returns a string which mod metadata files or Mixin configs
 * can read to identify this Java version. Only supports
 * [JavaVersion.VERSION_1_8], [JavaVersion.VERSION_16],
 * [JavaVersion.VERSION_17], and [JavaVersion.VERSION_21].
 * Other versions will return "UNKNOWN".
 */
val JavaVersion.asMetadataTag: String
    get() = when (this) {
        JavaVersion.VERSION_1_8 -> "JAVA_8"
        JavaVersion.VERSION_16 -> "JAVA_16"
        JavaVersion.VERSION_17 -> "JAVA_17"
        JavaVersion.VERSION_21 -> "JAVA_21"
        else -> "UNKNOWN"
    }
