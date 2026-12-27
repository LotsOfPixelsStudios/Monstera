package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehFertilizeFarmBlock : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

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
     * Distance in blocks within the mob considers it has reached it's target position.
     */
    @SerializedName("goal_radius")
    @Expose
    var goalRadius: Number? = null

    /**
     * The maximum number of times the mob will use fertilzer on the target block.
     */
    @SerializedName("max_fertilizer_usage")
    @Expose
    var maxFertilizerUsage: Number? = null

    /**
     * The maximum amount of time in seconds that the goal can take before searching again. The time is
     * chosen between 0 and this number.
     */
    @SerializedName("search_cooldown_max_seconds")
    @Expose
    var searchCooldownMaxSeconds: Number? = null

    /**
     * The number of randomly selected blocks each tick that the mob will check within its search range and
     * height for a valid block to move to. A value of 0 will have the mob check every block within range
     * in one tick.
     */
    @SerializedName("search_count")
    @Expose
    var searchCount: Number? = null

    /**
     * The height in blocks the mob will search within to find a valid target position.
     */
    @SerializedName("search_height")
    @Expose
    var searchHeight: Number? = null

    /**
     * The distance in blocks the mob will search within to find a valid target position.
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
