package com.lop.devtools.monstera.files.beh.entitiy.data

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ValueRange : MonsteraRawFile() {
    @SerializedName("min")
    @Expose
    var min: Number? = null

    @SerializedName("max")
    @Expose
    var max: Number? = null
}
