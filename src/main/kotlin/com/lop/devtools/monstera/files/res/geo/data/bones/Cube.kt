package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter

/**
 * a cube of a bone
 *
 * @param uv upper left corner of the box uv mapping, ignored if [faceUv] is set
 * @param faceUv per face uv mapping, written as "uv" instead of [uv]
 */
@JsonAdapter(CubeJsonAdapter::class)
data class Cube(
    @Expose
    val origin: ArrayList<Float>? = null,
    @Expose
    val size: ArrayList<Float>? = null,
    @Expose
    val rotation: ArrayList<Float>? = null,
    @Expose
    val uv: ArrayList<Float> = arrayListOf(0f, 0f),
    @Expose
    val mirror: Boolean? = null,
    @Expose
    val pivot: ArrayList<Float>? = null,
    @Expose
    val inflate: Float? = null,
    /**
     * serialized as "uv" by [CubeJsonAdapter]
     */
    val faceUv: GeoFaceUvs? = null
)
