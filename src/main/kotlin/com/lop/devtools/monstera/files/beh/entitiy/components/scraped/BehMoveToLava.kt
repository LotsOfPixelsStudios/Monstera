package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehMoveToLava : MonsteraRawFile() {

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
     * Distance in blocks within the mob considers it has reached the goal. This is the "wiggle room" to
     * stop the AI from bouncing back and forth trying to reach a specific spot.
     */
    @SerializedName("goal_radius")
    @Expose
    var goalRadius: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * The number of randomly selected blocks each tick that the mob will check within its search range and
     * height for a valid block to move to. A value of 0 will have the mob check every block within range
     * in one tick.
     */
    @SerializedName("search_count")
    @Expose
    var searchCount: Number? = null

    /**
     * Height in blocks the mob will look for lava to move towards
     */
    @SerializedName("search_height")
    @Expose
    var searchHeight: Number? = null

    /**
     * The distance in blocks it will look for lava to move towards
     */
    @SerializedName("search_range")
    @Expose
    var searchRange: Number? = null

    /**
     * Movement speed multiplier of the mob when using this goal.
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
}
