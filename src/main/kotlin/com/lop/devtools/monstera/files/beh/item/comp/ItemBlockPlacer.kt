package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemBlockPlacer : MonsteraRawFile() {
    @SerializedName("block")
    @Expose
    var block: String? = null

    @SerializedName("use_on")
    @Expose
    var useOnData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * blocks the item can be used on, if empty all blocks are allowed
     */
    @Suppress("UNCHECKED_CAST")
    var useOn: MutableList<String>?
        get() = useOnData as MutableList<String>?
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            useOnData = value as MutableList<Any>?
        }

    /**
     * adds an entry matching by tags, can be called multiple times
     *
     * ```
     * useOnTags(Query.anyTag("stone", "metal"))
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun useOnTags(query: String) {
        useOnData = (useOnData?.toMutableList() ?: mutableListOf()).apply {
            add(ItemDigger.Block().apply { tags = query })
        }
    }

    /**
     * registers this item as the item of the block, the identifiers must match
     */
    @SerializedName("replace_block_item")
    @Expose
    var replaceBlockItem: Boolean? = null

    /**
     * aligns block placement while holding the interact button
     */
    @SerializedName("aligned_placement")
    @Expose
    var alignedPlacement: Boolean? = null
}
