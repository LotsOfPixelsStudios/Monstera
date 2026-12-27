package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class BehTakeBlock : MonsteraRawFile() {

    /**
     * If true, whether the goal is affected by the mob griefing game rule.
     */
    @SerializedName("affected_by_griefing_rule")
    @Expose
    var affectedByGriefingRule: Boolean? = null

    @SerializedName("blocks")
    @Expose
    var blocksData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * Block descriptors for which blocks are valid to be taken by the entity, if empty all blocks are
     * valid.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun blocks(vararg value: Any) {
        blocksData = (blocksData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("can_take")
    @Expose
    var canTakeData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * Filters for if the entity should try to take a block. Self and Target are set.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun canTake(value: BehEntityFilter.() -> Unit) {
        canTakeData = (canTakeData ?: BehEntityFilter()).apply(value)
    }

    /**
     * Chance each tick for the entity to try and take a block.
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

    @SerializedName("on_take")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onTakeData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Trigger ran if the entity does take a block. Self, Target, and Block are set.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onTake(value: EventTrigger.() -> Unit) {
        onTakeData = (onTakeData ?: EventTrigger()).apply(value)
    }

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * If true, whether the entity needs line of sight to the block they are trying to take.
     */
    @SerializedName("requires_line_of_sight")
    @Expose
    var requiresLineOfSight: Boolean? = null

    @SerializedName("xz_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var xzRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * XZ range from which the entity will try and take blocks from.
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
     * Y range from which the entity will try and take blocks from.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun yRange(value: ValueRange.() -> Unit) {
        yRangeData = (yRangeData ?: ValueRange()).apply(value)
    }
}
