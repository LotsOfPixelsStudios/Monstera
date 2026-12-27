package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class BehUseKineticWeapon : MonsteraRawFile() {

    /**
     * The distance to the target within which the mob begins using its kinetic weapon.
     */
    @SerializedName("approach_distance")
    @Expose
    var approachDistance: Number? = null

    /**
     * Allows the mob to perform this melee attack behavior only once during its lifetime.
     */
    @SerializedName("attack_once")
    @Expose
    var attackOnce: Boolean? = null

    /**
     * Defines the entity types this entity will attack.
     */
    @SerializedName("attack_types")
    @Expose
    var attackTypes: String? = null

    /**
     * Allows the mob, if on fire and empty handed, to ignite its target upon a successful attack.
     */
    @SerializedName("can_spread_on_fire")
    @Expose
    var canSpreadOnFire: Boolean? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("cooldown_distance")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var cooldownDistanceData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * The distance the mob retreats to after all of the item's "minecraft:kinetic_weapon" component's
     * "max_duration" values have elapsed. After reaching this position and once "cooldown" has elapsed,
     * the mob will approach again. This value is added to the reach midpoint.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun cooldownDistance(value: ValueRange.() -> Unit) {
        cooldownDistanceData = (cooldownDistanceData ?: ValueRange()).apply(value)
    }

    /**
     * Multiplier applied to the mob's movement speed while on cooldown.
     */
    @SerializedName("cooldown_speed_multiplier")
    @Expose
    var cooldownSpeedMultiplier: Number? = null

    /**
     * Cooldown time, in seconds, between consecutive attacks.
     */
    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null

    /**
     * Allows the mob to override its mount's navigation behavior with the logic defined by this goal.
     * Requires the mount to be running the "minecraft:behavior.mount_pathing" goal, which default behavior
     * will be ignored.
     */
    @SerializedName("hijack_mount_navigation")
    @Expose
    var hijackMountNavigation: Boolean? = null

    /**
     * Time, in seconds, added to the attack path recalculation interval when the target is beyond
     * "path_inner_boundary".
     */
    @SerializedName("inner_boundary_time_increase")
    @Expose
    var innerBoundaryTimeIncrease: Number? = null

    /**
     * Maximum base time, in seconds, before recalculating a new attack path to the target (before
     * increases are applied).
     */
    @SerializedName("max_path_time")
    @Expose
    var maxPathTime: Number? = null

    /**
     * Field of view, in degrees, used by the hard-coded sensing component to detect a valid attack target.
     */
    @SerializedName("melee_fov")
    @Expose
    var meleeFov: Number? = null

    /**
     * Minimum base time, in seconds, before recalculating a new attack path to the target (before
     * increases are applied).
     */
    @SerializedName("min_path_time")
    @Expose
    var minPathTime: Number? = null

    @SerializedName("on_attack")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onAttackData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Defines the event to trigger when this entity successfully attacks.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onAttack(value: EventTrigger.() -> Unit) {
        onAttackData = (onAttackData ?: EventTrigger()).apply(value)
    }

    @SerializedName("on_kill")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onKillData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Defines the event to trigger when this entity kills the target.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onKill(value: EventTrigger.() -> Unit) {
        onKillData = (onKillData ?: EventTrigger()).apply(value)
    }

    /**
     * Time, in seconds, added to the attack path recalculation interval when the target is beyond
     * "path_outer_boundary".
     */
    @SerializedName("outer_boundary_time_increase")
    @Expose
    var outerBoundaryTimeIncrease: Number? = null

    /**
     * Time, in seconds, added to the attack path recalculation interval when the mob cannot move along the
     * current path.
     */
    @SerializedName("path_fail_time_increase")
    @Expose
    var pathFailTimeIncrease: Number? = null

    /**
     * Distance at which to increase attack path recalculation by "inner_boundary_time_increase".
     */
    @SerializedName("path_inner_boundary")
    @Expose
    var pathInnerBoundary: Number? = null

    /**
     * Distance at which to increase attack path recalculation by "outer_boundary_time_increase".
     */
    @SerializedName("path_outer_boundary")
    @Expose
    var pathOuterBoundary: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * Defines a 1-in-N chance for the mob to stop its current attack, where N equals
     * "random_stop_interval".
     */
    @SerializedName("random_stop_interval")
    @Expose
    var randomStopInterval: Number? = null

    @SerializedName("reposition_distance")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var repositionDistanceData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * The distance the mob retreats to once the target is closer than the midpoint of the item's
     * "minecraft:kinetic_weapon" component's minimum and maximum "reach". After reaching this position,
     * the mob will charge again. This value is added to the reach midpoint.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun repositionDistance(value: ValueRange.() -> Unit) {
        repositionDistanceData = (repositionDistanceData ?: ValueRange()).apply(value)
    }

    /**
     * Multiplier applied to the mob's movement speed while repositioning.
     */
    @SerializedName("reposition_speed_multiplier")
    @Expose
    var repositionSpeedMultiplier: Number? = null

    /**
     * Specifies whether a full navigation path from the mob to the target is required.
     */
    @SerializedName("require_complete_path")
    @Expose
    var requireCompletePath: Boolean? = null

    /**
     * Multiplier applied to the mob's movement speed when moving toward its target.
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    /**
     * Allows the mob to track its target even if it lacks a hard-coded sensing component.
     */
    @SerializedName("track_target")
    @Expose
    var trackTarget: Boolean? = null

    /**
     * Multiplier applied to each "min_speed" and "min_relative_speed" condition in the item's
     * "minecraft:kinetic_weapon" component.
     */
    @SerializedName("weapon_min_speed_multiplier")
    @Expose
    var weaponMinSpeedMultiplier: Number? = null

    /**
     * Multiplier applied to the item's "minecraft:kinetic_weapon" component's "reach".
     */
    @SerializedName("weapon_reach_multiplier")
    @Expose
    var weaponReachMultiplier: Number? = null

    /**
     * Maximum rotation, in degrees, on the X-axis while the mob is trying to look at its target.
     */
    @SerializedName("x_max_rotation")
    @Expose
    var xMaxRotation: Number? = null

    /**
     * Maximum rotation, in degrees, on the Y-axis while the mob is trying to look at its target.
     */
    @SerializedName("y_max_head_rotation")
    @Expose
    var yMaxHeadRotation: Number? = null
}
