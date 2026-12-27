package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehSlimeAttack : MonsteraRawFile() {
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

    @SerializedName("grow_tired_cooldown_time")
    @Expose
    var growTiredCooldownTime: Number? = null

    /**
     * Allows the actor to be set to persist upon targeting a player
     */
    @SerializedName("set_persistent")
    @Expose
    var setPersistent: Boolean? = null

    /**
     * During attack behavior, this multiplier modifies the entity's speed when moving toward the target.
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    /**
     * Maximum rotation (in degrees), on the X-axis, this entity can rotate while trying to look at the
     * target.
     */
    @SerializedName("x_max_rotation")
    @Expose
    var xMaxRotation: Number? = null

    /**
     * Maximum rotation (in degrees), on the Y-axis, this entity can rotate while trying to look at the
     * target.
     */
    @SerializedName("y_max_rotation")
    @Expose
    var yMaxRotation: Number? = null
}
