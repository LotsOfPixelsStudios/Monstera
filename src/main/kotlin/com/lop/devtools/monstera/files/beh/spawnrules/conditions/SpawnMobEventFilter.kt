package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

/**
 * minecraft:mob_event_filter, only spawn if the mob event is enabled
 */
class SpawnMobEventFilter : MonsteraRawFile() {
    @SerializedName("event")
    @Expose
    var event: String? = null
}
