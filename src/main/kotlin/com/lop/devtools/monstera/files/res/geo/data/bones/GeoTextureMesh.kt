package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * (experimental) converts the texels of a texture into boxes
 *
 * @param texture friendly name of the texture
 * @param position position of the pivot point after rotation, in entity space
 * @param localPivot pivot point on the texture, in texture space
 * @param usePixelDepth used by vanilla models like the spear
 */
data class GeoTextureMesh(
    @Expose
    var texture: String,
    @Expose
    var position: ArrayList<Float>? = null,
    @Expose
    @SerializedName("local_pivot")
    var localPivot: ArrayList<Float>? = null,
    @Expose
    var rotation: ArrayList<Float>? = null,
    @Expose
    var scale: ArrayList<Float>? = null,
    @Expose
    @SerializedName("use_pixel_depth")
    var usePixelDepth: Boolean? = null
)
