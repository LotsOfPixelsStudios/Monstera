package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

/**
 * minecraft:delay_filter
 */
class SpawnDelayFilter : MonsteraRawFile() {
    @SerializedName("min")
    @Expose
    var min: Int? = null

    @SerializedName("max")
    @Expose
    var max: Int? = null

    @SerializedName("identifier")
    @Expose
    var identifier: String? = null

    /**
     * chance in percent (0..100)
     */
    @SerializedName("spawn_chance")
    @Expose
    var spawnChance: Int? = null
}
