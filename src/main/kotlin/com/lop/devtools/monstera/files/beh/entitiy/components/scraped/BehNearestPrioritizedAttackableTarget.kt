package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.BehEntityTypes
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehNearestPrioritizedAttackableTarget : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("attack_interval")
    @Expose
    var attackInterval: Number? = null
        
    @SerializedName("reselect_targets")
    @Expose
    var reselectTargets: Boolean? = null
        
    @SerializedName("target_search_height")
    @Expose
    var targetSearchHeight: Number? = null
        
    @SerializedName("entity_types")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var entityTypesData: MutableList<BehEntityTypes>? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * entityTypes {
     *     maxDist = 12
     *     priority = 0
     *     filters { }
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun entityType(value: BehEntityTypes.() -> Unit) {
        entityTypesData = (entityTypesData ?: mutableListOf()).also { it.add(BehEntityTypes().apply(value)) }
    }

    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null
        
    @SerializedName("persist_time")
    @Expose
    var persistTime: Number? = null
        
    @SerializedName("must_see")
    @Expose
    var mustSee: Boolean? = null
        
    @SerializedName("must_reach")
    @Expose
    var mustReach: Boolean? = null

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
     * If true, this mob will also attack mobs that hurt its owner.
     */
    @SerializedName("hurt_owner")
    @Expose
    var hurtOwner: Boolean? = null

    /**
     * Determines the amount of time in seconds that this mob will look for a target before forgetting
     * about it and looking for a new one when the target isn't visible any more
     */
    @SerializedName("must_see_forget_duration")
    @Expose
    var mustSeeForgetDuration: Number? = null

    /**
     * How many ticks to wait between scanning for a target.
     */
    @SerializedName("scan_interval")
    @Expose
    var scanInterval: Number? = null

    /**
     * Allows the actor to be set to persist upon targeting a player
     */
    @SerializedName("set_persistent")
    @Expose
    var setPersistent: Boolean? = null
}
