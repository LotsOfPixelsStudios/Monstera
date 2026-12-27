package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter

class DestructibleByMining {
    /**
     * only valid for format versions before 1.26.70, use [baseTimeToDestroy] for newer versions
     */
    @SerializedName("seconds_to_destroy")
    @Expose
    var secondsToDestroy: Number? = null

    /**
     * time it takes to mine the block with base equipment, format version 1.26.70 and later
     */
    @SerializedName("base_time_to_destroy")
    @Expose
    var baseTimeToDestroy: Number? = null

    @SerializedName("item_specific_speeds")
    @Expose
    var itemSpecificSpeeds: MutableList<ItemSpeed>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * itemSpeed("minecraft:iron_pickaxe", 5)
     * ```
     */
    fun itemSpeed(item: String, destroySpeed: Number) {
        addItemSpeed(item, destroySpeed)
    }

    /**
     * ```
     * itemSpeedByTags("q.any_tag('minecraft:is_pickaxe')", 5)
     * ```
     */
    fun itemSpeedByTags(tags: String, destroySpeed: Number) {
        addItemSpeed(mapOf("tags" to tags), destroySpeed)
    }

    @OptIn(MonsteraBuildSetter::class)
    private fun addItemSpeed(item: Any, destroySpeed: Number) {
        itemSpecificSpeeds = (itemSpecificSpeeds ?: mutableListOf()).apply {
            add(ItemSpeed(item, destroySpeed))
        }
    }

    class ItemSpeed(
        @SerializedName("item")
        @Expose
        var item: Any,

        @SerializedName("destroy_speed")
        @Expose
        var destroySpeed: Number
    )
}
