package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class PushableByEntity : MonsteraRawFile() {

    @SerializedName("presets")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var presetsData: MutableList<Presets>? = null
        @MonsteraBuildSetter set

    /**
     * Defines how this entity behaves when pushed by another entity. The first preset whose "filter"
     * conditions are met will be applied; if none match, a default configuration is used instead.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun presets(value: Presets.() -> Unit) {
        presetsData = (presetsData ?: mutableListOf()).also { it.add(Presets().apply(value)) }
    }

    class Presets : MonsteraRawFile() {

        @SerializedName("filters")
        @Expose
        var filtersData: BehEntityFilter? = null
            @MonsteraBuildSetter set

        /**
         * Conditions that must be met for this preset to be applied.
         */
        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun filters(value: BehEntityFilter.() -> Unit) {
            filtersData = (filtersData ?: BehEntityFilter()).apply(value)
        }

        /**
         * Multiplier applied to the pushing entity's movement speed to determine kick force. Only used when
         * push_mode is "ball".
         */
        @SerializedName("kick_speed_scale")
        @Expose
        var kickSpeedScale: Number? = null

        /**
         * Maximum horizontal distance between the center of the pushed entity and the collision of the pushing
         * entity for push forces to be applied. Entities further apart than this will not push each other.
         */
        @SerializedName("max_distance")
        @Expose
        var maxDistance: Number? = null

        /**
         * Maximum speed the entity can be pushed back at, regardless of how fast the pushing entity is moving.
         * Only used when push_mode is "ball".
         */
        @SerializedName("max_kick_speed")
        @Expose
        var maxKickSpeed: Number? = null

        /**
         * Minimum horizontal distance between the centers of the two entities for push forces to be applied.
         * Entities closer than this will not push each other.
         */
        @SerializedName("min_distance")
        @Expose
        var minDistance: Number? = null

        /**
         * Minimum speed the the entity will be pushed back at, regardless of how slowly the pushing entity is
         * moving. Only used when push_mode is "ball".
         */
        @SerializedName("min_kick_speed")
        @Expose
        var minKickSpeed: Number? = null

        /**
         * If the "pushed_by_player" sound should be played when the entity is pushed by any other entity
         * (despite the sound name).
         */
        @SerializedName("play_sound")
        @Expose
        var playSound: Boolean? = null

        /**
         * Cooldown in seconds between sounds. A lower number results in more sounds.
         */
        @SerializedName("play_sound_cooldown_in_seconds")
        @Expose
        var playSoundCooldownInSeconds: Number? = null

        /**
         * Minimum change of velocity needed to trigger the push sound. A lower value means higher sensitivity.
         */
        @SerializedName("play_sound_impulse_threshold")
        @Expose
        var playSoundImpulseThreshold: Number? = null

        /**
         * Defines the type of push vector calculation applied to the entity: - "none": The entity cannot be
         * pushed. - "default": Standard push calculations used by most entities. - "legacy_boat": Legacy push
         * calculations historically used by boats. Includes dampened forces and sneak-based cancellation. -
         * "legacy_minecart": Legacy push calculations historically used by minecarts. Includes alignment-based
         * collision handling and velocity averaging.- "ball": Push calculation resulting in a behavior similar
         * to kicking a ball. The entity is propelled in the direction of the pusher’s movement, with force
         * scaled by their speed. One of: none, default, legacy_boat, legacy_minecart, ball
         */
        @SerializedName("push_mode")
        @Expose
        var pushMode: String? = null

        /**
         * Scales how much push force this entity applies to the other entity when colliding. A value of 1.0
         * applies full force, 0.5 applies half.
         */
        @SerializedName("push_scale_other")
        @Expose
        var pushScaleOther: Number? = null

        /**
         * Scales how much this entity pushes itself away when colliding with another entity. A value of 1.0
         * applies full force, 0.5 applies half.
         */
        @SerializedName("push_scale_self")
        @Expose
        var pushScaleSelf: Number? = null

        /**
         * When true, entities will not push each other unless their collision boxes overlap.
         */
        @SerializedName("require_collision_overlap")
        @Expose
        var requireCollisionOverlap: Boolean? = null

        /**
         * Multiplier applied to the push strength. Higher values result in stronger pushes.
         */
        @SerializedName("strength_multiplier")
        @Expose
        var strengthMultiplier: Number? = null

        /**
         * Multiplier for the upward force applied when the entity is pushed while on the ground. A value of 0
         * keeps the entity flat. Only used when push_mode is "ball".
         */
        @SerializedName("vertical_kick_multiplier")
        @Expose
        var verticalKickMultiplier: Number? = null
    }
}
