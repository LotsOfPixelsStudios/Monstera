package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemDyeable : MonsteraRawFile() {
    @SerializedName("default_color")
    @Expose
    var defaultColorData: Any? = null
        @MonsteraBuildSetter set

    /**
     * @param hex color in the format "#rrggbb"
     */
    @OptIn(MonsteraBuildSetter::class)
    fun defaultColor(hex: String) {
        defaultColorData = hex
    }

    /**
     * color channels from 0 - 255
     */
    @OptIn(MonsteraBuildSetter::class)
    fun defaultColor(red: Int, green: Int, blue: Int) {
        defaultColorData = listOf(red, green, blue)
    }
}
