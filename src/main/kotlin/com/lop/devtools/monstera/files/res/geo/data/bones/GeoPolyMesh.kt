package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.JsonAdapter

/**
 * (experimental) a triangle or quad mesh
 *
 * @param normalizedUvs if true uvs are in the range 0-1, otherwise in texels
 * @param positions vertex positions
 * @param normals vertex normals
 * @param uvs vertex uvs
 * @param polys polygons with 3 or 4 vertices, each vertex being the indices [position, normal, uv]
 * @param polyListType used instead of [polys] if the vertex data is not indexed
 */
@JsonAdapter(GeoPolyMeshJsonAdapter::class)
data class GeoPolyMesh(
    var normalizedUvs: Boolean? = null,
    var positions: MutableList<MutableList<Float>>? = null,
    var normals: MutableList<MutableList<Float>>? = null,
    var uvs: MutableList<MutableList<Float>>? = null,
    var polys: MutableList<MutableList<MutableList<Int>>>? = null,
    var polyListType: GeoPolyListType? = null
)
