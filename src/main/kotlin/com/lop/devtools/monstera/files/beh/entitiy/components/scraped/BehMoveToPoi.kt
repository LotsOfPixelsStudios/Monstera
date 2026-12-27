package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehMoveToPoi : MonsteraRawFile() {

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Tells the goal what POI type it should be looking for One of: bed, meeting_area, jobsite
     */
    @SerializedName("poi_type")
    @Expose
    var poiType: String? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * Movement speed multiplier of the mob when using this goal.
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
}
