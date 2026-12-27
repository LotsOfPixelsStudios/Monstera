package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter

class Home {
    @SerializedName("restriction_radius")
    @Expose
    var restrictionRadius: Number? = null
        
    @SerializedName("home_block_list")
    @Expose
    var homeBlockListData: MutableList<String>? = null
        
    fun homeBlockList(vararg value: String) {
        homeBlockListData = (homeBlockListData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Defines how the the entity will be restricted to its home position. The possible values are: -
     * "none", which poses no restriction. - "random_movement", which restricts randomized movement to be
     * around the home position. - "all_movement", which restricts any kind of movement to be around the
     * home position. However, entities that somehow got too far away from their home will always be able
     * to move closer to it, if prompted to do so. One of: none, all_movement, random_movement
     */
    @SerializedName("restriction_type")
    @Expose
    var restrictionType: String? = null
}
