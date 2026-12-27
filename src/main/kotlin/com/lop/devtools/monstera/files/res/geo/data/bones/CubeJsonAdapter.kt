package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.*
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

/**
 * handles the "uv" field of a [Cube], which is either an array (box uv) or an object (per face uv)
 */
internal class CubeJsonAdapter : JsonSerializer<Cube>, JsonDeserializer<Cube> {
    private val vectorType = object : TypeToken<ArrayList<Float>>() {}.type

    override fun serialize(src: Cube, typeOfSrc: Type, context: JsonSerializationContext): JsonElement {
        val json = JsonObject()
        src.origin?.let { json.add("origin", context.serialize(it)) }
        src.size?.let { json.add("size", context.serialize(it)) }
        src.rotation?.let { json.add("rotation", context.serialize(it)) }
        val faceUv = src.faceUv
        json.add("uv", if (faceUv != null) context.serialize(faceUv) else context.serialize(src.uv))
        src.mirror?.let { json.addProperty("mirror", it) }
        src.pivot?.let { json.add("pivot", context.serialize(it)) }
        src.inflate?.let { json.addProperty("inflate", it) }
        return json
    }

    override fun deserialize(json: JsonElement, typeOfT: Type, context: JsonDeserializationContext): Cube {
        val obj = json.asJsonObject
        fun element(key: String): JsonElement? = obj.get(key)?.takeUnless { it.isJsonNull }
        fun vector(key: String): ArrayList<Float>? =
            element(key)?.let { context.deserialize<ArrayList<Float>>(it, vectorType) }

        val uv = element("uv")
        val faceUv: GeoFaceUvs? = uv?.takeIf { it.isJsonObject }
            ?.let { context.deserialize<GeoFaceUvs>(it, GeoFaceUvs::class.java) }

        return Cube(
            origin = vector("origin"),
            size = vector("size"),
            rotation = vector("rotation"),
            uv = (if (faceUv == null) vector("uv") else null) ?: arrayListOf(0f, 0f),
            mirror = element("mirror")?.asBoolean,
            pivot = vector("pivot"),
            inflate = element("inflate")?.asFloat,
            faceUv = faceUv
        )
    }
}
