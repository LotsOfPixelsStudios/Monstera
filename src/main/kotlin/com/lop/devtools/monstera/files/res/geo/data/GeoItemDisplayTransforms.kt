package com.lop.devtools.monstera.files.res.geo.data

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * transforms applied to the geometry depending on the context it is rendered in as an item
 */
data class GeoItemDisplayTransforms(
    @Expose
    var gui: GeoItemDisplayTransform? = null,
    @Expose
    @SerializedName("firstperson_righthand")
    var firstPersonRightHand: GeoItemDisplayTransform? = null,
    @Expose
    @SerializedName("firstperson_lefthand")
    var firstPersonLeftHand: GeoItemDisplayTransform? = null,
    @Expose
    @SerializedName("thirdperson_righthand")
    var thirdPersonRightHand: GeoItemDisplayTransform? = null,
    @Expose
    @SerializedName("thirdperson_lefthand")
    var thirdPersonLeftHand: GeoItemDisplayTransform? = null,
    @Expose
    var ground: GeoItemDisplayTransform? = null,
    @Expose
    var fixed: GeoItemDisplayTransform? = null,
    @Expose
    var head: GeoItemDisplayTransform? = null
)
