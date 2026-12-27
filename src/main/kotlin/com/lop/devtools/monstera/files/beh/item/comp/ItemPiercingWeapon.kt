package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter

class ItemPiercingWeapon : MonsteraRawFile() {
    @SerializedName("reach")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var reachData: ItemReachRange? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun reach(min: Number, max: Number) {
        reachData = ItemReachRange().apply {
            this.min = min
            this.max = max
        }
    }

    @SerializedName("creative_reach")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var creativeReachData: ItemReachRange? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun creativeReach(min: Number, max: Number) {
        creativeReachData = ItemReachRange().apply {
            this.min = min
            this.max = max
        }
    }

    /**
     * added tolerance for detecting entity collisions
     */
    @SerializedName("hitbox_margin")
    @Expose
    var hitboxMargin: Number? = null
}
