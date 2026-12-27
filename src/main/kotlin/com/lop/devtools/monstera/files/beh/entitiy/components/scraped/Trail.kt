package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class Trail : MonsteraRawFile() {
    @SerializedName("block_type")
    @Expose
    var blockType: String? = null
        
    @SerializedName("spawn_filter")
    @Expose
    var spawnFilterData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * spawnFilter {
     *     test = is_temperature_value
     *     operator = <
     *     value = 0.81
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun spawnFilter(value: BehEntityFilter.() -> Unit) {
        spawnFilterData = (spawnFilterData ?: BehEntityFilter()).apply(value)
    }

    /**
     * Maximum horizontal distance from the center at which blocks can be placed.
     */
    @SerializedName("extent")
    @Expose
    var extent: Number? = null

    @SerializedName("offset")
    @Expose
    var offsetData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * Offset from the entity's position used to determine where trail blocks are placed and placement
     * checks are applied, capped at 16 blocks away. X and Z are relative to the entity's orientation and
     * rotate to its nearest cardinal facing; Y is a vertical offset.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun offset(vararg value: Number) {
        offsetData = (offsetData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * When true, trail blocks are only placed on ticks where the bottom of the entity moves into a
     * different block position, or where the entity lands (goes from airborne to grounded). Standing still
     * or moving within the same block does not place blocks. Defaults to false.
     */
    @SerializedName("place_only_on_block_position_change")
    @Expose
    var placeOnlyOnBlockPositionChange: Boolean? = null

    /**
     * Controls the checks applied at each trail block placement position before placing the trail block.
     * 'none' applies no placement checks, 'block' applies block placement conditions, and 'standard'
     * applies standard block placement rules, including clearance from entities that obstruct block
     * placement. One of: none, block, standard
     */
    @SerializedName("placement_checks")
    @Expose
    var placementChecks: String? = null

    @SerializedName("placement_conditions")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var placementConditionsData: MutableList<PlacementConditions>? = null
        @MonsteraBuildSetter set

    /**
     * Conditions that must all be satisfied relative to the trail block placement position. Block types
     * within one condition are alternatives. When omitted, defaults to [{ "y_offset": 0, "block_types":
     * ["minecraft:air"] }].
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun placementConditions(value: PlacementConditions.() -> Unit) {
        placementConditionsData = (placementConditionsData ?: mutableListOf()).also { it.add(PlacementConditions().apply(value)) }
    }

    @SerializedName("placement_filter")
    @Expose
    var placementFilterData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * One or more conditions that must be met in order to cause the chosen block type to be placed.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun placementFilter(value: BehEntityFilter.() -> Unit) {
        placementFilterData = (placementFilterData ?: BehEntityFilter()).apply(value)
    }

    /**
     * Controls the horizontal placement pattern. 'corners' places four corner blocks, 'square' fills a
     * square, and 'circle' fills a circular disk. Defaults to 'corners'. One of: corners, square, circle
     */
    @SerializedName("shape")
    @Expose
    var shape: String? = null

    class PlacementConditions : MonsteraRawFile() {

        @SerializedName("block_types")
        @Expose
        var blockTypesData: MutableList<Any>? = null
            @MonsteraBuildSetter set

        /**
         * Block types that satisfy this condition at its vertical offset from the placement position.
         */
        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun blockTypes(vararg value: Any) {
            blockTypesData = (blockTypesData ?: mutableListOf()).also { it.addAll(value.toList()) }
        }

        /**
         * Vertical offset from the trail block placement position. Defaults to 0.
         */
        @SerializedName("y_offset")
        @Expose
        var yOffset: Number? = null
    }
}
