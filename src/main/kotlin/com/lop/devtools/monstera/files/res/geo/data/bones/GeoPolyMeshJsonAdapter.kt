package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.*
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

/**
 * handles the "polys" field of a [GeoPolyMesh], which is either an array of indices or the list type
 */
internal class GeoPolyMeshJsonAdapter : JsonSerializer<GeoPolyMesh>, JsonDeserializer<GeoPolyMesh> {
    private val vectorsType = object : TypeToken<MutableList<MutableList<Float>>>() {}.type
    private val polysType = object : TypeToken<MutableList<MutableList<MutableList<Int>>>>() {}.type

    override fun serialize(src: GeoPolyMesh, typeOfSrc: Type, context: JsonSerializationContext): JsonElement {
        val json = JsonObject()
        src.normalizedUvs?.let { json.addProperty("normalized_uvs", it) }
        src.positions?.let { json.add("positions", context.serialize(it)) }
        src.normals?.let { json.add("normals", context.serialize(it)) }
        src.uvs?.let { json.add("uvs", context.serialize(it)) }
        val polys = src.polys
        if (polys != null) {
            json.add("polys", context.serialize(polys))
        } else {
            src.polyListType?.let { json.add("polys", context.serialize(it)) }
        }
        return json
    }

    override fun deserialize(json: JsonElement, typeOfT: Type, context: JsonDeserializationContext): GeoPolyMesh {
        val obj = json.asJsonObject
        fun element(key: String): JsonElement? = obj.get(key)?.takeUnless { it.isJsonNull }
        fun vectors(key: String): MutableList<MutableList<Float>>? =
            element(key)?.let { context.deserialize<MutableList<MutableList<Float>>>(it, vectorsType) }

        val polys = element("polys")
        return GeoPolyMesh(
            normalizedUvs = element("normalized_uvs")?.asBoolean,
            positions = vectors("positions"),
            normals = vectors("normals"),
            uvs = vectors("uvs"),
            polys = polys?.takeIf { it.isJsonArray }
                ?.let { context.deserialize<MutableList<MutableList<MutableList<Int>>>>(it, polysType) },
            polyListType = polys?.takeIf { it.isJsonPrimitive }
                ?.let { context.deserialize<GeoPolyListType>(it, GeoPolyListType::class.java) }
        )
    }
}
