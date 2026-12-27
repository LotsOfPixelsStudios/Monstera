package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.*
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile
import java.lang.reflect.Type

class SpawnAboveBlockFilter : MonsteraRawFile() {
    @SerializedName("blocks")
    @Expose
    var blocks: MutableList<String>? = null

    @SerializedName("distance")
    @Expose
    var distance: Number? = null

    /**
     * blocks in object form, they are appended to [blocks]
     */
    var blockDescriptors: MutableList<SpawnBlockDescriptor>? = null

    /**
     * add a block in object form, can be called multiple times
     *
     * ```
     * block("minecraft:dirt", states = mapOf("dirt_type" to "coarse"))
     * ```
     */
    fun block(name: String? = null, states: Map<String, Any>? = null, tags: String? = null) {
        blockDescriptors = (blockDescriptors ?: mutableListOf()).apply {
            add(SpawnBlockDescriptor().also {
                it.name = name
                it.states = states
                it.tags = tags
            })
        }
    }
}

class SpawnAboveBlockFilterTypeAdapter : JsonSerializer<SpawnAboveBlockFilter> {
    override fun serialize(
        src: SpawnAboveBlockFilter?,
        typeOfSrc: Type?,
        context: JsonSerializationContext
    ): JsonElement {
        if (src == null) return JsonNull.INSTANCE
        val obj = context.serialize(src)
        if (obj is JsonObject) {
            obj.appendBlockDescriptors("blocks", src.blockDescriptors, context)
            src.additionalKeys?.forEach { (k, v) -> obj.add(k, context.serialize(v)) }
        }
        return obj
    }
}

internal fun JsonObject.appendBlockDescriptors(
    key: String,
    descriptors: List<SpawnBlockDescriptor>?,
    context: JsonSerializationContext
) {
    if (descriptors.isNullOrEmpty()) return
    val arr = get(key) as? JsonArray ?: JsonArray().also { add(key, it) }
    descriptors.forEach { descriptor ->
        val obj = context.serialize(descriptor)
        if (obj is JsonObject) {
            descriptor.additionalKeys?.forEach { (k, v) -> obj.add(k, context.serialize(v)) }
        }
        arr.add(obj)
    }
}
