package com.lop.devtools.monstera.files.res.sounds

import com.google.gson.JsonElement
import com.google.gson.JsonNull
import com.google.gson.JsonObject
import com.google.gson.JsonSerializationContext
import com.google.gson.JsonSerializer
import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraMapFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import java.lang.reflect.Type

open class NamedSounds : MonsteraRawFile() {
    @SerializedName("sounds")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var soundsData: MutableMap<String, SoundEventSettings>? = null
        @MonsteraBuildSetter set
}

/**
 * merges the events of all entries into a single "events" object, as required by "individual_event_sounds"
 */
class IndividualEventSoundsTypeAdapter : JsonSerializer<Map<String, SoundEvents>> {
    override fun serialize(
        src: Map<String, SoundEvents>?,
        typeOfSrc: Type?,
        context: JsonSerializationContext?
    ): JsonElement {
        if (src == null) return JsonNull.INSTANCE
        val events = mutableMapOf<String, SoundEventSettings>()
        src.values.forEach { group -> group.eventsData?.let { events.putAll(it) } }

        val obj = JsonObject()
        obj.add("events", MonsteraMapFileTypeAdapter().serialize(events, null, context))
        src.values.forEach { group ->
            group.additionalKeys?.forEach { (k, v) -> obj.add(k, context?.serialize(v)) }
        }
        return obj
    }
}
