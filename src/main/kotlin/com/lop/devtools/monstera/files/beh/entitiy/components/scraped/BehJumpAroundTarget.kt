package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class BehJumpAroundTarget : MonsteraRawFile() {

    /**
     * Enables collision checks when calculating the jump. Setting check_collision to true may affect
     * performance and should be used with care.
     */
    @SerializedName("check_collision")
    @Expose
    var checkCollision: Boolean? = null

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
     * Scaling temporarily applied to the entity's AABB bounds when jumping. A smaller bounding box reduces
     * the risk of collisions during the jump. When check_collision is true it also increases the chance of
     * being able to jump when close to obstacles.
     */
    @SerializedName("entity_bounding_box_scale")
    @Expose
    var entityBoundingBoxScale: Number? = null

    @SerializedName("filters")
    @Expose
    var filtersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * Conditions that need to be met for the behavior to start.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun filters(value: BehEntityFilter.() -> Unit) {
        filtersData = (filtersData ?: BehEntityFilter()).apply(value)
    }

    @SerializedName("jump_angles")
    @Expose
    var jumpAnglesData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * The jump angles in float degrees that are allowed when performing the jump. The order in which the
     * angles are chosen is randomized.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun jumpAngles(vararg value: Number) {
        jumpAnglesData = (jumpAnglesData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * The time in seconds to spend in cooldown before this goal can be used again.
     */
    @SerializedName("jump_cooldown_duration")
    @Expose
    var jumpCooldownDuration: Number? = null

    /**
     * The time in seconds to spend in cooldown after being hurt before this goal can be used again.
     */
    @SerializedName("jump_cooldown_when_hurt_duration")
    @Expose
    var jumpCooldownWhenHurtDuration: Number? = null

    @SerializedName("landing_distance_from_target")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var landingDistanceFromTargetData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * The range deciding how close to and how far away from the target the landing position can be when
     * jumping.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun landingDistanceFromTarget(value: ValueRange.() -> Unit) {
        landingDistanceFromTargetData = (landingDistanceFromTargetData ?: ValueRange()).apply(value)
    }

    /**
     * This angle (in degrees) is used for controlling the spread when picking a landing position behind
     * the target. A zero spread angle means the landing position will be straight behind the target with
     * no variance. A 90 degree spread angle means the landing position can be up to 45 degrees to the left
     * and to the right of the position straight behind the target's view direction.
     */
    @SerializedName("landing_position_spread_degrees")
    @Expose
    var landingPositionSpreadDegrees: Number? = null

    /**
     * If the entity was hurt within these last seconds, the jump_cooldown_when_hurt_duration will be used
     * instead of jump_cooldown_duration.
     */
    @SerializedName("last_hurt_duration")
    @Expose
    var lastHurtDuration: Number? = null

    /**
     * If the entity's line of sight towards its target is obstructed by an obstacle with a height below
     * this number, the obstacle will be ignored, and the goal will try to find a valid landing position.
     */
    @SerializedName("line_of_sight_obstruction_height_ignore")
    @Expose
    var lineOfSightObstructionHeightIgnore: Number? = null

    /**
     * Maximum velocity a jump can be performed at.
     */
    @SerializedName("max_jump_velocity")
    @Expose
    var maxJumpVelocity: Number? = null

    /**
     * The time in seconds to spend preparing for the jump.
     */
    @SerializedName("prepare_jump_duration")
    @Expose
    var prepareJumpDuration: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * The number of blocks above the entity's head that has to be air for this goal to be usable.
     */
    @SerializedName("required_vertical_space")
    @Expose
    var requiredVerticalSpace: Number? = null

    /**
     * The number of blocks above and below from the jump target position that will be checked to find a
     * surface to land on.
     */
    @SerializedName("snap_to_surface_block_range")
    @Expose
    var snapToSurfaceBlockRange: Number? = null

    @SerializedName("valid_distance_to_target")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var validDistanceToTargetData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Target needs to be within this range for the jump to happen.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun validDistanceToTarget(value: ValueRange.() -> Unit) {
        validDistanceToTargetData = (validDistanceToTargetData ?: ValueRange()).apply(value)
    }
}
