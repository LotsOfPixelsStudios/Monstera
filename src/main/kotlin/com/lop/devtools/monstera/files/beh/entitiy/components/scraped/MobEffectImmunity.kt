package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class MobEffectImmunity : MonsteraRawFile() {

    @SerializedName("mob_effects")
    @Expose
    var mobEffectsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun mobEffects(vararg value: String) {
        mobEffectsData = (mobEffectsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }
}
