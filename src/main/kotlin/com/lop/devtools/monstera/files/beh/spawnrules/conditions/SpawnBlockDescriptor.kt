package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

/**
 * object form of a block in a block filter, for example to filter for block states
 */
class SpawnBlockDescriptor : MonsteraRawFile() {
    @SerializedName("name")
    @Expose
    var name: String? = null

    @SerializedName("states")
    @Expose
    var states: Map<String, Any>? = null

    /**
     * molang expression, for example "q.any_tag('dirt')"
     */
    @SerializedName("tags")
    @Expose
    var tags: String? = null
}
