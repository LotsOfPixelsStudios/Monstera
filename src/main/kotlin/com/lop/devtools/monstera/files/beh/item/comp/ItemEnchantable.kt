package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemEnchantable : MonsteraRawFile() {
    @SerializedName("value")
    @Expose
    var value: Number? = null

    @SerializedName("slot")
    @Expose
    var slot: EnchantableSlot? = null
}

enum class EnchantableSlot {
    @SerializedName("armor_feet")
    ARMOR_FEET,
    @SerializedName("armor_torso")
    ARMOR_TORSO,
    @SerializedName("armor_head")
    ARMOR_HEAD,
    @SerializedName("armor_legs")
    ARMOR_LEGS,
    @SerializedName("axe")
    AXE,
    @SerializedName("bow")
    BOW,
    @SerializedName("cosmetic_head")
    COSMETIC_HEAD,
    @SerializedName("crossbow")
    CROSSBOW,
    @SerializedName("elytra")
    ELYTRA,
    @SerializedName("fishing_rod")
    FISHING_ROD,
    @SerializedName("flintsteel")
    FLINTSTEEL,
    @SerializedName("hoe")
    HOE,
    @SerializedName("pickaxe")
    PICKAXE,
    @SerializedName("shears")
    SHEARS,
    @SerializedName("shield")
    SHIELD,
    @SerializedName("shovel")
    SHOVEL,
    @SerializedName("sword")
    SWORD,
    @SerializedName("all")
    ALL,
    @SerializedName("none")
    NONE,
    @SerializedName("spear")
    SPEAR,
    @SerializedName("melee_spear")
    MELEE_SPEAR,
    @SerializedName("carrot_stick")
    CARROT_STICK,
    @SerializedName("g_armor")
    G_ARMOR,
    @SerializedName("g_tool")
    G_TOOL,
    @SerializedName("g_digging")
    G_DIGGING;

    override fun toString(): String {
        return super.toString().lowercase()
    }
}