package com.lop.devtools.monstera.files.beh.blocks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraMapFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter

class BlockDescription: MonsteraRawFile() {
    @SerializedName("identifier")
    @Expose
    var identifier: String? = null

    @SerializedName("menu_category")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var menuCategory: MenuCategory? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * menuCategory {
     *     category = "construction"
     *     group = "itemGroup.name.concrete"
     *     isHiddenInCommands = false
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun menuCategory(data: MenuCategory.() -> Unit) {
        menuCategory = (menuCategory ?: MenuCategory()).apply(data)
    }

    @SerializedName("states")
    @Expose
    var states: MutableMap<String, List<Any>>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun state(name: String, data: List<Any>) {
        states = (states ?: mutableMapOf()).apply {
            if(containsKey(name)) {
                this[name] = this[name]!!.union(data).toList()
            } else {
                this[name] = data
            }
        }
    }

    @SerializedName("traits")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var traitsData: BlockTraits? = null
        @MonsteraBuildSetter set

    /**
     * add vanilla states and behaviour to the block
     *
     * ```
     * traits {
     *     placementDirection {
     *         enabledStates("minecraft:cardinal_direction")
     *         yRotationOffset = 180
     *     }
     *     placementPosition { enabledStates("minecraft:vertical_half") }
     *     connection { enabledStates("minecraft:cardinal_connections") }
     *     multiBlock {
     *         enabledStates("minecraft:multi_block_part")
     *         direction = Face.UP
     *         parts = 2
     *     }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun traits(data: BlockTraits.() -> Unit) {
        traitsData = (traitsData ?: BlockTraits()).apply(data)
    }

    @SerializedName("permutations")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var permutations: MutableList<Permutation>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun permutation(data: Permutation.() -> Unit) {
        permutations = (permutations ?: mutableListOf()).apply {
            add(Permutation().apply(data))
        }
    }
}