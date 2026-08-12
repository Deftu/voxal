package dev.deftu.voxal.metadata

import java.io.File

internal fun File.ensureDirExists(): File {
    if (!exists()) {
        mkdirs()
    }

    return this
}

internal fun File.ensureFileExists(): File {
    if (!exists()) {
        createNewFile()
    }

    return this
}

internal fun File.resolveDirCreating(name: String): File {
    return resolve(name).ensureDirExists()
}

internal fun File.resolveFileCreating(name: String): File {
    return resolve(name).ensureFileExists()
}