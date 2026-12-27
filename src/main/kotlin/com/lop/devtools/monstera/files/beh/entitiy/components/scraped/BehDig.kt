package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehDig : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("duration")
    @Expose
    var duration: Number? = null
        
    @SerializedName("idle_time")
    @Expose
    var idleTime: Number? = null
        
    @SerializedName("vibration_is_disturbance")
    @Expose
    var vibrationIsDisturbance: Boolean? = null
        
    @SerializedName("suspicion_is_disturbance")
    @Expose
    var suspicionIsDisturbance: Boolean? = null
        
    @SerializedName("digs_in_daylight")
    @Expose
    var digsInDaylight: Boolean? = null
        
    @SerializedName("on_start")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onStartData: OnStart? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onStart {
     *     event = on_digging_event
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onStart(value: OnStart.() -> Unit) {
        onStartData = (onStartData ?: OnStart()).apply(value)
    }

    class OnStart : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    /**
     * If true, this behavior can run when this entity is named. Otherwise not.
     */
    @SerializedName("allow_dig_when_named")
    @Expose
    var allowDigWhenNamed: Boolean? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }
}
