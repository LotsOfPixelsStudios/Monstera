package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class BehAquaticChargeAttack : MonsteraRawFile() {

    /**
     * Horizontal reach grown around the mob's AABB to register a hit.
     */
    @SerializedName("attack_reach")
    @Expose
    var attackReach: Number? = null

    @SerializedName("charge_cooldown_time")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var chargeCooldownTimeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Range of time in seconds to wait before starting another charge.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun chargeCooldownTime(value: ValueRange.() -> Unit) {
        chargeCooldownTimeData = (chargeCooldownTimeData ?: ValueRange()).apply(value)
    }

    /**
     * Distance beyond the target the mob aims during a charge.
     */
    @SerializedName("charge_overshoot_distance")
    @Expose
    var chargeOvershootDistance: Number? = null

    /**
     * Absolute speed used during the charge attack.
     */
    @SerializedName("charge_speed")
    @Expose
    var chargeSpeed: Number? = null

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
     * Knockback force applied to the target on hit.
     */
    @SerializedName("knockback_force")
    @Expose
    var knockbackForce: Number? = null

    /**
     * Maximum distance at which the mob attempts a charge.
     */
    @SerializedName("max_charge_distance")
    @Expose
    var maxChargeDistance: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null
}
