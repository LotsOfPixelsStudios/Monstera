package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class MovementSway : MonsteraRawFile() {
    @SerializedName("sway_amplitude")
    @Expose
    var swayAmplitude: Number? = null

    /**
     * The maximum number in degrees the mob can turn per tick.
     */
    @SerializedName("max_turn")
    @Expose
    var maxTurn: Number? = null

    /**
     * Multiplier for the frequency of the sway movement.
     */
    @SerializedName("sway_frequency")
    @Expose
    var swayFrequency: Number? = null
}
