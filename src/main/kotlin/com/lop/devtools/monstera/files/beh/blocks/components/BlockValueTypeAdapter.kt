package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonNull
import com.google.gson.JsonObject
import com.google.gson.JsonSerializationContext
import com.google.gson.JsonSerializer
import com.lop.devtools.monstera.files.MonsteraRawFile
import java.lang.reflect.Type

/**
 * for components with multiple value types (boolean, string, object or list), keeps [MonsteraRawFile.additionalKeys]
 */
class BlockValueTypeAdapter : JsonSerializer<Any> {
    override fun serialize(src: Any?, typeOfSrc: Type?, context: JsonSerializationContext): JsonElement {
        if (src == null) return JsonNull.INSTANCE
        if (src is List<*>) {
            return JsonArray().also { array -> src.forEach { array.add(serialize(it, null, context)) } }
        }
        val element = context.serialize(src)
        if (src is MonsteraRawFile && element is JsonObject) {
            src.additionalKeys?.forEach { (key, value) -> element.add(key, context.serialize(value)) }
        }
        return element
    }
}

/**
 * writes material instances, referencing instances are written as string
 */
class MaterialInstanceMapTypeAdapter : JsonSerializer<Map<String, MaterialSettings>> {
    override fun serialize(
        src: Map<String, MaterialSettings>?,
        typeOfSrc: Type?,
        context: JsonSerializationContext
    ): JsonElement {
        if (src == null) return JsonNull.INSTANCE
        val obj = JsonObject()
        src.forEach { (name, settings) ->
            obj.add(name, context.serialize(settings.reference ?: settings))
        }
        return obj
    }
}
