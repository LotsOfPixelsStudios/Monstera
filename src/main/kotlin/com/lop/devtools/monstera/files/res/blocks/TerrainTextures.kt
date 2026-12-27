package com.lop.devtools.monstera.files.res.blocks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.*
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraMapFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile

class TerrainTextures : InvokeBeforeEnd, MonsteraRawFile() {
    @SerializedName("texture_name")
    @Expose
    var textureName: String = "atlas.terrain"

    @SerializedName("resource_pack_name")
    @Expose
    var resourcePackName: String = "pack.name"

    @SerializedName("num_mip_levels")
    @Expose
    var numMipLevels = 4

    @SerializedName("padding")
    @Expose
    var padding = 8

    @SerializedName("texture_data")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var textureData: MutableMap<String, Texture>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun addBlockTexture(name: String, texturePath: String) {
        textureData = (textureData ?: mutableMapOf()).apply {
            put(name, Texture().apply { textures = texturePath })
        }
    }

    /**
     * add a texture with additional settings like variations or tints
     *
     * ```
     * addBlockTexture("grass_side") {
     *     variation("textures/blocks/grass_side", overlayColor = "#79c05a")
     * }
     * addBlockTexture("wool") {
     *     variation("textures/blocks/wool_white")
     *     variation("textures/blocks/wool_orange")
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun addBlockTexture(name: String, data: Texture.() -> Unit) {
        textureData = (textureData ?: mutableMapOf()).apply {
            put(name, Texture().apply(data))
        }
    }

    val flipbookTextures: MutableList<FlipbookTexture> = mutableListOf()

    /**
     * animate a terrain texture, written to `textures/flipbook_textures.json`
     *
     * ```
     * flipbook("textures/blocks/my_animation", "texture_name") {
     *     ticksPerFrame = 2
     * }
     * ```
     *
     * @param flipbookTexture path to the texture containing the animation frames
     * @param atlasTile name of the terrain texture that gets animated
     */
    fun flipbook(flipbookTexture: String, atlasTile: String, data: FlipbookTexture.() -> Unit = {}) {
        flipbookTextures.add(FlipbookTexture(flipbookTexture, atlasTile).apply(data))
    }

    open class Texture : MonsteraRawFile() {
        /**
         * a path, a [TextureVariation] or a list of both
         */
        @SerializedName("textures")
        @Expose
        var texturesData: Any? = null
            @MonsteraBuildSetter set

        /**
         * a single texture path
         */
        var textures: String?
            get() = texturesData as? String
            @OptIn(MonsteraBuildSetter::class)
            set(value) {
                texturesData = value
            }

        /**
         * add an entry to the texture list, a path without tint or overlay is written as string
         */
        @OptIn(MonsteraBuildSetter::class)
        fun variation(path: String, overlayColor: String? = null, tintColor: String? = null) {
            val entry: Any = if (overlayColor == null && tintColor == null) {
                path
            } else {
                TextureVariation(path, overlayColor, tintColor)
            }
            val current = when (val data = texturesData) {
                null -> emptyList()
                is List<*> -> data.filterNotNull()
                else -> listOf(data)
            }
            texturesData = current + entry
        }

        /**
         * render the texture as quad
         */
        @SerializedName("quad")
        @Expose
        var quad: Int? = null
    }

    class TextureVariation(
        @SerializedName("path")
        @Expose
        var path: String,

        @SerializedName("overlay_color")
        @Expose
        var overlayColor: String? = null,

        @SerializedName("tint_color")
        @Expose
        var tintColor: String? = null
    )

    val unsafe = Unsafe()

    companion object {
        private val instances = mutableMapOf<Int, TerrainTextures>()

        fun instance(addon: Addon): TerrainTextures {
            if (!instances.containsKey(addon.hashCode())) {
                instances[addon.hashCode()] = TerrainTextures()
            }
            return instances[addon.hashCode()]!!
        }
    }

    inner class Unsafe {
        fun buildFile(addon: Addon) {
            MonsteraBuilder.buildTo(addon.config.paths.resTextures, "terrain_texture.json", this@TerrainTextures)
            if (flipbookTextures.isNotEmpty()) {
                MonsteraBuilder.legacyBuilder(addon.config.paths.resTextures, "flipbook_textures.json", flipbookTextures)
            }
        }
    }

    override fun invoke(addon: Addon) {
        unsafe.buildFile(addon)
    }
}