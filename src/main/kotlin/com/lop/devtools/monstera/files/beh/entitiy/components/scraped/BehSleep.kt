package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehSleep : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("goal_radius")
    @Expose
    var goalRadius: Number? = null
        
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
        
    @SerializedName("sleep_collider_height")
    @Expose
    var sleepColliderHeight: Number? = null
        
    @SerializedName("sleep_collider_width")
    @Expose
    var sleepColliderWidth: Number? = null
        
    @SerializedName("sleep_y_offset")
    @Expose
    var sleepYOffset: Number? = null
        
    @SerializedName("timeout_cooldown")
    @Expose
    var timeoutCooldown: Number? = null

    /**
     * If true, the mob will be able to use the sleep goal if riding something
     */
    @SerializedName("can_sleep_while_riding")
    @Expose
    var canSleepWhileRiding: Boolean? = null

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
     * Time in seconds the mob has to wait before using the goal again
     */
    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null
}
