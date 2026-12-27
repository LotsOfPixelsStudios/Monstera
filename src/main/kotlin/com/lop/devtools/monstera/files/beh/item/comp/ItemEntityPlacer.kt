package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemEntityPlacer : MonsteraRawFile() {
    @SerializedName("entity")
    @Expose
    var entity: String? = null

    @SerializedName("dispense_on")
    @Expose
    var dispenseOnData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * blocks the item can be dispensed on, if empty all blocks are allowed
     */
    @Suppress("UNCHECKED_CAST")
    var dispenseOn: MutableList<String>?
        get() = dispenseOnData as MutableList<String>?
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            dispenseOnData = value as MutableList<Any>?
        }

    /**
     * adds an entry matching by tags, can be called multiple times
     *
     * ```
     * dispenseOnTags(Query.anyTag("stone", "metal"))
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun dispenseOnTags(query: String) {
        dispenseOnData = (dispenseOnData?.toMutableList() ?: mutableListOf()).apply {
            add(ItemDigger.Block().apply { tags = query })
        }
    }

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
}
