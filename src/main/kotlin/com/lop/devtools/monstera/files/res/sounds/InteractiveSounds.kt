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
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import java.lang.reflect.Type

open class InteractiveSounds : MonsteraRawFile() {
    @SerializedName("block_sounds")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var blockSoundsData: MutableMap<String, SoundEvents>? = null
        @MonsteraBuildSetter set

    @SerializedName("entity_sounds")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var entitySoundsData: InteractiveEntitySoundGroup? = null
        @MonsteraBuildSetter set
}

open class InteractiveEntitySoundGroup : MonsteraRawFile() {
    @SerializedName("defaults")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var defaultsData: InteractiveEntitySound? = null
        @MonsteraBuildSetter set

    @SerializedName("entities")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var entitiesData: MutableMap<String, InteractiveEntitySound>? = null
        @MonsteraBuildSetter set
}

open class InteractiveEntitySound : MonsteraRawFile() {
    /**
     * event -> block sound (or "default") -> settings
     */
    @SerializedName("events")
    @Expose
    @JsonAdapter(InteractiveEventsTypeAdapter::class)
    var eventsData: MutableMap<String, MutableMap<String, SoundEventSettings>>? = null
        @MonsteraBuildSetter set

    @SerializedName("volume")
    @Expose
    var volumeData: Any? = null
        @MonsteraBuildSetter set

    @SerializedName("pitch")
    @Expose
    var pitchData: Any? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun volume(value: Number) {
        volumeData = value
    }

    @OptIn(MonsteraBuildSetter::class)
    fun volume(value: Pair<Number, Number>) {
        volumeData = toRange(value)
    }

    @OptIn(MonsteraBuildSetter::class)
    fun pitch(value: Number) {
        pitchData = value
    }

    @OptIn(MonsteraBuildSetter::class)
    fun pitch(value: Pair<Number, Number>) {
        pitchData = toRange(value)
    }

    /**
     * @param event the event that triggers the sound
     * @param block the block sound the entity interacts with, like "wood"
     */
    fun event(event: SoundEvent, block: String = "default", settings: SoundEventSettings.() -> Unit) {
        event(event.toString(), block, settings)
    }

    @OptIn(MonsteraBuildSetter::class)
    fun event(event: String, block: String = "default", settings: SoundEventSettings.() -> Unit) {
        eventsData = (eventsData ?: mutableMapOf()).apply {
            getOrPut(event) { mutableMapOf() }.getOrPut(block) { SoundEventSettings() }.apply(settings)
        }
    }
}

class InteractiveEventsTypeAdapter : JsonSerializer<Map<String, Map<String, SoundEventSettings>>> {
    override fun serialize(
        src: Map<String, Map<String, SoundEventSettings>>?,
        typeOfSrc: Type?,
        context: JsonSerializationContext?
    ): JsonElement {
        if (src == null) return JsonNull.INSTANCE
        val obj = JsonObject()
        src.forEach { (event, blocks) ->
            obj.add(event, MonsteraMapFileTypeAdapter().serialize(blocks, null, context))
        }
        return obj
    }
}
