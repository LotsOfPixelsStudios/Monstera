package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class Teleport : MonsteraRawFile() {
    @SerializedName("random_teleports")
    @Expose
    var randomTeleports: Boolean? = null
        
    @SerializedName("max_random_teleport_time")
    @Expose
    var maxRandomTeleportTime: Number? = null
        
    @SerializedName("random_teleport_cube")
    @Expose
    var randomTeleportCubeData: MutableList<Number>? = null
        
    fun randomTeleportCube(vararg value: Number) {
        randomTeleportCubeData = (randomTeleportCubeData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("target_distance")
    @Expose
    var targetDistance: Number? = null
        
    @SerializedName("target_teleport_chance")
    @Expose
    var targetTeleportChance: Number? = null
        
    @SerializedName("light_teleport_chance")
    @Expose
    var lightTeleportChance: Number? = null

    /**
     * If set to true, the entity can teleport into blocks that contain liquids, such as water.
     */
    @SerializedName("can_teleport_into_liquid")
    @Expose
    var canTeleportIntoLiquid: Boolean? = null

    /**
     * Modifies the chance that the entity will teleport if the entity is in darkness.
     */
    @SerializedName("dark_teleport_chance")
    @Expose
    var darkTeleportChance: Number? = null

    /**
     * Minimum amount of time in seconds between random teleports.
     */
    @SerializedName("min_random_teleport_time")
    @Expose
    var minRandomTeleportTime: Number? = null

    /**
     * The level sound event which is played after a successful teleportation. Entities without a sound
     * bound to this event play the default teleport sound.
     */
    @SerializedName("on_teleport_sound")
    @Expose
    var onTeleportSound: String? = null

    /**
     * Conditions that determine which projectiles cause the entity to attempt to teleport. If omitted, all
     * projectiles cause a teleport attempt.
     */
    @SerializedName("projectile_filter")
    @Expose
    var projectileFilter: Any? = null

    @SerializedName("target_teleport_distance")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var targetTeleportDistanceData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * The minimum and maximum distance the entity can teleport toward the target. Negative values teleport
     * away from the target. Values need to be between -32 and 32.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun targetTeleportDistance(value: ValueRange.() -> Unit) {
        targetTeleportDistanceData = (targetTeleportDistanceData ?: ValueRange()).apply(value)
    }

    @SerializedName("target_teleport_offset")
    @Expose
    var targetTeleportOffsetData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * The maximum random offset, on each axis and in either direction, added to the teleport directional
     * vector. The y offset is rounded down to whole blocks. Values need to be between 0 and 32.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun targetTeleportOffset(vararg value: Number) {
        targetTeleportOffsetData = (targetTeleportOffsetData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * If true, the entity will attempt to teleport away from projectiles about to hit it.
     */
    @SerializedName("teleports_on_projectile_hit")
    @Expose
    var teleportsOnProjectileHit: Boolean? = null
}
