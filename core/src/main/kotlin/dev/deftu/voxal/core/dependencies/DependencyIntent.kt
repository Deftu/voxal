package dev.deftu.voxal.core.dependencies

enum class DependencyIntent {
    REQUIRED,
    OPTIONAL,
    INCLUDED,
    TEST;

    val isRequired: Boolean get() = this == REQUIRED
}