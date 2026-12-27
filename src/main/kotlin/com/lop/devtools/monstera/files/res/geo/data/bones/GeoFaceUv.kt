package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * uv mapping of a single cube face
 *
 * @param uv uv origin of the face
 * @param uvSize amount of texels mapped from the origin, defaults to the box dimensions
 * @param uvRotation clockwise rotation of the uv rect in 90 degree steps
 * @param materialInstance name of the material instance used for this face
 */
data class GeoFaceUv(
    @Expose
    var uv: ArrayList<Float>,
    @Expose
    @SerializedName("uv_size")
    var uvSize: ArrayList<Float>? = null,
    @Expose
    @SerializedName("uv_rotation")
    var uvRotation: Int? = null,
    @Expose
    @SerializedName("material_instance")
    var materialInstance: String? = null
)
