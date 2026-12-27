package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehMoveOutdoors : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
        
    @SerializedName("timeout_cooldown")
    @Expose
    var timeoutCooldown: Number? = null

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
     * The radius away from the target block to count as reaching the goal
     */
    @SerializedName("goal_radius")
    @Expose
    var goalRadius: Number? = null

    /**
     * The amount of times to try finding a random outdoors position before failing
     */
    @SerializedName("search_count")
    @Expose
    var searchCount: Number? = null

    /**
     * The y range to search for an outdoors position for
     */
    @SerializedName("search_height")
    @Expose
    var searchHeight: Number? = null

    /**
     * The x and z range to search for an outdoors position for
     */
    @SerializedName("search_range")
    @Expose
    var searchRange: Number? = null
}
