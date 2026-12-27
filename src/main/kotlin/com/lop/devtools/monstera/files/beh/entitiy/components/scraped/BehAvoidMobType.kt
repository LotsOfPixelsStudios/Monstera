package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.BehEntityTypes
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehAvoidMobType : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("entity_types")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var entityTypesData: MutableList<BehEntityTypes>? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * entityTypes {
     *     maxDist = 10
     *     walkSpeedMultiplier = 0.8
     *     sprintSpeedMultiplier = 1.33
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun entityTypes(value: BehEntityTypes.() -> Unit) {
        entityTypesData = (entityTypesData ?: mutableListOf()).also { it.add(BehEntityTypes().apply(value)) }
    }

    @SerializedName("probability_per_strength")
    @Expose
    var probabilityPerStrength: Number? = null
        
    @SerializedName("remove_target")
    @Expose
    var removeTarget: Boolean? = null
        
    @SerializedName("avoid_mob_sound")
    @Expose
    var avoidMobSound: String? = null
        
    @SerializedName("sound_interval")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var soundIntervalData: SoundInterval? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * soundInterval {
     *     rangeMin = 2.0
     *     rangeMax = 5.0
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun soundInterval(value: SoundInterval.() -> Unit) {
        soundIntervalData = (soundIntervalData ?: SoundInterval()).apply(value)
    }

    @SerializedName("max_dist")
    @Expose
    var maxDist: Number? = null
        

    @SerializedName("max_flee")
    @Expose
    var maxFlee: Number? = null
        

    @SerializedName("ignore_visibility")
    @Expose
    var ignoreVisibility: Boolean? = null
        

    @SerializedName("on_escape_event")
    @Expose
    var onEscapeEventData: OnEscapeEvent? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onEscapeEvent {
     *     event = become_calm_event
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onEscapeEvent(value: OnEscapeEvent.() -> Unit) {
        onEscapeEventData = (onEscapeEventData ?: OnEscapeEvent()).apply(value)
    }

    class SoundInterval : MonsteraRawFile() {
        @SerializedName("range_min")
        @Expose
        var rangeMin: Number? = null
            
        @SerializedName("range_max")
        @Expose
        var rangeMax: Number? = null
    }

    class OnEscapeEvent : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null
            
        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    /**
     * The next target position the entity chooses to avoid another entity will be chosen within this XZ
     * Distance.
     */
    @SerializedName("avoid_target_xz")
    @Expose
    var avoidTargetXz: Number? = null

    /**
     * The next target position the entity chooses to avoid another entity will be chosen within this Y
     * Distance.
     */
    @SerializedName("avoid_target_y")
    @Expose
    var avoidTargetY: Number? = null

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
     * Multiplier for speed when following river. 1.0 means keep the regular speed, while higher numbers
     * make the speed faster.
     */
    @SerializedName("river_speed_multiplier")
    @Expose
    var riverSpeedMultiplier: Number? = null

    /**
     * How many blocks within range of its avoid target the entity must be for it to begin sprinting away
     * from the avoid target.
     */
    @SerializedName("sprint_distance")
    @Expose
    var sprintDistance: Number? = null

    /**
     * Multiplier for sprint speed. 1.0 means keep the regular speed, while higher numbers make the sprint
     * speed faster.
     */
    @SerializedName("sprint_speed_multiplier")
    @Expose
    var sprintSpeedMultiplier: Number? = null

    /**
     * Multiplier for walking speed. 1.0 means keep the regular speed, while higher numbers make the
     * walking speed faster.
     */
    @SerializedName("walk_speed_multiplier")
    @Expose
    var walkSpeedMultiplier: Number? = null
}
