package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehDragonflaming : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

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
     * Time (in seconds) between each start of the cycle to roar, then breath flame.
     */
    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null

    /**
     * Time (in seconds), after roar, to breath flame.
     */
    @SerializedName("flame_time")
    @Expose
    var flameTime: Number? = null

    /**
     * Number of ground flame-breath attacks to use before flight-takeoff.
     */
    @SerializedName("ground_flame_count")
    @Expose
    var groundFlameCount: Number? = null

    /**
     * Time (in seconds) to roar, before breathing flame.
     */
    @SerializedName("roar_time")
    @Expose
    var roarTime: Number? = null

    @SerializedName("smoke_color")
    @Expose
    var smokeColor: String? = null

    @SerializedName("smoke_radius")
    @Expose
    var smokeRadius: Number? = null

    @SerializedName("smoke_time")
    @Expose
    var smokeTime: Number? = null
}
