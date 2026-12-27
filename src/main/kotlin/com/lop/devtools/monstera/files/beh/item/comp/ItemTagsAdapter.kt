package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.JsonElement
import com.google.gson.JsonNull
import com.google.gson.JsonObject
import com.google.gson.JsonSerializationContext
import com.google.gson.JsonSerializer
import java.lang.reflect.Type

/**
 * writes a list of tags as `{ "tags": [] }`
 */
class ItemTagsAdapter : JsonSerializer<List<String>> {
    override fun serialize(src: List<String>?, typeOfSrc: Type?, context: JsonSerializationContext?): JsonElement {
        if (src == null) return JsonNull.INSTANCE
        return JsonObject().apply { add("tags", context?.serialize(src)) }
    }
}
