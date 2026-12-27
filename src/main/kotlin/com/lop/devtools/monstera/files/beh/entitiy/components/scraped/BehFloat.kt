package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehFloat : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("sink_with_passengers")
    @Expose
    var sinkWithPassengers: Boolean? = null

    /**
     * The chance per tick to cause an upward impulse.
     */
    @SerializedName("chance_per_tick_to_float")
    @Expose
    var chancePerTickToFloat: Number? = null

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
     * Time in seconds that a floating vehicles head can be underwater before it causes its passengers to
     * dismount.
     */
    @SerializedName("time_under_water_to_dismount_passengers")
    @Expose
    var timeUnderWaterToDismountPassengers: Number? = null
}
