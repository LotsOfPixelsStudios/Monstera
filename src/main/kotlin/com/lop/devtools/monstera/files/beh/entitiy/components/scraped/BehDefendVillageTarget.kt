package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.BehEntityTypes
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehDefendVillageTarget : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("must_reach")
    @Expose
    var mustReach: Boolean? = null
        
    @SerializedName("attack_chance")
    @Expose
    var attackChance: Number? = null
        
    @SerializedName("entity_types")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var entityTypesData: BehEntityTypes? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * entityTypes {
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun entityTypes(value: BehEntityTypes.() -> Unit) {
        entityTypesData = (entityTypesData ?: BehEntityTypes()).apply(value)
    }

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
     * Determines if target-validity requires this entity to be in range only, or both in range and in
     * sight.
     */
    @SerializedName("must_see")
    @Expose
    var mustSee: Boolean? = null

    /**
     * Time (in seconds) the target must not be seen by this entity to become invalid. Used only if
     * "must_see" is true.
     */
    @SerializedName("must_see_forget_duration")
    @Expose
    var mustSeeForgetDuration: Number? = null

    /**
     * Time (in seconds) this entity can continue attacking the target after the target is no longer valid.
     */
    @SerializedName("persist_time")
    @Expose
    var persistTime: Number? = null

    /**
     * Maximum distance this entity can be from the target when following it, otherwise the target becomes
     * invalid. This value is only used if the entity doesn't declare "minecraft:follow_range".
     */
    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null
}
