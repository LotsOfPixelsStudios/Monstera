package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehSwimUpForBreath : MonsteraRawFile() {

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * The material the mob is traveling in. An air block will only be considered valid to move to with a
     * block of this material below it. Options are: "water", "lava", or "any".
     */
    @SerializedName("material_type")
    @Expose
    var materialType: String? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * The height (in blocks) above the mob's current position that it will search for a valid air block to
     * move to. If a valid block cannot be found, the mob will move to the position this many blocks above
     * it.
     */
    @SerializedName("search_height")
    @Expose
    var searchHeight: Number? = null

    /**
     * The radius (in blocks) around the mob's current position that it will search for a valid air block
     * to move to.
     */
    @SerializedName("search_radius")
    @Expose
    var searchRadius: Number? = null

    /**
     * Movement speed multiplier of the mob when using this Goal.
     */
    @SerializedName("speed_mod")
    @Expose
    var speedMod: Number? = null
}
