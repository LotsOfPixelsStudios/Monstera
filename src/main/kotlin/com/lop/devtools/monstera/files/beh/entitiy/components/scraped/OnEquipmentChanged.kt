package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class OnEquipmentChanged : MonsteraRawFile() {

    @SerializedName("slots")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var slotsData: MutableList<Slots>? = null
        @MonsteraBuildSetter set

    /**
     * A list of slot-specific events to execute when the entity's equipment changes in those slots.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun slots(value: Slots.() -> Unit) {
        slotsData = (slotsData ?: mutableListOf()).also { it.add(Slots().apply(value)) }
    }

    class Slots : MonsteraRawFile() {

        /**
         * Event to execute when the slot is changed to a non-empty item.
         */
        @SerializedName("on_equip")
        @Expose
        var onEquip: String? = null

        /**
         * Event to execute when the slot is changed to an empty item.
         */
        @SerializedName("on_unequip")
        @Expose
        var onUnequip: String? = null

        /**
         * The equipment slot to monitor for changes. One of: slot.weapon.mainhand, slot.weapon.offhand,
         * slot.armor.head, slot.armor.chest, slot.armor.legs, slot.armor.feet, slot.armor.body
         */
        @SerializedName("slot")
        @Expose
        var slot: String? = null
    }
}
