package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger

class Peek : MonsteraRawFile() {

    @SerializedName("on_close")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onCloseData: EventTrigger? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onClose(value: EventTrigger.() -> Unit) {
        onCloseData = (onCloseData ?: EventTrigger()).apply(value)
    }

    @SerializedName("on_open")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onOpenData: EventTrigger? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onOpen(value: EventTrigger.() -> Unit) {
        onOpenData = (onOpenData ?: EventTrigger()).apply(value)
    }

    @SerializedName("on_target_open")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onTargetOpenData: EventTrigger? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onTargetOpen(value: EventTrigger.() -> Unit) {
        onTargetOpenData = (onTargetOpenData ?: EventTrigger()).apply(value)
    }
}
