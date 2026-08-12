# Voxal

A suite of modern, highly decoupled Gradle plugins for building Minecraft mods.

This is the successor of [DGT](https://github.com/Deftu/Gradle-Toolkit)'s Minecraft plugins, built on top of [Kit](https://github.com/Deftu/Kit) with a focus on modularity, maintainability, and ease of use.

---

[![Discord Badge](https://raw.githubusercontent.com/intergrav/devins-badges/v2/assets/cozy/social/discord-singular_64h.png)](https://s.deftu.dev/discord)
[![Ko-Fi Badge](https://raw.githubusercontent.com/intergrav/devins-badges/v2/assets/cozy/donate/kofi-singular_64h.png)](https://s.deftu.dev/kofi)

---

## Architectural Philosophy

Voxal treats the Minecraft version, the mod loader, and the mapping namespace as three separate, typed axes. None of them are strings you keep in sync by hand, and none of them are recovered by regex-parsing a conflated project name. You declare each one once, and every other part of the toolkit reads from that same model.

Everything else follows from it. `MinecraftVersion` is comparable, so version gating is a real comparison rather than a string check. `ModLoader` and `MappingFlavor` are enums, so a nonsensical combination is caught at configuration time instead of surfacing as a confusing failure much later in the build.

Each plugin is designed to be as decoupled as possible, letting you pick and choose the functionality you need without unnecessary bloat. Loom support in particular is split per fork, so you pull in the one you actually use rather than all three.

## Plugin Ecosystem

Voxal is composed of highly modular plugins. You only apply what you need.

| Plugin ID | Description |
| :--- | :--- |
| [`dev.deftu.voxal.core`](./core) | The foundational backbone. Provides the `voxal` extension, the typed Minecraft version model, mod loader and mapping flavor selection, run configuration setup, and mod dependency declaration. |
| [`dev.deftu.voxal.settings`](./core) | **[Settings Plugin]** Distributes the Voxal version across every subproject. |
| [`dev.deftu.voxal.metadata`](./metadata) | Generates loader metadata from a single shared declaration, so the same mod description does not get written out three times in three formats. |
| [`dev.deftu.voxal.loom.official`](./loom-official) | Applies and configures [Fabric Loom](https://github.com/FabricMC/fabric-loom). |
| [`dev.deftu.voxal.loom.architectury`](./loom-architectury) | Applies and configures [Architectury Loom](https://github.com/architectury/architectury-loom), for Forge and NeoForge targets. |
| [`dev.deftu.voxal.loom.essential`](./loom-essential) | Applies and configures [Essential's Loom fork](https://github.com/EssentialGG/essential-loom), including the Pack200 provider needed by legacy Forge. |

[`loom-core`](./loom-core) is the shared plumbing behind the three Loom plugins. It is not a plugin itself and is never applied directly.

## Usage

Apply the settings plugin so the Voxal version is shared across the build:

```kotlin
// settings.gradle.kts
plugins {
    id("dev.deftu.voxal.settings") version("0.1.0")
}
```

Then describe your target in the module itself:

```kotlin
// build.gradle.kts
plugins {
    id("dev.deftu.voxal.loom.official")
    id("dev.deftu.voxal.metadata")
}

voxal {
    minecraftVersion = MinecraftVersions.VERSION_1_21_1
    modLoader = ModLoader.FABRIC
    mappingFlavor = MappingFlavor.OFFICIAL

    dependencies {
        mod(libs.fabric.api)
    }

    environment {
        argument("--username", "Deftu")
        tweaker("dev.deftu.example.ExampleTweaker")
    }

    metadata {
        id = ModId("example")
        name = "Example"
        version = project.version.toString()
        description = "An example mod."
        license = "LGPL-3.0"

        mixins = listOf("example.mixins.json")
    }
}
```

The metadata plugin registers a `generateMetadata` task under the `voxal` group and hooks it into `processResources`, so the correct file for your loader is written into the jar without any extra wiring:

| Loader | Generated file |
| :--- | :--- |
| Fabric | `fabric.mod.json` |
| NeoForge | `META-INF/neoforge.mods.toml` |
| Forge (1.13+) | `META-INF/mods.toml` |
| Forge (legacy) | `mcmod.info` |

Because the version model is typed, gating on it reads naturally:

```kotlin
if (voxal.minecraftVersion.get() >= MinecraftVersions.VERSION_1_20_5) {
    // ...
}
```

## Mapping Flavors

`MappingFlavor` selects the mapping namespace independently of the loader, rather than assuming whatever that loader happens to ship with.

| Flavor | Behavior |
| :--- | :--- |
| `OFFICIAL` | Official Mojang mappings. The Voxal default, and strictly required on 26.1 and above. Falls back to MCP on versions predating Mojmap. |
| `LOADER_PREFERENCE` | Whatever your loader defaults to. Yarn for Fabric, Mojmap for Forge and NeoForge, MCP for legacy Forge. |
| `PARCHMENT` | Mojmap layered with Parchment's parameter names and Javadocs. Behaves as `OFFICIAL` on unsupported versions. |

---

[![BisectHosting](https://www.bisecthosting.com/partners/custom-banners/8fb6621b-811a-473b-9087-c8c42b50e74c.png)](https://bisecthosting.com/deftu)

---

**This project is licensed under [LGPL-3.0][lgpl3].**\
**&copy; 2025 Deftu**

[lgpl3]: https://www.gnu.org/licenses/lgpl-3.0.en.html
