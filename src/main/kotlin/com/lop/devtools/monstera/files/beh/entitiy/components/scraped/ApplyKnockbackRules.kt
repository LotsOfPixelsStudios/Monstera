package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class ApplyKnockbackRules : MonsteraRawFile() {

    @SerializedName("presets")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var presetsData: MutableList<Presets>? = null
        @MonsteraBuildSetter set

    /**
     * Array of rules instances defining how knockback should be applied to the entity.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun presets(value: Presets.() -> Unit) {
        presetsData = (presetsData ?: mutableListOf()).also { it.add(Presets().apply(value)) }
    }

    class Presets : MonsteraRawFile() {

        /**
         * Whether or not the target should be fully immersed in water for the knockback rules to apply.
         */
        @SerializedName("check_if_target_is_immersed_in_water")
        @Expose
        var checkIfTargetIsImmersedInWater: Boolean? = null

        /**
         * Defines the approach for combining extra knockback from enchantments or sprinting: -
         * "reapply_default": Reapplies knockback again with default knockback parameters, i.e. values not
         * defined by this component. - "multiply_reduced": Multiplies the extra knockback with the base
         * knockback and a reduction factor, and adds it to the base knockback. One of: reapply_default,
         * multiply_reduced
         */
        @SerializedName("extra_knockback_approach")
        @Expose
        var extraKnockbackApproach: String? = null

        @SerializedName("filter")
        @Expose
        var filterData: BehEntityFilter? = null
            @MonsteraBuildSetter set

        /**
         * Filter for the entity type that will be affected by these knockback rules.
         */
        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun filter(value: BehEntityFilter.() -> Unit) {
            filterData = (filterData ?: BehEntityFilter()).apply(value)
        }

        /**
         * Power with which a target should be knocked backwards.
         */
        @SerializedName("horizontal_power")
        @Expose
        var horizontalPower: Number? = null

        /**
         * Defines how knockback is applied to the target: - "relative_horizontal": Applies knockback along the
         * horizontal direction from the attacker to the target. - "hit_direction": Applies knockback based on
         * the hit direction and the point of impact (e.g. hits to the bottom of the entity or from below push
         * it upward, hits on the left side of the entity push it to the right). One of: relative_horizontal,
         * hit_direction
         */
        @SerializedName("knockback_mode")
        @Expose
        var knockbackMode: String? = null

        /**
         * Scaling factor to the magnitude of knockback based on the inverse square of the damage.
         */
        @SerializedName("scale_with_damage")
        @Expose
        var scaleWithDamage: Boolean? = null

        /**
         * Scaling factor to apply to the target's velocity before applying knockback.
         */
        @SerializedName("slowdown_scale")
        @Expose
        var slowdownScale: Number? = null

        /**
         * Power with which a target should be knocked upwards.
         */
        @SerializedName("vertical_power")
        @Expose
        var verticalPower: Number? = null

        /**
         * Maximum allowed Y velocity after target's knockback rules have been evaluated.
         */
        @SerializedName("vertical_velocity_cap")
        @Expose
        var verticalVelocityCap: Number? = null
    }
}
