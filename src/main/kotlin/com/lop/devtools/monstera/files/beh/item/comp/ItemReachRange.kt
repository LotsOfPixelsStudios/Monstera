package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

/**
 * distance in blocks along the view vector
 */
class ItemReachRange : MonsteraRawFile() {
    @SerializedName("min")
    @Expose
    var min: Number? = null

    @SerializedName("max")
    @Expose
    var max: Number? = null
}
