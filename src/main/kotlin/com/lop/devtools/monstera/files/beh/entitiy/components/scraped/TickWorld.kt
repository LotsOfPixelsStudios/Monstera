package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class TickWorld : MonsteraRawFile() {

    /**
     * The distance at which the closest player has to be before this entity despawns. This option will be
     * ignored if never_despawn is true.
     */
    @SerializedName("distance_to_players")
    @Expose
    var distanceToPlayers: Number? = null

    /**
     * If true, this entity will not despawn even if players are far away. If false, distance_to_players
     * will be used to determine when to despawn.
     */
    @SerializedName("never_despawn")
    @Expose
    var neverDespawn: Boolean? = null

    /**
     * The area around the entity to tick.
     */
    @SerializedName("radius")
    @Expose
    var radius: Number? = null
}
