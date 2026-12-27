package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

/**
 * minecraft:player_in_village_filter
 */
class SpawnPlayerInVillageFilter : MonsteraRawFile() {
    @SerializedName("distance")
    @Expose
    var distance: Int? = null

    @SerializedName("village_border_tolerance")
    @Expose
    var villageBorderTolerance: Int? = null
}
