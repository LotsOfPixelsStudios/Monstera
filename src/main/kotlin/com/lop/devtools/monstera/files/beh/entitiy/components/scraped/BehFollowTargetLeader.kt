package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class BehFollowTargetLeader : MonsteraRawFile() {

    /**
     * If true, the mob will always search for a valid leader to follow if none is found or current leader
     * is not valid anymore
     */
    @SerializedName("always_look_for_leader")
    @Expose
    var alwaysLookForLeader: Boolean? = null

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
     * Defines the distance in blocks the mob will stay from its target while following.
     */
    @SerializedName("follow_distance")
    @Expose
    var followDistance: Number? = null

    @SerializedName("leader_filters")
    @Expose
    var leaderFiltersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * The filters to use when determining if a mob is a suitable leader or not.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun leaderFilters(value: BehEntityFilter.() -> Unit) {
        leaderFiltersData = (leaderFiltersData ?: BehEntityFilter()).apply(value)
    }

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * Number of ticks that must pass before a new search is initiated after a target is not found, lost,
     * or becomes invalid.
     */
    @SerializedName("search_cooldown")
    @Expose
    var searchCooldown: Number? = null

    /**
     * Movement speed multiplier of the mob when using this AI Goal
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    /**
     * Defines the maximum distance in blocks a mob can get from its target leader before giving up trying
     * to follow it.
     */
    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null
}
