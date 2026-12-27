package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.DebugMarker
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.getMonsteraLogger

class BehRangedAttack : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("burst_shots")
    @Expose
    var burstShots: Number? = null

    @SerializedName("burst_interval")
    @Expose
    var burstInterval: Number? = null

    @SerializedName("charge_charged_trigger")
    @Expose
    var chargeChargedTrigger: Number? = null

    @SerializedName("charge_shoot_trigger")
    @Expose
    var chargeShootTrigger: Number? = null

    @SerializedName("attack_interval_min")
    @Expose
    var attackIntervalMin: Number? = null

    @SerializedName("attack_interval_max")
    @Expose
    var attackIntervalMax: Number? = null

    @SerializedName("attack_radius")
    @Expose
    var attackRadius: Number? = null

    @SerializedName("swing")
    @Expose
    var swing: Boolean? = null

    @SerializedName("attack_radius_min")
    @Expose
    var attackRadiusMin: Number? = null

    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    @SerializedName("target_in_sight_time")
    @Expose
    var targetInSightTime: Number? = null

    @SerializedName("attack_interval")
    @Expose
    var attackInterval: Number? = null

    @DebugMarker
    fun verify() {
        if(attackRadius == null) {
            getMonsteraLogger(this.javaClass.name).warn("Ranged attack has no attackRadius!")
        }
    }

    @SerializedName("attack_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var attackRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Range of distances from the target within which the entity can perform a ranged attack.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun attackRange(value: ValueRange.() -> Unit) {
        attackRangeData = (attackRangeData ?: ValueRange()).apply(value)
    }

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
     * Controls how the entity moves while its target is within the configured attack range.
     * "hold_position" makes the entity stop and hold its position while facing and attacking the target.
     * "follow_target" makes the entity continue moving toward the target while attacking, stopping just
     * outside the minimum attack range. One of: hold_position, follow_target
     */
    @SerializedName("in_range_movement_mode")
    @Expose
    var inRangeMovementMode: String? = null

    /**
     * Field of view (in degrees) when using sensing to detect a target for attack.
     */
    @SerializedName("ranged_fov")
    @Expose
    var rangedFov: Number? = null

    /**
     * Allows the actor to be set to persist upon targeting a player
     */
    @SerializedName("set_persistent")
    @Expose
    var setPersistent: Boolean? = null

    /**
     * Maximum rotation (in degrees), on the X-axis, this entity can rotate while trying to look at the
     * target.
     */
    @SerializedName("x_max_rotation")
    @Expose
    var xMaxRotation: Number? = null

    /**
     * Maximum rotation (in degrees), on the Y-axis, this entity can rotate its head while trying to look
     * at the target.
     */
    @SerializedName("y_max_head_rotation")
    @Expose
    var yMaxHeadRotation: Number? = null
}
