package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemUseModifiers : MonsteraRawFile() {
    @SerializedName("use_duration")
    @Expose
    var useDuration: Number? = null

    @SerializedName("movement_modifier")
    @Expose
    var movementModifier: Number? = null

    /**
     * whether vibrations are emitted when the item starts or stops being used
     */
    @SerializedName("emit_vibrations")
    @Expose
    var emitVibrations: Boolean? = null

    /**
     * sound event played when the item starts being used
     */
    @SerializedName("start_sound")
    @Expose
    var startSound: String? = null

    /**
     * "if_first" (default) or "always"
     */
    @SerializedName("start_using")
    @Expose
    var startUsing: String? = null
}
