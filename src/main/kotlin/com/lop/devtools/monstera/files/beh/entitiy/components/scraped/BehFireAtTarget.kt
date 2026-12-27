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

class BehFireAtTarget : MonsteraRawFile() {

    /**
     * The cooldown time in seconds before this goal can be used again.
     */
    @SerializedName("attack_cooldown")
    @Expose
    var attackCooldown: Number? = null

    @SerializedName("attack_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var attackRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Target needs to be within this range for the attack to happen.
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

    /**
     * Maximum head rotation (in degrees), on the X-axis, that this entity can apply while trying to look
     * at the target.
     */
    @SerializedName("max_head_rotation_x")
    @Expose
    var maxHeadRotationX: Number? = null

    /**
     * Maximum head rotation (in degrees), on the Y-axis, that this entity can apply while trying to look
     * at the target.
     */
    @SerializedName("max_head_rotation_y")
    @Expose
    var maxHeadRotationY: Number? = null

    /**
     * Entity anchor for the projectile spawn location.
     */
    @SerializedName("owner_anchor")
    @Expose
    var ownerAnchor: Number? = null

    @SerializedName("owner_offset")
    @Expose
    var ownerOffsetData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * Offset vector from the owner_anchor.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun ownerOffset(vararg value: Number) {
        ownerOffsetData = (ownerOffsetData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Time in seconds between firing the projectile and ending the goal.
     */
    @SerializedName("post_shoot_delay")
    @Expose
    var postShootDelay: Number? = null

    /**
     * Time in seconds before firing the projectile.
     */
    @SerializedName("pre_shoot_delay")
    @Expose
    var preShootDelay: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * Actor definition to use as projectile for the ranged attack. The actor must be a projectile. This
     * field is required for the goal to be usable.
     */
    @SerializedName("projectile_def")
    @Expose
    var projectileDef: String? = null

    /**
     * Field of view (in degrees) when using sensing to detect a target for attack.
     */
    @SerializedName("ranged_fov")
    @Expose
    var rangedFov: Number? = null

    /**
     * Entity anchor for projectile target.
     */
    @SerializedName("target_anchor")
    @Expose
    var targetAnchor: Number? = null

    @SerializedName("target_offset")
    @Expose
    var targetOffsetData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * Offset vector from the target_anchor.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun targetOffset(vararg value: Number) {
        targetOffsetData = (targetOffsetData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }
}
