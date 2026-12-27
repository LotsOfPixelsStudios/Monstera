package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter

class ItemKineticWeapon : MonsteraRawFile() {
    /**
     * in ticks, time until damage and effects are applied
     */
    @SerializedName("delay")
    @Expose
    var delay: Int? = null

    @SerializedName("reach")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var reachData: ItemReachRange? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun reach(min: Number, max: Number) {
        reachData = ItemReachRange().apply {
            this.min = min
            this.max = max
        }
    }

    @SerializedName("creative_reach")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var creativeReachData: ItemReachRange? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun creativeReach(min: Number, max: Number) {
        creativeReachData = ItemReachRange().apply {
            this.min = min
            this.max = max
        }
    }

    /**
     * added tolerance for detecting entity collisions
     */
    @SerializedName("hitbox_margin")
    @Expose
    var hitboxMargin: Number? = null

    @SerializedName("damage_multiplier")
    @Expose
    var damageMultiplier: Number? = null

    @SerializedName("damage_modifier")
    @Expose
    var damageModifier: Number? = null

    @SerializedName("damage_conditions")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var damageConditionsData: Conditions? = null
        @MonsteraBuildSetter set

    /**
     * if not set, damage is not applied
     */
    @OptIn(MonsteraBuildSetter::class)
    fun damageConditions(data: Conditions.() -> Unit) {
        damageConditionsData = (damageConditionsData ?: Conditions()).apply(data)
    }

    @SerializedName("knockback_conditions")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var knockbackConditionsData: Conditions? = null
        @MonsteraBuildSetter set

    /**
     * if not set, knockback is not applied
     */
    @OptIn(MonsteraBuildSetter::class)
    fun knockbackConditions(data: Conditions.() -> Unit) {
        knockbackConditionsData = (knockbackConditionsData ?: Conditions()).apply(data)
    }

    @SerializedName("dismount_conditions")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var dismountConditionsData: Conditions? = null
        @MonsteraBuildSetter set

    /**
     * if not set, riders can not be dismounted
     */
    @OptIn(MonsteraBuildSetter::class)
    fun dismountConditions(data: Conditions.() -> Unit) {
        dismountConditionsData = (dismountConditionsData ?: Conditions()).apply(data)
    }

    class Conditions : MonsteraRawFile() {
        /**
         * in ticks, negative values apply the effect indefinitely
         */
        @SerializedName("max_duration")
        @Expose
        var maxDuration: Int? = null

        @SerializedName("min_speed")
        @Expose
        var minSpeed: Number? = null

        @SerializedName("min_relative_speed")
        @Expose
        var minRelativeSpeed: Number? = null
    }
}
