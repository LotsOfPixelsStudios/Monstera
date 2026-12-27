package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class MovementGeneric : MonsteraRawFile() {
    /**
     * The maximum number in degrees the mob can turn per tick.
     */
    @SerializedName("max_turn")
    @Expose
    var maxTurn: Number? = null
}
