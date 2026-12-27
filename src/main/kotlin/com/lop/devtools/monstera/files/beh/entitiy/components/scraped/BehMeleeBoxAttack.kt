package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehMeleeBoxAttack : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("on_kill")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onKillData: OnKill? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onKill {
     *     event = killed_enemy_event
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onKill(value: OnKill.() -> Unit) {
        onKillData = (onKillData ?: OnKill()).apply(value)
    }

    @SerializedName("attack_once")
    @Expose
    var attackOnce: Boolean? = null

    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    @SerializedName("on_attack")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onAttackData: OnAttack? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onAttack {
     *     event = countdown_to_perish_event
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onAttack(value: OnAttack.() -> Unit) {
        onAttackData = (onAttackData ?: OnAttack()).apply(value)
    }

    @SerializedName("track_target")
    @Expose
    var trackTarget: Boolean? = null

    @SerializedName("random_stop_interval")
    @Expose
    var randomStopInterval: Number? = null

    @SerializedName("can_spread_on_fire")
    @Expose
    var canSpreadOnFire: Boolean? = null

    @SerializedName("require_complete_path")
    @Expose
    var requireCompletePath: Boolean? = null

    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null

    @SerializedName("melee_fov")
    @Expose
    var meleeFov: Number? = null

    class OnKill : MonsteraRawFile() {

        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    class OnAttack : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    /**
     * Defines the entity types this entity will attack.
     */
    @SerializedName("attack_types")
    @Expose
    var attackTypes: String? = null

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
     * The attack reach of the mob will be a box with the size of the mobs bounds increased by this value
     * in all horizontal directions.
     */
    @SerializedName("horizontal_reach")
    @Expose
    var horizontalReach: Number? = null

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
     * Minimum base time, in seconds, before recalculating a new attack path to the target (before
     * increases are applied).
     */
    @SerializedName("min_path_time")
    @Expose
    var minPathTime: Number? = null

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
