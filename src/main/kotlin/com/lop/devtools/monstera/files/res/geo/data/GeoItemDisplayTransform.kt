package com.lop.devtools.monstera.files.res.geo.data

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * a single item display transform
 *
 * @param translation range -80 to 80
 * @param rotation in degrees, range -360 to 360
 * @param scale range 0 to 4
 * @param rotationPivot pivot point of the rotation, range -80 to 80
 * @param scalePivot pivot point of the scale, range -80 to 80
 * @param fitToFrame only for gui: scale and translate the geometry to fit into the frame, default true
 */
data class GeoItemDisplayTransform(
    @Expose
    var translation: ArrayList<Float>? = null,
    @Expose
    var rotation: ArrayList<Float>? = null,
    @Expose
    var scale: ArrayList<Float>? = null,
    @Expose
    @SerializedName("rotation_pivot")
    var rotationPivot: ArrayList<Float>? = null,
    @Expose
    @SerializedName("scale_pivot")
    var scalePivot: ArrayList<Float>? = null,
    @Expose
    @SerializedName("fit_to_frame")
    var fitToFrame: Boolean? = null
)
