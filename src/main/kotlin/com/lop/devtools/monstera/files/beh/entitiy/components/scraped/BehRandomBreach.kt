package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehRandomBreach : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("interval")
    @Expose
    var interval: Number? = null
        
    @SerializedName("xz_dist")
    @Expose
    var xzDist: Number? = null
        
    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null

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
     * Movement speed multiplier of the mob when using this AI Goal
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    /**
     * Distance in blocks that the mob will look up or down for a new spot to move to. Must be at least 1
     */
    @SerializedName("y_dist")
    @Expose
    var yDist: Number? = null
}
