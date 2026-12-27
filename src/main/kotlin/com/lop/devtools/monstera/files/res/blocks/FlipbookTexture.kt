package com.lop.devtools.monstera.files.res.blocks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * an entry of `textures/flipbook_textures.json`, see [TerrainTextures.flipbook]
 */
class FlipbookTexture(
    /**
     * path to the texture containing the animation frames
     */
    @SerializedName("flipbook_texture")
    @Expose
    var flipbookTexture: String,

    /**
     * name of the terrain texture that gets animated
     */
    @SerializedName("atlas_tile")
    @Expose
    var atlasTile: String
) {
    @SerializedName("ticks_per_frame")
    @Expose
    var ticksPerFrame: Int? = null

    @SerializedName("frames")
    @Expose
    var frames: MutableList<Int>? = null

    /**
     * ```
     * frames(0, 1, 2, 1)
     * ```
     */
    fun frames(vararg frame: Int) {
        frames = frame.toMutableList()
    }

    /**
     * index in the texture list of the terrain texture
     */
    @SerializedName("atlas_index")
    @Expose
    var atlasIndex: Int? = null

    @SerializedName("atlas_tile_variant")
    @Expose
    var atlasTileVariant: Int? = null

    @SerializedName("replicate")
    @Expose
    var replicate: Int? = null

    @SerializedName("blend_frames")
    @Expose
    var blendFrames: Boolean? = null
}
