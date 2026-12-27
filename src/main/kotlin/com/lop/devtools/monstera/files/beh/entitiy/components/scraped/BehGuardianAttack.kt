package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehGuardianAttack : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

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
     * Amount of additional damage dealt from an elder guardian's magic attack.
     */
    @SerializedName("elder_extra_magic_damage")
    @Expose
    var elderExtraMagicDamage: Number? = null

    /**
     * In hard difficulty, amount of additional damage dealt from a guardian's magic attack.
     */
    @SerializedName("hard_mode_extra_magic_damage")
    @Expose
    var hardModeExtraMagicDamage: Number? = null

    /**
     * Amount of damage dealt from a guardian's magic attack. Magic attack damage is added to the
     * guardian's base attack damage.
     */
    @SerializedName("magic_damage")
    @Expose
    var magicDamage: Number? = null

    /**
     * Guardian attack behavior stops if the target is closer than this distance (doesn't apply to elders).
     */
    @SerializedName("min_distance")
    @Expose
    var minDistance: Number? = null

    /**
     * Time (in seconds) to wait after starting an attack before playing the guardian attack sound.
     */
    @SerializedName("sound_delay_time")
    @Expose
    var soundDelayTime: Number? = null

    /**
     * Maximum rotation (in degrees), on the X-axis, this entity can rotate while trying to look at the
     * target.
     */
    @SerializedName("x_max_rotation")
    @Expose
    var xMaxRotation: Number? = null

    /**
     * Maximum rotation (in degrees), on the Y-axis, this entity can rotate its head while trying to look
     * at the target.
     */
    @SerializedName("y_max_head_rotation")
    @Expose
    var yMaxHeadRotation: Number? = null
}
