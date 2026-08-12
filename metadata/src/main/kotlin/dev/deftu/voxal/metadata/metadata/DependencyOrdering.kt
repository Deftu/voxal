package dev.deftu.voxal.metadata.metadata

enum class DependencyOrdering {
    /**
     * No specific ordering is required.
     */
    NONE,

    /**
     * The dependency must be loaded before the mod.
     */
    BEFORE,

    /**
     * The dependency must be loaded after the mod.
     */
    AFTER,
}
