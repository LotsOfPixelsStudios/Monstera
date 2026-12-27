package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehFloatWander : MonsteraRawFile() {
    @SerializedName("xz_dist")
    @Expose
    var xzDist: Number? = null
        
    @SerializedName("y_dist")
    @Expose
    var yDist: Number? = null
        
    @SerializedName("y_offset")
    @Expose
    var yOffset: Number? = null
        
    @SerializedName("random_reselect")
    @Expose
    var randomReselect: Boolean? = null
        
    @SerializedName("float_duration")
    @Expose
    var floatDurationData: MutableList<Number>? = null

    fun floatDuration(vararg value: Number) {
        floatDurationData = (floatDurationData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("must_reach")
    @Expose
    var mustReach: Boolean? = null

    /**
     * If true, the mob will have an additional buffer zone around it to avoid collisions with blocks when
     * picking a position to wander to.
     */
    @SerializedName("additional_collision_buffer")
    @Expose
    var additionalCollisionBuffer: Boolean? = null

    /**
     * If true allows the mob to navigate through liquids on its way to the target position.
     */
    @SerializedName("allow_navigating_through_liquids")
    @Expose
    var allowNavigatingThroughLiquids: Boolean? = null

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
     * If true, the MoveControl flag will be added to the behavior which means that it can no longer be
     * active at the same time as other behaviors with MoveControl.
     */
    @SerializedName("float_wander_has_move_control")
    @Expose
    var floatWanderHasMoveControl: Boolean? = null

    /**
     * If true, will prioritize finding random positions in the vicinity of surfaces, i.e. blocks that are
     * not Air or Liquid.
     */
    @SerializedName("navigate_around_surface")
    @Expose
    var navigateAroundSurface: Boolean? = null

    /**
     * The horizontal distance in blocks that the goal will check for a surface from a candidate position.
     * Only valid when `navigate_around_surface` is true.
     */
    @SerializedName("surface_xz_dist")
    @Expose
    var surfaceXzDist: Number? = null

    /**
     * The vertical distance in blocks that the goal will check for a surface from a candidate position.
     * Only valid when `navigate_around_surface` is true.
     */
    @SerializedName("surface_y_dist")
    @Expose
    var surfaceYDist: Number? = null

    /**
     * If true, the mob will respect home position restrictions when choosing new target positions. If
     * false, it will choose target position without considering home restrictions
     */
    @SerializedName("use_home_position_restriction")
    @Expose
    var useHomePositionRestriction: Boolean? = null
}
