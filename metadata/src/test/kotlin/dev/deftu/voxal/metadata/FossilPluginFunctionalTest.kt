package dev.deftu.voxal.metadata

import org.gradle.testkit.runner.GradleRunner
import org.gradle.testkit.runner.TaskOutcome
import org.junit.jupiter.api.AfterAll
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FossilPluginFunctionalTest {

    companion object {
        private val fixture = File("src/test/projects/basic")
        private val output = mutableMapOf<Pair<GeneratableModLoader, String>, String>()

        @AfterAll
        @JvmStatic
        fun cleanup() {
            // Clean up the fixture directory after all tests
            fixture.resolve("build/generated/resources").deleteRecursively()

            if (output.isEmpty()) {
                return
            }

            val labels = output.keys.map { (loader, path) -> "$loader - $path" }
            val innerWidth = labels.maxOf { it.length } + 4 // padding inside the delimiters

            fun header(label: String): String {
                val padded = label.padStart((innerWidth + label.length) / 2).padEnd(innerWidth)
                return ">>> $padded <<<"
            }

            val separator = ">>> " + "-".repeat(innerWidth) + " <<<"

            for ((data, content) in output) {
                val (loader, path) = data
                println(header("$loader - $path"))
                println(content.trim())
                println(separator)
                println() // Print a new line for better readability
            }
        }
    }

    @Test
    fun `plugin generates FMJ`() {
        runGradleTask(GeneratableModLoader.FABRIC, "fabric.mod.json")
    }

    @Test
    fun `plugin generated mcmod info`() {
        runGradleTask(GeneratableModLoader.LEGACY_FORGE, "mcmod.info")
    }

    @Test
    fun `plugin generates mods toml`() {
        runGradleTask(GeneratableModLoader.MODERN_FORGE, "META-INF/mods.toml")
    }

    @Test
    fun `plugin generates neoforge mods toml`() {
        runGradleTask(GeneratableModLoader.NEOFORGE, "META-INF/neoforge.mods.toml")
    }

    private fun runGradleTask(modLoader: GeneratableModLoader, path: String) {
        val result = GradleRunner.create()
            .withProjectDir(fixture)
            .withPluginClasspath()
            .withArguments("generateMetadata", "--modLoader=$modLoader", "--stacktrace", "--info")
            .forwardOutput()
            .build()

        assertEquals(TaskOutcome.SUCCESS, result.task(":generateMetadata")?.outcome, "Task generateMetadata should succeed")

        val generatedFile = fixture.resolve("build/generated/resources/$path")
        assertTrue(generatedFile.exists(), "$path should have been generated")

        val content = generatedFile.readText()
        output[modLoader to path] = content

        generatedFile.delete() // Clean up after test
    }

}
