package dev.deftu.voxal.metadata.metadata

enum class Environment(val descriptor: String) {
    /**
     * Any environment. Default value and applies to both the physical and logical client and server.
     */
    ANY("*"),
    /**
     * Physical client environment. Only applicable to the physical client.
     */
    CLIENT("client"),
    /**
     * Logical server environment. Runs both on the physical server and the integrated server with the client.
     */
    SERVER("server"),
}