package com.lop.devtools.monstera.files.beh.entitiy.data

import com.google.gson.annotations.SerializedName

enum class Subject {
    @SerializedName("block")
    BLOCK,

    @SerializedName("damager")
    DAMAGER,

    @SerializedName("other")
    OTHER,

    @SerializedName("parent")
    PARENT,

    @SerializedName("player")
    PLAYER,

    @SerializedName("self")
    SELF,

    @SerializedName("target")
    TARGET,

    @SerializedName("baby")
    BABY,

    @SerializedName("holder")
    HOLDER,

    @SerializedName("item")
    ITEM;

    override fun toString(): String {
        return super.toString().lowercase()
    }
}