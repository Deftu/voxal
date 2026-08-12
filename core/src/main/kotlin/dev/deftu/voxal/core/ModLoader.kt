package dev.deftu.voxal.core

enum class ModLoader(
    val publicName: String,
    vararg val values: String,
) {
    NEOFORGE("NeoForge", "neoforge", "neoforged"),
    FORGE("Forge", "forge"),
    FABRIC("Fabric", "fabric");

    override fun toString(): String = values.first()

    companion object {
        fun parse(value: String): ModLoader {
            return entries.firstOrNull { loader ->
                loader.values.any { it.equals(value, ignoreCase = true) }
            } ?: throw IllegalArgumentException("Unknown mod loader: $value")
        }

        fun containsLoaderName(value: String): Boolean {
            return entries.any { loader ->
                loader.values.any { it.equals(value, ignoreCase = true) }
            }
        }
    }
}