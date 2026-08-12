package dev.deftu.voxal.core.info

import dev.deftu.kit.core.properties.propertyResolver
import dev.deftu.voxal.core.version.MinecraftVersion
import org.gradle.api.Project

sealed class MCInfo {
    companion object {
        private val REVISIONS: List<() -> MCInfo> = listOf(
            { MCInfoV0() }
        )

        @JvmStatic
        fun get(project: Project): MCInfo {
            val revision = project.propertyResolver.intOr("voxal.minecraft.revision", default = 0)
            if (revision < 0) {
                throw IllegalArgumentException("MCInfo revision cannot be negative ($revision)")
            }

            if (revision >= REVISIONS.size) {
                throw IllegalArgumentException(
                    "MCInfo revision $revision is not available. (Latest: ${REVISIONS.size - 1}) " +
                        "Please Substratum or check which revisions are available."
                )
            }

            return REVISIONS[revision]().also(MCInfo::doInitialize)
        }
    }

    private var isInitialized = false

    open var parent: MCInfo? = null
        protected set

    open var fabricLoaderVersion: String = ""
        protected set

    open var fabricLanguageKotlinVersion: String = ""
        protected set

    val fabricYarnVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val fabricApiVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val fabricModMenuDefinitions: MutableMap<MinecraftVersion, Pair<String, String>> = mutableMapOf()
    val legacyFabricYarnVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val legacyFabricApiVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val kotlinForForgeVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val forgeVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val mcpDefinitions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val neoForgeVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()
    val parchmentVersions: MutableMap<MinecraftVersion, String> = mutableMapOf()

    abstract fun initialize()

    fun inheritFrom(other: MCInfo) {
        parent = other

        fabricLoaderVersion = other.fabricLoaderVersion
        fabricLanguageKotlinVersion = other.fabricLanguageKotlinVersion

        fabricYarnVersions.putAll(other.fabricYarnVersions)
        fabricApiVersions.putAll(other.fabricApiVersions)
        fabricModMenuDefinitions.putAll(other.fabricModMenuDefinitions)
        legacyFabricYarnVersions.putAll(other.legacyFabricYarnVersions)
        legacyFabricApiVersions.putAll(other.legacyFabricApiVersions)
        kotlinForForgeVersions.putAll(other.kotlinForForgeVersions)
        forgeVersions.putAll(other.forgeVersions)
        mcpDefinitions.putAll(other.mcpDefinitions)
        neoForgeVersions.putAll(other.neoForgeVersions)
        parchmentVersions.putAll(other.parchmentVersions)
    }

    fun getFabricYarnVersion(version: MinecraftVersion): String {
        return fabricYarnVersions[version]
            ?: throw IllegalArgumentException("No Fabric Yarn version found for $version")
    }

    fun getFabricApiVersion(version: MinecraftVersion): String {
        return fabricApiVersions[version]
            ?: throw IllegalArgumentException("No Fabric API version found for $version")
    }

    fun getFabricModMenuDefinition(version: MinecraftVersion): Pair<String, String> {
        return fabricModMenuDefinitions[version]
            ?: throw IllegalArgumentException("No Fabric Mod Menu definition found for $version")
    }

    fun getLegacyFabricYarnVersion(version: MinecraftVersion): String {
        return legacyFabricYarnVersions[version]
            ?: throw IllegalArgumentException("No Legacy Fabric Yarn version found for $version")
    }

    fun getLegacyFabricApiVersion(version: MinecraftVersion): String {
        return legacyFabricApiVersions[version]
            ?: throw IllegalArgumentException("No Legacy Fabric API version found for $version")
    }

    fun getKotlinForForgeVersion(version: MinecraftVersion): String {
        return kotlinForForgeVersions
            .filter { (key, _) -> key <= version }
            .maxByOrNull { (key, _) -> key }?.value
            ?: throw IllegalArgumentException("No Kotlin for Forge version found for $version")
    }

    fun getForgeVersion(version: MinecraftVersion): String {
        return forgeVersions[version]
            ?: throw IllegalArgumentException("No Forge version found for $version")
    }

    fun getMcpDefinition(version: MinecraftVersion): String {
        val definition = mcpDefinitions[version]
            ?: throw IllegalArgumentException("No MCP definition found for $version")
        return "de.oceanlabs.mcp:mcp_$definition"
    }

    fun getNeoForgeVersion(version: MinecraftVersion): String {
        return neoForgeVersions[version]
            ?: throw IllegalArgumentException("No NeoForge version found for $version")
    }

    fun getParchmentVersionOrNull(version: MinecraftVersion): String? {
        return parchmentVersions[version]
    }

    private fun doInitialize() {
        if (isInitialized) return
        parent?.doInitialize()
        parent?.let(::inheritFrom)
        initialize()
        isInitialized = true
    }
}
