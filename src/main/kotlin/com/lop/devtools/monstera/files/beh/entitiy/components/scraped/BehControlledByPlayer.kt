package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehControlledByPlayer : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("mount_speed_multiplier")
    @Expose
    var mountSpeedMultiplier: Number? = null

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
     * The entity will attempt to rotate to face where the player is facing each tick. The entity will
     * target this percentage of their difference in their current facing angles each tick (from 0.0 to 1.0
     * where 1.0 = 100%). This is limited by "fractional_rotation_limit". A value of 0.0 will result in the
     * entity no longer turning to where the player is facing.
     */
    @SerializedName("fractional_rotation")
    @Expose
    var fractionalRotation: Number? = null

    /**
     * Limits the total degrees the entity can rotate to face where the player is facing on each tick.
     */
    @SerializedName("fractional_rotation_limit")
    @Expose
    var fractionalRotationLimit: Number? = null
}
