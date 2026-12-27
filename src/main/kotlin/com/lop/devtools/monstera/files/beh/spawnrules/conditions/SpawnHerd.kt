package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.*
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile
import java.lang.reflect.Type

class SpawnHerd : MonsteraRawFile() {
    @SerializedName("min_size")
    @Expose
    var minSize: Int? = null

    @SerializedName("max_size")
    @Expose
    var maxSize: Int? = null

    @SerializedName("event")
    @Expose
    var event: String? = null

    /**
     * on how many entities the vent shouldn't be executed, for example that in a heard not only babies are
     */
    @SerializedName("event_skip_count")
    @Expose
    var eventSkipCount: Int? = null

    /**
     * event that is run on the first [initialEventCount] entities of the herd
     */
    @SerializedName("initial_event")
    @Expose
    var initialEvent: String? = null

    @SerializedName("initial_event_count")
    @Expose
    var initialEventCount: Int? = null

    /**
     * further herd variants, if present "minecraft:herd" is generated as an array
     */
    var additionalHerds: MutableList<SpawnHerd>? = null
}

/**
 * writes a single herd as an object and multiple herds as an array
 */
class SpawnHerdTypeAdapter : JsonSerializer<SpawnHerd> {
    override fun serialize(src: SpawnHerd?, typeOfSrc: Type?, context: JsonSerializationContext): JsonElement {
        if (src == null) return JsonNull.INSTANCE

        fun toJson(herd: SpawnHerd): JsonElement {
            val obj = context.serialize(herd)
            if (obj is JsonObject) {
                herd.additionalKeys?.forEach { (k, v) -> obj.add(k, context.serialize(v)) }
            }
            return obj
        }

        val others = src.additionalHerds
        if (others.isNullOrEmpty()) return toJson(src)
        return JsonArray().also { arr ->
            arr.add(toJson(src))
            others.forEach { arr.add(toJson(it)) }
        }
    }
}
