package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.Expose

/**
 * per face uv mapping of a [Cube], omitted faces are not drawn
 */
data class GeoFaceUvs(
    @Expose
    var north: GeoFaceUv? = null,
    @Expose
    var south: GeoFaceUv? = null,
    @Expose
    var east: GeoFaceUv? = null,
    @Expose
    var west: GeoFaceUv? = null,
    @Expose
    var up: GeoFaceUv? = null,
    @Expose
    var down: GeoFaceUv? = null
)
