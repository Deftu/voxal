package dev.deftu.voxal.core

import org.intellij.lang.annotations.Pattern
import java.io.Serializable

data class ModId(@param:Pattern(REGEX) val value: String) : Serializable {
    companion object {
        const val REGEX = "^[a-z][a-z0-9_\\-]{1,63}$"
    }

    init {
        require(value.matches(Regex(REGEX))) {
            "Invalid Mod ID '$value'. Mod IDs must be lowercase, alphanumeric, start with a letter, and be 2-64 characters long."
        }
    }

    override fun toString(): String = value
}