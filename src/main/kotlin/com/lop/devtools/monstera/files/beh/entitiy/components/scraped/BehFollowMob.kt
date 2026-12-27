package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehFollowMob : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
        
    @SerializedName("stop_distance")
    @Expose
    var stopDistance: Number? = null
        
    @SerializedName("search_range")
    @Expose
    var searchRange: Number? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("filters")
    @Expose
    var filtersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * If non-empty, provides criteria for filtering which nearby Mobs can be followed. If empty default
     * criteria will be used, which will exclude Players, Squid variants, Fish variants, Tadpoles,
     * Dolphins, and mobs of the same type as the owner of the Goal.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun filters(value: BehEntityFilter.() -> Unit) {
        filtersData = (filtersData ?: BehEntityFilter()).apply(value)
    }

    /**
     * The type of actor to prefer following. If left unspecified, a random actor among those in range will
     * be chosen.
     */
    @SerializedName("preferred_actor_type")
    @Expose
    var preferredActorType: String? = null

    /**
     * If true, the mob will respect the 'minecraft:home' component's 'restriction_radius' field when
     * choosing a target to follow. If false, it will choose target position without considering home
     * restrictions.
     */
    @SerializedName("use_home_position_restriction")
    @Expose
    var useHomePositionRestriction: Boolean? = null
}
