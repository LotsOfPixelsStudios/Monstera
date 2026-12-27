package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemSwingSounds : MonsteraRawFile() {
    /**
     * sound event name
     */
    @SerializedName("attack_miss")
    @Expose
    var attackMiss: String? = null

    /**
     * sound event name
     */
    @SerializedName("attack_hit")
    @Expose
    var attackHit: String? = null

    /**
     * sound event name
     */
    @SerializedName("attack_critical_hit")
    @Expose
    var attackCriticalHit: String? = null
}
