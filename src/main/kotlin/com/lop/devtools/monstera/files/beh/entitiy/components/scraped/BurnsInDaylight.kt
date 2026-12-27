package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BurnsInDaylight : MonsteraRawFile() {
    /**
     * One of: slot.weapon.mainhand, slot.weapon.offhand, slot.armor.head, slot.armor.chest,
     * slot.armor.legs, slot.armor.feet, slot.armor.body
     */
    @SerializedName("protection_slot")
    @Expose
    var protectionSlot: String? = null
}
