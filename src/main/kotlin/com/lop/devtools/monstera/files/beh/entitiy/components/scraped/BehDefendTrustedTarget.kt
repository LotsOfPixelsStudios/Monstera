package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehDefendTrustedTarget : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("within_radius")
    @Expose
    var withinRadius: Number? = null
        
    @SerializedName("must_see")
    @Expose
    var mustSee: Boolean? = null
        
    @SerializedName("aggro_sound")
    @Expose
    var aggroSound: String? = null
        
    @SerializedName("sound_chance")
    @Expose
    var soundChance: Number? = null
        
    @SerializedName("on_defend_start")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onDefendStartData: OnDefendStart? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onDefendStart {
     *     event = minecraft:fox_configure_defending
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onDefendStart(value: OnDefendStart.() -> Unit) {
        onDefendStartData = (onDefendStartData ?: OnDefendStart()).apply(value)
    }

    class OnDefendStart : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    /**
     * Time in seconds between attacks
     */
    @SerializedName("attack_interval")
    @Expose
    var attackInterval: Number? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("entity_types")
    @Expose
    var entityTypesData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * List of entity types that this mob considers valid targets
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun entityTypes(vararg value: Number) {
        entityTypesData = (entityTypesData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Determines the amount of time in seconds that this mob will look for a target before forgetting
     * about it and looking for a new one when the target isn't visible any more
     */
    @SerializedName("must_see_forget_duration")
    @Expose
    var mustSeeForgetDuration: Number? = null
}
