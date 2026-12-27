package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.BehEntityTypes
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehNearestAttackableTarget : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("must_see")
    @Expose
    var mustSee: Boolean? = null

    @SerializedName("reselect_targets")
    @Expose
    var reselectTargets: Boolean? = null

    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null

    @SerializedName("must_see_forget_duration")
    @Expose
    var mustSeeForgetDuration: Number? = null

    @SerializedName("entity_types")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var entityTypesData: MutableList<BehEntityTypes>? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * entityType {
     *     mustSee = true
     *     maxDist = 8
     *     filters { }
     * }
     * entityType {  }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun entityType(value: BehEntityTypes.() -> Unit) {
        entityTypesData = (entityTypesData ?: mutableListOf()).also { it.add(BehEntityTypes().apply(value)) }
    }

    @SerializedName("attack_interval")
    @Expose
    var attackInterval: Number? = null

    @SerializedName("persist_time")
    @Expose
    var persistTime: Number? = null

    @SerializedName("attack_interval_min")
    @Expose
    var attackIntervalMin: Number? = null

    @SerializedName("must_reach")
    @Expose
    var mustReach: Boolean? = null

    @SerializedName("scan_interval")
    @Expose
    var scanInterval: Number? = null

    @SerializedName("target_search_height")
    @Expose
    var targetSearchHeight: Number? = null

    /**
     * If true, this entity can attack its owner.
     */
    @SerializedName("attack_owner")
    @Expose
    var attackOwner: Boolean? = null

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
     * Allows the actor to be set to persist upon targeting a player
     */
    @SerializedName("set_persistent")
    @Expose
    var setPersistent: Boolean? = null

    /**
     * Probability (0.0 to 1.0) that this entity will accept a found target. Checked each time a valid
     * target is found during scanning.
     */
    @SerializedName("target_acquisition_probability")
    @Expose
    var targetAcquisitionProbability: Number? = null

    /**
     * Multiplied with the target's armor coverage percentage to modify "max_dist" when detecting an
     * invisible target.
     */
    @SerializedName("target_invisible_multiplier")
    @Expose
    var targetInvisibleMultiplier: Number? = null

    /**
     * Multiplied with the target type's "max_dist" when trying to detect a sneaking target.
     */
    @SerializedName("target_sneak_visibility_multiplier")
    @Expose
    var targetSneakVisibilityMultiplier: Number? = null
}
