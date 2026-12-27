package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.*
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

/**
 * handles both forms of a [Locator], either an array (offset only) or an object
 */
internal class LocatorJsonAdapter : JsonSerializer<Locator>, JsonDeserializer<Locator> {
    private val vectorType = object : TypeToken<MutableList<Number>>() {}.type

    override fun serialize(src: Locator, typeOfSrc: Type, context: JsonSerializationContext): JsonElement {
        val offset = src.offset
        if (src.arrayForm && offset != null && src.rotation == null && src.ignoreInheritedScale == null) {
            return context.serialize(offset)
        }
        val json = JsonObject()
        offset?.let { json.add("offset", context.serialize(it)) }
        src.rotation?.let { json.add("rotation", context.serialize(it)) }
        src.ignoreInheritedScale?.let { json.addProperty("ignore_inherited_scale", it) }
        return json
    }

    override fun deserialize(json: JsonElement, typeOfT: Type, context: JsonDeserializationContext): Locator {
        fun vector(element: JsonElement?): MutableList<Number>? = element
            ?.takeUnless { it.isJsonNull }
            ?.let { context.deserialize<MutableList<Number>>(it, vectorType) }

        if (json.isJsonArray) {
            return Locator(offset = vector(json), arrayForm = true)
        }
        val obj = json.asJsonObject
        return Locator(
            offset = vector(obj.get("offset")),
            rotation = vector(obj.get("rotation")),
            ignoreInheritedScale = obj.get("ignore_inherited_scale")?.takeUnless { it.isJsonNull }?.asBoolean
        )
    }
}
