package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehDragonstrafeplayer : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * The speed this entity moves when this behavior has started or while it's active.
     */
    @SerializedName("active_speed")
    @Expose
    var activeSpeed: Number? = null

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
     * Maximum distance of this entity's fireball attack while strafing.
     */
    @SerializedName("fireball_range")
    @Expose
    var fireballRange: Number? = null

    /**
     * The speed this entity moves while this behavior is not active.
     */
    @SerializedName("flight_speed")
    @Expose
    var flightSpeed: Number? = null

    /**
     * Percent chance to to switch this entity's strafe direction between clockwise and counterclockwise.
     * Switch direction chance occurs each time a new target is chosen (1.0 = 100%).
     */
    @SerializedName("switch_direction_probability")
    @Expose
    var switchDirectionProbability: Number? = null

    /**
     * Time (in seconds) the target must be in fireball range, and in view [ie, no solid terrain in-between
     * the target and this entity], before a fireball can be shot.
     */
    @SerializedName("target_in_range_and_in_view_time")
    @Expose
    var targetInRangeAndInViewTime: Number? = null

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

    /**
     * The target must be within "view_angle" degrees of the dragon's current rotation before a fireball
     * can be shot.
     */
    @SerializedName("view_angle")
    @Expose
    var viewAngle: Number? = null
}
