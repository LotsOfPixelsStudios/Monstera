package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class Buoyant : MonsteraRawFile() {
    @SerializedName("base_buoyancy")
    @Expose
    var baseBuoyancy: Number? = null
        
    @SerializedName("apply_gravity")
    @Expose
    var applyGravity: Boolean? = null
        
    @SerializedName("simulate_waves")
    @Expose
    var simulateWaves: Boolean? = null
        
    @SerializedName("big_wave_probability")
    @Expose
    var bigWaveProbability: Number? = null
        
    @SerializedName("big_wave_speed")
    @Expose
    var bigWaveSpeed: Number? = null
        
    @SerializedName("liquid_blocks")
    @Expose
    var liquidBlocksData: MutableList<String>? = null
        
    fun liquidBlocks(vararg value: String) {
        liquidBlocksData = (liquidBlocksData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("drag_down_on_buoyancy_removed")
    @Expose
    var dragDownOnBuoyancyRemoved: Number? = null

    /**
     * Whether the entity can move out of a liquid block to a neighboring solid block if pushed against it.
     */
    @SerializedName("can_auto_step_from_liquid")
    @Expose
    var canAutoStepFromLiquid: Boolean? = null

    /**
     * Type of vertical movement applied to the entity: "waves", simulates wave movement based on the
     * entity speed. "bobbing", simulates waves going through. "none", simulates waves going through. One
     * of: none, waves, bobbing
     */
    @SerializedName("movement_type")
    @Expose
    var movementType: String? = null
}
