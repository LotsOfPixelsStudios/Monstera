package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehHarvestFarmBlock : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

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
     * Distance in blocks within the entity considers it has reached it's target position.
     */
    @SerializedName("goal_radius")
    @Expose
    var goalRadius: Number? = null

    /**
     * The maximum amount of time in seconds that the goal can take before searching for the first harvest
     * block. The time is chosen between 0 and this number.
     */
    @SerializedName("max_seconds_before_search")
    @Expose
    var maxSecondsBeforeSearch: Number? = null

    /**
     * The maximum amount of time in seconds that the goal can take before searching again, after failing
     * to find a a harvest block already. The time is chosen between 0 and this number.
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
     * The height in blocks the entity will search within to find a valid target position.
     */
    @SerializedName("search_height")
    @Expose
    var searchHeight: Number? = null

    /**
     * The distance in blocks the entity will search within to find a valid target position.
     */
    @SerializedName("search_range")
    @Expose
    var searchRange: Number? = null

    /**
     * The amount of time in seconds that the goal will cooldown after a successful reap/sow, before it can
     * start again.
     */
    @SerializedName("seconds_until_new_task")
    @Expose
    var secondsUntilNewTask: Number? = null
}
