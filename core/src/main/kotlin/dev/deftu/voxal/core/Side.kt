package dev.deftu.voxal.core

enum class Side {
    COMMON,
    CLIENT,
    SERVER;

    val isCommon: Boolean get() = this == COMMON
    val isClient: Boolean get() = isCommon || this == CLIENT
    val isServer: Boolean get() = isCommon || this == SERVER

    val complement: Side?
        get() = when (this) {
            COMMON -> null
            CLIENT -> SERVER
            SERVER -> CLIENT
        }

    infix fun matches(other: Side): Boolean {
        return this == COMMON || other == COMMON || this == other
    }
}