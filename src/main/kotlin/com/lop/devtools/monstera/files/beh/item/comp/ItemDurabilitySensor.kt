package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemDurabilitySensor : MonsteraRawFile() {
    @SerializedName("durability_thresholds")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var durabilityThresholdsData: MutableList<DurabilityThreshold>? = null
        @MonsteraBuildSetter set

    /**
     * adds a threshold, can be called multiple times
     *
     * ```
     * durabilityThreshold {
     *     durability = 5
     *     soundEvent = "random.break"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun durabilityThreshold(data: DurabilityThreshold.() -> Unit) {
        durabilityThresholdsData = (durabilityThresholdsData ?: mutableListOf()).apply {
            add(DurabilityThreshold().apply(data))
        }
    }

    class DurabilityThreshold : MonsteraRawFile() {
        /**
         * effects are emitted when the item durability is less than or equal to this value
         */
        @SerializedName("durability")
        @Expose
        var durability: Int? = null

        @SerializedName("particle_type")
        @Expose
        var particleType: String? = null

        @SerializedName("sound_event")
        @Expose
        var soundEvent: String? = null
    }
}
