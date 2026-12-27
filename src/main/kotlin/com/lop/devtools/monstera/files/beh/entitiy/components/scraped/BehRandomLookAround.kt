package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehRandomLookAround : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("look_distance")
    @Expose
    var lookDistance: Number? = null

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("look_time")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var lookTimeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * The range of time in seconds the mob will stay looking in a random direction before looking
     * elsewhere
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun lookTime(value: ValueRange.() -> Unit) {
        lookTimeData = (lookTimeData ?: ValueRange()).apply(value)
    }

    /**
     * The rightmost angle a mob can look at on the horizontal plane with respect to its initial facing
     * direction.
     */
    @SerializedName("max_angle_of_view_horizontal")
    @Expose
    var maxAngleOfViewHorizontal: Number? = null

    /**
     * The leftmost angle a mob can look at on the horizontal plane with respect to its initial facing
     * direction.
     */
    @SerializedName("min_angle_of_view_horizontal")
    @Expose
    var minAngleOfViewHorizontal: Number? = null

    /**
     * The probability of randomly looking around.
     */
    @SerializedName("probability")
    @Expose
    var probability: Number? = null
}
