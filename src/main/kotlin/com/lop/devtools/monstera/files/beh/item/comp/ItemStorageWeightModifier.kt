package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemStorageWeightModifier : MonsteraRawFile() {
    /**
     * default 4, 0 means not allowed inside another storage item
     */
    @SerializedName("weight_in_storage_item")
    @Expose
    var weightInStorageItem: Int? = null
}
