package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class ReflectProjectiles : MonsteraRawFile() {

    @SerializedName("azimuth_angle")
    @Expose
    var azimuthAngle: String? = null

    @SerializedName("elevation_angle")
    @Expose
    var elevationAngle: String? = null

    @SerializedName("reflected_projectiles")
    @Expose
    var reflectedProjectilesData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun reflectedProjectiles(vararg value: String) {
        reflectedProjectilesData = (reflectedProjectilesData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("reflection_scale")
    @Expose
    var reflectionScale: String? = null

    @SerializedName("reflection_sound")
    @Expose
    var reflectionSound: String? = null
}
