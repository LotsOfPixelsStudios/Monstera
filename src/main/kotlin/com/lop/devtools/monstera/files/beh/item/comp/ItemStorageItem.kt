package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemStorageItem : MonsteraRawFile() {
    /**
     * maximum 64, default 64
     */
    @SerializedName("max_slots")
    @Expose
    var maxSlots: Int? = null

    @SerializedName("allow_nested_storage_items")
    @Expose
    var allowNestedStorageItems: Boolean? = null

    @SerializedName("allowed_items")
    @Expose
    var allowedItemsData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * items exclusively allowed, if empty all items are allowed
     */
    @Suppress("UNCHECKED_CAST")
    var allowedItems: MutableList<String>?
        get() = allowedItemsData as MutableList<String>?
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            allowedItemsData = value as MutableList<Any>?
        }

    /**
     * adds an entry matching by tags, can be called multiple times
     *
     * ```
     * allowedItemsTags(Query.anyTag("stone", "metal"))
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun allowedItemsTags(query: String) {
        allowedItemsData = (allowedItemsData?.toMutableList() ?: mutableListOf()).apply {
            add(ItemDigger.Block().apply { tags = query })
        }
    }

    @SerializedName("banned_items")
    @Expose
    var bannedItemsData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * items which are not allowed
     */
    @Suppress("UNCHECKED_CAST")
    var bannedItems: MutableList<String>?
        get() = bannedItemsData as MutableList<String>?
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            bannedItemsData = value as MutableList<Any>?
        }

    /**
     * adds an entry matching by tags, can be called multiple times
     *
     * ```
     * bannedItemsTags(Query.anyTag("stone", "metal"))
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun bannedItemsTags(query: String) {
        bannedItemsData = (bannedItemsData?.toMutableList() ?: mutableListOf()).apply {
            add(ItemDigger.Block().apply { tags = query })
        }
    }
}
