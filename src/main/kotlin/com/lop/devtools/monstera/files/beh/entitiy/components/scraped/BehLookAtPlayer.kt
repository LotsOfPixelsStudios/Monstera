package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehLookAtPlayer : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("target_distance")
    @Expose
    var targetDistance: Number? = null

    @SerializedName("probability")
    @Expose
    var probability: Number? = null

    @SerializedName("look_distance")
    @Expose
    var lookDistance: Number? = null

    @SerializedName("angle_of_view_horizontal")
    @Expose
    var angleOfViewHorizontal: Number? = null

    /**
     * The angle in degrees that the mob can see rotated on the X-axis (up-down).
     */
    @SerializedName("angle_of_view_vertical")
    @Expose
    var angleOfViewVertical: Number? = null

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
     * Time range to look at the nearest entity.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun lookTime(value: ValueRange.() -> Unit) {
        lookTimeData = (lookTimeData ?: ValueRange()).apply(value)
    }
}
