package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemCompostable : MonsteraRawFile() {
    /**
     * chance to create a composting layer, 1 - 100
     */
    @SerializedName("composting_chance")
    @Expose
    var compostingChance: Int? = null
}
