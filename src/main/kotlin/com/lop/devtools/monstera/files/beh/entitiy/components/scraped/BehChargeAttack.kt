package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehChargeAttack : MonsteraRawFile() {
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
     * A charge attack cannot start if the entity is farther than this distance to the target.
     */
    @SerializedName("max_distance")
    @Expose
    var maxDistance: Number? = null

    /**
     * A charge attack cannot start if the entity is closer than this distance to the target.
     */
    @SerializedName("min_distance")
    @Expose
    var minDistance: Number? = null

    @SerializedName("sound_event")
    @Expose
    var soundEvent: String? = null

    /**
     * Modifies the entity's speed when charging toward the target.
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    /**
     * Percent chance this entity will start a charge attack, if not already attacking (1.0 = 100%).
     */
    @SerializedName("success_rate")
    @Expose
    var successRate: Number? = null
}
