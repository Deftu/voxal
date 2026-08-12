package dev.deftu.voxal.core

enum class MappingFlavor {
    /**
     * Official Mojang mappings ("Mojmap").
     * Default for Voxal and strictly required for MC 26.1+.
     *
     * On versions where Mojmap does not exist, such as legacy 1.15-, MCP is selected as an
     * "official-like" alternative.
     */
    OFFICIAL,

    /**
     * The default mappings provided by your chosen mod loader.
     * e.g., Yarn for Fabric, Mojmap for (Neo)Forge, MCP for Legacy Forge
     */
    LOADER_PREFERENCE,

    /**
     * Parchment mappings. Layered Mojmap with community-provided parameter names and Javadocs.
     * On unsupported versions, the behavior is the same as [OFFICIAL].
     */
    PARCHMENT,
}