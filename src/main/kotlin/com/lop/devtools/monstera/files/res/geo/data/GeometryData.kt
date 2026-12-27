package com.lop.devtools.monstera.files.res.geo.data

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.res.geo.data.bones.GeoBone
import com.lop.devtools.monstera.files.res.geo.data.description.GeometryDescription

class GeometryData(
    @Expose
    val description: GeometryDescription,
    @Expose
    val bones: ArrayList<GeoBone>,
    @Expose
    @SerializedName("item_display_transforms")
    var itemDisplayTransforms: GeoItemDisplayTransforms? = null,
    @Expose
    var cape: String? = null
)