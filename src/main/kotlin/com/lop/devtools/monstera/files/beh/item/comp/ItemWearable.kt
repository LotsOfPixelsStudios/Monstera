package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemWearable : MonsteraRawFile() {
    @SerializedName("dispensable")
    @Expose
    var dispensable: Boolean? = null

    @SerializedName("slot")
    @Expose
    var slot: Slot? = null

    @SerializedName("protection")
    @Expose
    var protection: Int? = null

    /**
     * hides the player on locator maps and the locator bar while worn
     */
    @SerializedName("hides_player_location")
    @Expose
    var hidesPlayerLocation: Boolean? = null

    enum class Slot(private val s: String) {
        @SerializedName("slot.weapon.mainhand")
        MAIN_HAND("slot.weapon.mainhand"),

        @SerializedName("slot.weapon.offhand")
        OFF_HAND("slot.weapon.offhand"),

        @SerializedName("slot.armor.head")
        ARMOR_HEAD("slot.armor.head"),

        @SerializedName("slot.armor.chest")
        ARMOR_CHEST("slot.armor.chest"),

        @SerializedName("slot.armor.legs")
        ARMOR_LEGS("slot.armor.legs"),

        @SerializedName("slot.armor.feet")
        ARMOR_FEET("slot.armor.feet"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.hotbar")
        HOT_BAR("slot.hotbar"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.inventory")
        INVENTORY("slot.inventory"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.enderchest")
        ENDER_CHEST("slot.enderchest"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.saddle")
        SADDLE("slot.saddle"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.armor")
        ARMOR("slot.armor"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.chest")
        CHEST("slot.chest"),

        @Deprecated("Not accepted by minecraft:wearable anymore")
        @SerializedName("slot.equippable")
        EQUIPPABLE("slot.equippable"),

        @SerializedName("slot.armor.body")
        ARMOR_BODY("slot.armor.body");

        override fun toString(): String {
            return s
        }
    }
}