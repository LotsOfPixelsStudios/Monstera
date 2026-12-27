package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class RailMovement : MonsteraRawFile() {
    /**
     * Maximum speed that this entity will move at when on the rail.
     */
    @SerializedName("max_speed")
    @Expose
    var maxSpeed: Number? = null
}
