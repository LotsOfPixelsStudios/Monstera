package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

/**
 * minecraft:spawn_event, the event that is run on the spawned entity
 */
class SpawnEvent : MonsteraRawFile() {
    @SerializedName("event")
    @Expose
    var event: String? = null
}
