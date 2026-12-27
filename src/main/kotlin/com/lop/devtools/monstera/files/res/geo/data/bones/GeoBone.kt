package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

/**
 * a bone of a geometry
 *
 * @param binding molang expression naming the bone of the parent skeleton used as root transform
 * @param mirror mirrors the uvs of the unrotated cubes along the x axis
 * @param inflate grows all cubes of this bone by this amount
 * @param textureMeshes (experimental) meshes generated from texels of a texture
 * @param polyMesh (experimental) triangle or quad mesh
 */
data class GeoBone(
    @Expose
    var name: String,
    @Expose
    var parent: String? = null,
    @Expose
    var pivot: ArrayList<Float>? = null,
    @Expose
    var rotation: ArrayList<Float>? = null,
    @Expose
    var cubes: ArrayList<Cube>? = null,
    @Expose
    var locators: MutableMap<String, Locator>? = null,
    @Expose
    var binding: String? = null,
    @Expose
    var mirror: Boolean? = null,
    @Expose
    var inflate: Float? = null,
    @Expose
    var debug: Boolean? = null,
    @Expose
    @SerializedName("render_group_id")
    var renderGroupId: Int? = null,
    @Expose
    @SerializedName("texture_meshes")
    var textureMeshes: ArrayList<GeoTextureMesh>? = null,
    @Expose
    @SerializedName("poly_mesh")
    var polyMesh: GeoPolyMesh? = null
)
