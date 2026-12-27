package com.lop.devtools.monstera.files.res.sounds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.getMonsteraLogger
import java.lang.Error
import java.nio.file.Path

/**
 * sounds/music_definitions.json
 *
 * ```
 * MusicDefinitions().apply {
 *     music("bamboo_jungle") {
 *         eventName = "music.overworld.bamboo_jungle"
 *         minDelay = 60
 *         maxDelay = 180
 *     }
 * }.build()
 * ```
 */
class MusicDefinitions : MonsteraBuildableFile, MonsteraRawFile() {
    /**
     * music settings by biome (or game state) name
     */
    val definitions: MutableMap<String, MusicDefinition> = mutableMapOf()

    /**
     * @param filename ignored, is always music_definitions.json
     * @param version ignored, the file has no format version
     */
    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.paths?.resSounds ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for music definitions as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for music definitions as no addon was initialized!"))
        }

        //the definitions are the root keys of the file
        val output = Output()
        output.additionalKeys = definitions + (additionalKeys ?: emptyMap())

        val target = MonsteraBuilder.buildTo(
            selPath,
            "music_definitions.json",
            output
        )
        return Result.success(target)
    }

    /**
     * 0..*
     *
     * @param name like "bamboo_jungle"
     */
    fun music(name: String, settings: MusicDefinition.() -> Unit) {
        definitions.getOrPut(name) { MusicDefinition() }.apply(settings)
    }

    private class Output : MonsteraRawFile()
}

open class MusicDefinition {
    /**
     * the sound definition to play, like "music.game"
     */
    @SerializedName("event_name")
    @Expose
    var eventName: String? = null

    /**
     * minimum delay in seconds
     */
    @SerializedName("min_delay")
    @Expose
    var minDelay: Number? = null

    /**
     * maximum delay in seconds
     */
    @SerializedName("max_delay")
    @Expose
    var maxDelay: Number? = null
}
