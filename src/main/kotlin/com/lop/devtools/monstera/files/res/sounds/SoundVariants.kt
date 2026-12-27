package com.lop.devtools.monstera.files.res.sounds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraMapFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile

open class SoundVariants : MonsteraRawFile() {
    @SerializedName("key")
    @Expose
    var key: String? = null

    @SerializedName("map")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var mapData: MutableMap<String, SoundEvents>? = null
        @MonsteraBuildSetter set

    /**
     * @param name the value of [key] for which these sounds are used
     */
    @OptIn(MonsteraBuildSetter::class)
    fun variant(name: String, events: SoundEvents.() -> Unit) {
        mapData = (mapData ?: mutableMapOf()).apply {
            getOrPut(name) { SoundEvents() }.apply(events)
        }
    }
}
