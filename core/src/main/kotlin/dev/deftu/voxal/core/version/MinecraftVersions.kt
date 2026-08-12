package dev.deftu.voxal.core.version

import java.util.concurrent.ConcurrentHashMap

object MinecraftVersions {
    private val cache = ConcurrentHashMap<String, MinecraftVersion>()

    @JvmStatic
    val all: Collection<MinecraftVersion>
        get() = cache.values

    @JvmStatic val UNKNOWN = UnknownMinecraftVersion

    @JvmStatic val VERSION_26_1_2 = get("26.1.2")
    @JvmStatic val VERSION_26_1_1 = get("26.1.1")
    @JvmStatic val VERSION_26_1 = get("26.1")

    @JvmStatic val VERSION_1_21_11 = get("1.21.11")
    @JvmStatic val VERSION_1_21_10 = get("1.21.10")
    @JvmStatic val VERSION_1_21_9 = get("1.21.9")
    @JvmStatic val VERSION_1_21_8 = get("1.21.8")
    @JvmStatic val VERSION_1_21_7 = get("1.21.7")
    @JvmStatic val VERSION_1_21_6 = get("1.21.6")
    @JvmStatic val VERSION_1_21_5 = get("1.21.5")
    @JvmStatic val VERSION_1_21_4 = get("1.21.4")
    @JvmStatic val VERSION_1_21_3 = get("1.21.3")
    @JvmStatic val VERSION_1_21_2 = get("1.21.2")
    @JvmStatic val VERSION_1_21_1 = get("1.21.1")
    @JvmStatic val VERSION_1_21 = get("1.21")
    @JvmStatic val VERSION_1_20_6 = get("1.20.6")
    @JvmStatic val VERSION_1_20_5 = get("1.20.5")
    @JvmStatic val VERSION_1_20_4 = get("1.20.4")
    @JvmStatic val VERSION_1_20_3 = get("1.20.3")
    @JvmStatic val VERSION_1_20_2 = get("1.20.2")
    @JvmStatic val VERSION_1_20_1 = get("1.20.1")
    @JvmStatic val VERSION_1_20 = get("1.20")
    @JvmStatic val VERSION_1_19_4 = get("1.19.4")
    @JvmStatic val VERSION_1_19_3 = get("1.19.3")
    @JvmStatic val VERSION_1_19_2 = get("1.19.2")
    @JvmStatic val VERSION_1_19_1 = get("1.19.1")
    @JvmStatic val VERSION_1_19 = get("1.19")
    @JvmStatic val VERSION_1_18_2 = get("1.18.2")
    @JvmStatic val VERSION_1_18_1 = get("1.18.1")
    @JvmStatic val VERSION_1_18 = get("1.18")
    @JvmStatic val VERSION_1_17_1 = get("1.17.1")
    @JvmStatic val VERSION_1_17 = get("1.17")
    @JvmStatic val VERSION_1_16_5 = get("1.16.5")
    @JvmStatic val VERSION_1_16_4 = get("1.16.4")
    @JvmStatic val VERSION_1_16_3 = get("1.16.3")
    @JvmStatic val VERSION_1_16_2 = get("1.16.2")
    @JvmStatic val VERSION_1_16_1 = get("1.16.1")
    @JvmStatic val VERSION_1_16 = get("1.16")
    @JvmStatic val VERSION_1_15_2 = get("1.15.2")
    @JvmStatic val VERSION_1_15_1 = get("1.15.1")
    @JvmStatic val VERSION_1_15 = get("1.15")
    @JvmStatic val VERSION_1_14_4 = get("1.14.4")
    @JvmStatic val VERSION_1_14_3 = get("1.14.3")
    @JvmStatic val VERSION_1_14_2 = get("1.14.2")
    @JvmStatic val VERSION_1_14_1 = get("1.14.1")
    @JvmStatic val VERSION_1_14 = get("1.14")
    @JvmStatic val VERSION_1_13_2 = get("1.13.2")
    @JvmStatic val VERSION_1_13_1 = get("1.13.1")
    @JvmStatic val VERSION_1_13 = get("1.13")
    @JvmStatic val VERSION_1_12_2 = get("1.12.2")
    @JvmStatic val VERSION_1_12_1 = get("1.12.1")
    @JvmStatic val VERSION_1_12 = get("1.12")
    @JvmStatic val VERSION_1_11_2 = get("1.11.2")
    @JvmStatic val VERSION_1_11_1 = get("1.11.1")
    @JvmStatic val VERSION_1_11 = get("1.11")
    @JvmStatic val VERSION_1_10_2 = get("1.10.2")
    @JvmStatic val VERSION_1_10_1 = get("1.10.1")
    @JvmStatic val VERSION_1_10 = get("1.10")
    @JvmStatic val VERSION_1_9_4 = get("1.9.4")
    @JvmStatic val VERSION_1_9_3 = get("1.9.3")
    @JvmStatic val VERSION_1_9_2 = get("1.9.2")
    @JvmStatic val VERSION_1_9_1 = get("1.9.1")
    @JvmStatic val VERSION_1_9 = get("1.9")
    @JvmStatic val VERSION_1_8_9  = get("1.8.9")

    @JvmStatic
    fun get(version: String): MinecraftVersion {
        return cache.getOrPut(version) {
            MinecraftVersionParser.parse(version)
        }
    }
}