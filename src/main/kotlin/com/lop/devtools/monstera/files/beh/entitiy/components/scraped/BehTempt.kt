package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehTempt : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    @SerializedName("can_tempt_vertically")
    @Expose
    var canTemptVertically: Boolean? = null

    @SerializedName("items")
    @Expose
    var itemsData: MutableList<String>? = null

    fun items(vararg value: String) {
        itemsData = (itemsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null

    @SerializedName("can_get_scared")
    @Expose
    var canGetScared: Boolean? = null

    @SerializedName("tempt_sound")
    @Expose
    var temptSound: String? = null

    @SerializedName("sound_interval")
    @Expose
    var soundIntervalData: MutableList<Number>? = null

    fun soundInterval(vararg value: Number) {
        soundIntervalData = (soundIntervalData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("can_tempt_while_ridden")
    @Expose
    var canTemptWhileRidden: Boolean? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("on_tempt_end")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onTemptEndData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Event to trigger when this mob stops being tempted.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onTemptEnd(value: EventTrigger.() -> Unit) {
        onTemptEndData = (onTemptEndData ?: EventTrigger()).apply(value)
    }

    @SerializedName("on_tempt_start")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onTemptStartData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Event to trigger when this mob starts being tempted.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onTemptStart(value: EventTrigger.() -> Unit) {
        onTemptStartData = (onTemptStartData ?: EventTrigger()).apply(value)
    }

    /**
     * The distance at which the mob will stop following the player.
     */
    @SerializedName("stop_distance")
    @Expose
    var stopDistance: Number? = null
}
