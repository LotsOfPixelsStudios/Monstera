package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class BehFloatTempt : MonsteraRawFile() {

    /**
     * If true, the mob can stop being tempted if the player moves too fast while close to this mob.
     */
    @SerializedName("can_get_scared")
    @Expose
    var canGetScared: Boolean? = null

    /**
     * If true, vertical distance to the player will be considered when tempting.
     */
    @SerializedName("can_tempt_vertically")
    @Expose
    var canTemptVertically: Boolean? = null

    /**
     * If true, the mob can be tempted even if it has a passenger (i.e. if being ridden).
     */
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

    @SerializedName("items")
    @Expose
    var itemsData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * List of items that can tempt the mob.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun items(vararg value: Any) {
        itemsData = (itemsData ?: mutableListOf()).also { it.addAll(value.toList()) }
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

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("sound_interval")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var soundIntervalData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Range of random ticks to wait between tempt sounds.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun soundInterval(value: ValueRange.() -> Unit) {
        soundIntervalData = (soundIntervalData ?: ValueRange()).apply(value)
    }

    /**
     * Movement speed multiplier of the mob when using this AI Goal
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    /**
     * The distance at which the mob will stop following the player.
     */
    @SerializedName("stop_distance")
    @Expose
    var stopDistance: Number? = null

    /**
     * Sound to play while the mob is being tempted.
     */
    @SerializedName("tempt_sound")
    @Expose
    var temptSound: String? = null

    /**
     * Distance in blocks this mob can get tempted by a player holding an item they like.
     */
    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null
}
