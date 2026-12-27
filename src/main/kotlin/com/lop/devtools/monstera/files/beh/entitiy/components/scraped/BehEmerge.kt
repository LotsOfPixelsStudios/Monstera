package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehEmerge : MonsteraRawFile() {
    @SerializedName("duration")
    @Expose
    var duration: Number? = null
        
    @SerializedName("on_done")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onDoneData: OnDone? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onDone {
     *     event = minecraft:emerged
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onDone(value: OnDone.() -> Unit) {
        onDoneData = (onDoneData ?: OnDone()).apply(value)
    }

    class OnDone : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null
            
        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Time in seconds the mob has to wait before using the goal again
     */
    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null
}
