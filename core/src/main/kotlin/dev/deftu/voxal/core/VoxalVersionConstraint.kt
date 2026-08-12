package dev.deftu.voxal.core

import java.io.Serializable

sealed interface VoxalVersionConstraint : Serializable {
    companion object {
        @JvmStatic
        fun range(
            start: String? = null,
            end: String? = null,
            isStartInclusive: Boolean = true,
            isEndInclusive: Boolean = false
        ): VoxalVersionConstraint {
            return Range(start, end, isStartInclusive, isEndInclusive)
        }

        @JvmStatic
        fun minimum(version: String): VoxalVersionConstraint {
            return Range(start = version, end = null, isStartInclusive = true)
        }

        @JvmStatic
        fun maximum(version: String): VoxalVersionConstraint {
            return Range(start = null, end = version, isStartInclusive = false, isEndInclusive = true)
        }

        @JvmStatic
        fun exact(version: String): VoxalVersionConstraint {
            return Exact(version)
        }

        @JvmStatic
        fun raw(raw: String): VoxalVersionConstraint {
            return Raw(raw)
        }
    }

    data class Range(
        val start: String?,
        val end: String?,
        val isStartInclusive: Boolean = true,
        val isEndInclusive: Boolean = false
    ) : VoxalVersionConstraint

    data class Exact(val version: String) : VoxalVersionConstraint

    data class Raw(val raw: String) : VoxalVersionConstraint

    fun asMaven(): String = when (this) {
        is Range -> buildString {
            append(if (isStartInclusive) "[" else "(")
            append(start ?: "")
            append(",")
            append(end ?: "")
            append(if (isEndInclusive) "]" else ")")
        }

        is Exact -> "[$version]" // match Maven’s exact format
        is Raw -> raw
    }

    fun asSemver(): String = when (this) {
        is Range -> listOfNotNull(
            start?.let { (if (isStartInclusive) ">=" else ">") + it },
            end?.let { (if (isEndInclusive) "<=" else "<") + it }
        ).joinToString(" ")

        is Exact -> version
        is Raw -> raw
    }
}