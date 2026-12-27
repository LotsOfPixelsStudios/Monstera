package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehDragonchargeplayer : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * The speed this entity moves when this behavior has started or while it's active.
     */
    @SerializedName("active_speed")
    @Expose
    var activeSpeed: Number? = null

    /**
     * If the dragon is outside the "target_zone" for longer than "continue_charge_threshold_time" seconds,
     * the charge is canceled.
     */
    @SerializedName("continue_charge_threshold_time")
    @Expose
    var continueChargeThresholdTime: Number? = null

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
     * The speed this entity moves while this behavior is not active.
     */
    @SerializedName("flight_speed")
    @Expose
    var flightSpeed: Number? = null

    @SerializedName("target_zone")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var targetZoneData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Minimum and maximum distance, from the target, this entity can use this behavior.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun targetZone(value: ValueRange.() -> Unit) {
        targetZoneData = (targetZoneData ?: ValueRange()).apply(value)
    }

    /**
     * The speed at which this entity turns while using this behavior.
     */
    @SerializedName("turn_speed")
    @Expose
    var turnSpeed: Number? = null
}
