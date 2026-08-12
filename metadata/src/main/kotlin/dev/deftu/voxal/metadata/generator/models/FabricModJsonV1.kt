package dev.deftu.voxal.metadata.generator.models

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable
data class FabricModJsonV1(
    val schemaVersion: Int = 1,
    val id: String,
    val version: String,
    val name: String,
    val description: String? = null,
    val icon: String? = null,
    val license: String? = null,
    val contact: Map<String, String>? = null,
    val authors: List<FabricPerson>? = null,
    val contributors: List<FabricPerson>? = null,
    val environment: String? = null,
    val entrypoints: Map<String, List<String>>? = null,
    val mixins: List<String>? = null,
    val depends: Map<String, String>? = null
)

@Serializable(with = FabricPerson.Serializer::class)
sealed interface FabricPerson {
    data class Simple(val name: String) : FabricPerson

    @Serializable
    data class Detailed(
        val name: String,
        val contact: Map<String, String>? = null
    ) : FabricPerson

    object Serializer : KSerializer<FabricPerson> {
        override val descriptor: SerialDescriptor = PrimitiveSerialDescriptor("FabricPerson", PrimitiveKind.STRING)

        override fun serialize(encoder: Encoder, value: FabricPerson) {
            when (value) {
                is Simple -> encoder.encodeString(value.name)
                is Detailed -> encoder.encodeSerializableValue(Detailed.serializer(), value)
            }
        }

        override fun deserialize(decoder: Decoder): FabricPerson {
            throw UnsupportedOperationException("Deserialization is not supported for FabricPerson")
        }
    }
}