package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemStorageWeightLimit : MonsteraRawFile() {
    /**
     * maximum 64, default 64
     */
    @SerializedName("max_weight_limit")
    @Expose
    var maxWeightLimit: Int? = null
}
