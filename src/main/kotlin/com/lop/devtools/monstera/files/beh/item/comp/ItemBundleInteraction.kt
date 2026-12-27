package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemBundleInteraction : MonsteraRawFile() {
    /**
     * 1 - 64, default 12
     */
    @SerializedName("num_viewable_slots")
    @Expose
    var numViewableSlots: Int? = null
}
