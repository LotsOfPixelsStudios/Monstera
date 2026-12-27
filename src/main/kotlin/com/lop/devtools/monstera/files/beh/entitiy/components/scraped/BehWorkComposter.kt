package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehWorkComposter : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("active_time")
    @Expose
    var activeTime: Number? = null
        
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
        
    @SerializedName("goal_cooldown")
    @Expose
    var goalCooldown: Number? = null

    @SerializedName("can_work_in_rain")
    @Expose
    var canWorkInRain: Boolean? = null
        
    @SerializedName("work_in_rain_tolerance")
    @Expose
    var workInRainTolerance: Number? = null
        
    @SerializedName("on_arrival")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onArrivalData: OnArrival? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onArrival {
     *     event = minecraft:resupply_trades
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onArrival(value: OnArrival.() -> Unit) {
        onArrivalData = (onArrivalData ?: OnArrival()).apply(value)
    }

    class OnArrival : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null
            
        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    /**
     * The maximum number of times the mob will interact with the composter.
     */
    @SerializedName("block_interaction_max")
    @Expose
    var blockInteractionMax: Number? = null

    /**
     * Determines whether the mob can empty a full composter.
     */
    @SerializedName("can_empty_composter")
    @Expose
    var canEmptyComposter: Boolean? = null

    /**
     * Determines whether the mob can add items to a composter given that it is not full.
     */
    @SerializedName("can_fill_composter")
    @Expose
    var canFillComposter: Boolean? = null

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
     * The maximum number of items which can be added to the composter per block interaction.
     */
    @SerializedName("items_per_use_max")
    @Expose
    var itemsPerUseMax: Number? = null

    /**
     * Limits the amount of each compostable item the mob can use. Any amount held over this number will be
     * composted if possible
     */
    @SerializedName("min_item_count")
    @Expose
    var minItemCount: Number? = null

    /**
     * The maximum interval in which the mob will interact with the composter.
     */
    @SerializedName("use_block_max")
    @Expose
    var useBlockMax: Number? = null

    /**
     * The minimum interval in which the mob will interact with the composter.
     */
    @SerializedName("use_block_min")
    @Expose
    var useBlockMin: Number? = null
}
