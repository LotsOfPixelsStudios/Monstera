@file:OptIn(MonsteraBuildSetter::class)

package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile

open class ItemRepairable : MonsteraRawFile() {
    @SerializedName("on_repaired")
    @Expose
    var onRepaired: String? = null

    @SerializedName("repair_items")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var repairItems: MutableList<RepairItem>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun repairItem(data: RepairItem.() -> Unit) {
        repairItems = (repairItems ?: mutableListOf()).apply { add(RepairItem().apply(data)) }
    }

    open class RepairItem : MonsteraRawFile() {
        @SerializedName("items")
        @Expose
        var itemsData: MutableList<Any>? = null
            @MonsteraBuildSetter set

        @Suppress("UNCHECKED_CAST")
        var items: MutableList<String>?
            get() = itemsData as MutableList<String>?
            @MonsteraBuildSetter set(value) {
                itemsData = value as MutableList<Any>?
            }

        fun items(vararg item: String) {
            itemsData = (itemsData ?: mutableListOf()).apply { addAll(item) }
        }

        /**
         * adds all items matching the tags, can be called multiple times
         *
         * ```
         * itemTags(Query.anyTag("minecraft:planks"))
         * ```
         */
        fun itemTags(query: String) {
            itemsData = (itemsData?.toMutableList() ?: mutableListOf()).apply {
                add(ItemDigger.Block().apply { tags = query })
            }
        }

        @SerializedName("repair_amount")
        @Expose
        var repairAmountData: Any? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun repairAmount(value: Number) {
            repairAmountData = value
        }

        @OptIn(MonsteraBuildSetter::class)
        fun repairAmount(value: Molang) {
            repairAmountData = value.data
        }
    }
}