package com.lop.devtools.monstera.files.beh.blocks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.blocks.components.Face
import com.lop.devtools.monstera.files.beh.blocks.components.PlacementFilter

class BlockTraits : MonsteraRawFile() {
    @SerializedName("minecraft:placement_direction")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var placementDirectionData: PlacementDirectionTrait? = null
        @MonsteraBuildSetter set

    /**
     * adds `minecraft:cardinal_direction`, `minecraft:facing_direction`, `minecraft:corner_and_cardinal_direction`
     * and/or `minecraft:sixteen_way_rotation`
     */
    @OptIn(MonsteraBuildSetter::class)
    fun placementDirection(data: PlacementDirectionTrait.() -> Unit) {
        placementDirectionData = (placementDirectionData ?: PlacementDirectionTrait()).apply(data)
    }

    @SerializedName("minecraft:placement_position")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var placementPositionData: BlockTrait? = null
        @MonsteraBuildSetter set

    /**
     * adds `minecraft:block_face` and/or `minecraft:vertical_half`
     */
    @OptIn(MonsteraBuildSetter::class)
    fun placementPosition(data: BlockTrait.() -> Unit) {
        placementPositionData = (placementPositionData ?: BlockTrait()).apply(data)
    }

    @SerializedName("minecraft:connection")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var connectionData: BlockTrait? = null
        @MonsteraBuildSetter set

    /**
     * adds `minecraft:cardinal_connections`
     */
    @OptIn(MonsteraBuildSetter::class)
    fun connection(data: BlockTrait.() -> Unit) {
        connectionData = (connectionData ?: BlockTrait()).apply(data)
    }

    @SerializedName("minecraft:multi_block")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var multiBlockData: MultiBlockTrait? = null
        @MonsteraBuildSetter set

    /**
     * adds `minecraft:multi_block_part`
     */
    @OptIn(MonsteraBuildSetter::class)
    fun multiBlock(data: MultiBlockTrait.() -> Unit) {
        multiBlockData = (multiBlockData ?: MultiBlockTrait()).apply(data)
    }
}

open class BlockTrait : MonsteraRawFile() {
    @SerializedName("enabled_states")
    @Expose
    var enabledStatesData: MutableList<String>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * enabledStates("minecraft:vertical_half", "minecraft:block_face")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun enabledStates(vararg state: String) {
        enabledStatesData = (enabledStatesData ?: mutableListOf()).apply { addAll(state) }
    }
}

class PlacementDirectionTrait : BlockTrait() {
    /**
     * 0, 90, 180 or 270
     */
    @SerializedName("y_rotation_offset")
    @Expose
    var yRotationOffset: Number? = null

    /**
     * only used with `minecraft:corner_and_cardinal_direction`
     */
    @SerializedName("blocks_to_corner_with")
    @Expose
    var blocksToCornerWithData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun blocksToCornerWith(vararg blockIdentifier: String) {
        blocksToCornerWithData = (blocksToCornerWithData ?: mutableListOf()).apply { addAll(blockIdentifier) }
    }

    /**
     * ```
     * blocksToCornerWith {
     *     tags("q.any_tag('stone')")
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun blocksToCornerWith(data: PlacementFilter.TagFilter.() -> Unit) {
        blocksToCornerWithData = (blocksToCornerWithData ?: mutableListOf()).apply {
            add(PlacementFilter.TagFilter().apply(data))
        }
    }
}

class MultiBlockTrait : BlockTrait() {
    /**
     * direction the parts are placed in, [Face.SIDE] is not allowed
     */
    @SerializedName("direction")
    @Expose
    var direction: Face? = null

    /**
     * amount of parts, 2 to 4
     */
    @SerializedName("parts")
    @Expose
    var parts: Int? = null
}
