package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehPickupItems : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("max_dist")
    @Expose
    var maxDist: Number? = null

    @SerializedName("search_height")
    @Expose
    var searchHeight: Number? = null

    @SerializedName("goal_radius")
    @Expose
    var goalRadius: Number? = null

    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    @SerializedName("pickup_based_on_chance")
    @Expose
    var pickupBasedOnChance: Boolean? = null

    @SerializedName("can_pickup_any_item")
    @Expose
    var canPickupAnyItem: Boolean? = null

    @SerializedName("can_pickup_to_hand_or_equipment")
    @Expose
    var canPickupToHandOrEquipment: Boolean? = null

    @SerializedName("pickup_same_items_as_in_hand")
    @Expose
    var pickupSameItemsAsInHand: Boolean? = null

    @SerializedName("excluded_items")
    @Expose
    var excludedItemsData: MutableList<String>? = null

    fun excludedItems(vararg value: String) {
        excludedItemsData = (excludedItemsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("cooldown_after_being_attacked")
    @Expose
    var cooldownAfterBeingAttacked: Number? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("on_pickup_item_end")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onPickupItemEndData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Event to run when this mob either finishes or loses interest in picking up an item
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onPickupItemEnd(value: EventTrigger.() -> Unit) {
        onPickupItemEndData = (onPickupItemEndData ?: EventTrigger()).apply(value)
    }

    @SerializedName("on_pickup_item_start")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onPickupItemStartData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Event to run when this mob moves to pick up an item
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onPickupItemStart(value: EventTrigger.() -> Unit) {
        onPickupItemStartData = (onPickupItemStartData ?: EventTrigger()).apply(value)
    }

    /**
     * If true, the mob will not pick up another item if the item's preferred slot matches
     */
    @SerializedName("stop_if_holding_item")
    @Expose
    var stopIfHoldingItem: Boolean? = null

    /**
     * If true, this mob will chase after the target as long as it's a valid target
     */
    @SerializedName("track_target")
    @Expose
    var trackTarget: Boolean? = null
}
