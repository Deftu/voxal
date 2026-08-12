import dev.deftu.voxal.metadata.metadata.DependencyOrdering
import dev.deftu.voxal.metadata.metadata.Environment
import dev.deftu.voxal.metadata.metadata.VersionConstraint

plugins {
    id("dev.deftu.strata.fossil")
}

fossil {
    license = "LGPL-3.0-OR-LATER"

    mod("mymodid") {
        name = "My Mod"
        version = "1.0.0"
        description = "My mod :3"
        icon = "resource/path/to/your/icon.png"

        mixins.add("mixins.mymodid.json")

        people {
            author("John Doe") {
                email = "johndoe@example.com"
            }

            contributor("Jane Doe") // No contact info

            person("Alice", isContributor = false) // Raw call
        }

        dependency("othermodid") {
            isMandatory = false
            version = VersionConstraint.minimum("1.0.0")
            ordering = DependencyOrdering.BEFORE
        }
    }

    contact {
        sources = "https://github.com/JohnDoe/Example" // Added where supported (FMJ)
        issues = "https://github.com/JohnDoe/Example/issues" // Added where supported (FMJ, mods.toml, neoforge.mods.toml, etc.)
        field("school", "University of Narnia") // Extra field will be added to fabric.mod.json. Not supported elsewhere
    }

    fabric {
        environment = Environment.CLIENT

        entrypoint("client", "com.example.ExampleModClient") {
            adapter = "kotlin"
        }

        entrypoint("client") {
            path = "com.other.OtherModClient"
            adapter = "groovy"
        }
    }

    forgeLike {
        loader = "javafml"
        loaderVersion = VersionConstraint.minimum("58.0.1")
        isClientOnly = true
    }
}
