package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter

class CanHaveEquipment : MonsteraRawFile() {
    @SerializedName("minecraft:equipment")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var equipmentData: Equipment? = null

    fun equipment(value: Equipment.() -> Unit) {
        equipmentData = (equipmentData ?: Equipment()).apply(value)
    }
}
