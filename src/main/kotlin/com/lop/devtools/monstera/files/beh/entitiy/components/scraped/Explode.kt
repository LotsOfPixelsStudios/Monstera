package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class Explode : MonsteraRawFile() {
    @SerializedName("fuse_length")
    @Expose
    var fuseLength: Number? = null
        
    @SerializedName("fuse_lit")
    @Expose
    var fuseLit: Boolean? = null
        
    @SerializedName("power")
    @Expose
    var power: Number? = null
        
    @SerializedName("causes_fire")
    @Expose
    var causesFire: Boolean? = null
        
    @SerializedName("destroy_affected_by_griefing")
    @Expose
    var destroyAffectedByGriefing: Boolean? = null
        
    @SerializedName("fire_affected_by_griefing")
    @Expose
    var fireAffectedByGriefing: Boolean? = null
        
    @SerializedName("max_resistance")
    @Expose
    var maxResistance: Number? = null

    @SerializedName("allow_underwater")
    @Expose
    var allowUnderwater: Boolean? = null

    @SerializedName("breaks_blocks")
    @Expose
    var breaksBlocks: Boolean? = null

    @SerializedName("damage_scaling")
    @Expose
    var damageScaling: Number? = null

    @SerializedName("knockback_scaling")
    @Expose
    var knockbackScaling: Number? = null

    @SerializedName("negates_fall_damage")
    @Expose
    var negatesFallDamage: Boolean? = null

    @SerializedName("particle_effect")
    @Expose
    var particleEffect: String? = null

    @SerializedName("sound_effect")
    @Expose
    var soundEffect: String? = null

    @SerializedName("toggles_blocks")
    @Expose
    var togglesBlocks: Boolean? = null
}
