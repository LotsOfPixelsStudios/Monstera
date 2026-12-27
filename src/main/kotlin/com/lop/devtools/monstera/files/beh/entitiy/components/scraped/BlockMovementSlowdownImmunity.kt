package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BlockMovementSlowdownImmunity : MonsteraRawFile() {

    @SerializedName("blocks")
    @Expose
    var blocksData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * List of block descriptors whose existing movement slowdown contribution should be ignored. If
     * omitted or empty, no contributions are ignored.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun blocks(vararg value: Any) {
        blocksData = (blocksData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }
}
