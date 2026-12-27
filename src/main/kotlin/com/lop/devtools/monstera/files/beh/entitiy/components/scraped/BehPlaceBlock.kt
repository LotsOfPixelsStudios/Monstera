package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class BehPlaceBlock : MonsteraRawFile() {

    /**
     * If true, whether the goal is affected by the mob griefing game rule.
     */
    @SerializedName("affected_by_griefing_rule")
    @Expose
    var affectedByGriefingRule: Boolean? = null

    @SerializedName("can_place")
    @Expose
    var canPlaceData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * Filters for if the entity should try to place its block. Self and Target are set.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun canPlace(value: BehEntityFilter.() -> Unit) {
        canPlaceData = (canPlaceData ?: BehEntityFilter()).apply(value)
    }

    /**
     * Chance each tick for the entity to try and place a block.
     */
    @SerializedName("chance")
    @Expose
    var chance: Number? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("on_place")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onPlaceData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Trigger ran if the entity does place its block. Self, Target, and Block are set.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onPlace(value: EventTrigger.() -> Unit) {
        onPlaceData = (onPlaceData ?: EventTrigger()).apply(value)
    }

    @SerializedName("placeable_carried_blocks")
    @Expose
    var placeableCarriedBlocksData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * Block descriptors for which blocks are valid to be placed from the entity's carried item, if empty
     * all blocks are valid.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun placeableCarriedBlocks(vararg value: Any) {
        placeableCarriedBlocksData = (placeableCarriedBlocksData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("randomly_placeable_blocks")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var randomlyPlaceableBlocksData: MutableList<RandomlyPlaceableBlocks>? = null
        @MonsteraBuildSetter set

    /**
     * Weighted block descriptors for which blocks should be randomly placed, if empty the entity will try
     * to place its carried block from placeable_carried_blocks.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun randomlyPlaceableBlocks(value: RandomlyPlaceableBlocks.() -> Unit) {
        randomlyPlaceableBlocksData = (randomlyPlaceableBlocksData ?: mutableListOf()).also { it.add(RandomlyPlaceableBlocks().apply(value)) }
    }

    @SerializedName("xz_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var xzRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * XZ range from which the entity will try and place blocks in.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun xzRange(value: ValueRange.() -> Unit) {
        xzRangeData = (xzRangeData ?: ValueRange()).apply(value)
    }

    @SerializedName("y_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var yRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Y range from which the entity will try and place blocks in.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun yRange(value: ValueRange.() -> Unit) {
        yRangeData = (yRangeData ?: ValueRange()).apply(value)
    }

    class RandomlyPlaceableBlocks : MonsteraRawFile() {

        /**
         * Block descriptor for this entry. Either the name or a descriptor object.
         */
        @SerializedName("block")
        @Expose
        var block: Any? = null

        @SerializedName("filter")
        @Expose
        var filterData: BehEntityFilter? = null
            @MonsteraBuildSetter set

        /**
         * Filter for if this entry should be randomly selected from. Self, Target, and Block are set.
         */
        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun filter(value: BehEntityFilter.() -> Unit) {
            filterData = (filterData ?: BehEntityFilter()).apply(value)
        }

        /**
         * Weight for this entry.
         */
        @SerializedName("weight")
        @Expose
        var weight: Number? = null
    }
}
