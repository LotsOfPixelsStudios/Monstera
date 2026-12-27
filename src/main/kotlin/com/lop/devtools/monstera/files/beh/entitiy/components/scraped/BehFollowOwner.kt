package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class BehFollowOwner : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null

    @SerializedName("start_distance")
    @Expose
    var startDistance: Number? = null

    @SerializedName("stop_distance")
    @Expose
    var stopDistance: Number? = null

    @SerializedName("can_teleport")
    @Expose
    var canTeleport: Boolean? = null

    @SerializedName("ignore_vibration")
    @Expose
    var ignoreVibration: Boolean? = null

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
     * The maximum distance the mob can be from its owner to start following it. Applicable only when
     * "can_teleport" is set to false.
     */
    @SerializedName("max_distance")
    @Expose
    var maxDistance: Number? = null

    /**
     * Defines how far (in blocks) the entity will be from its owner after teleporting. If not specified,
     * it defaults to "stop_distance" + 1, allowing the entity to seamlessly resume navigation.
     */
    @SerializedName("post_teleport_distance")
    @Expose
    var postTeleportDistance: Number? = null
}
