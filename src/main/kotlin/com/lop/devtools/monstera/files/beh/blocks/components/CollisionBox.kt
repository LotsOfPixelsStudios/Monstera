package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class CollisionBox: MonsteraRawFile() {
    @SerializedName("origin")
    @Expose
    var origin: MutableList<Number>? = null

    /**
     * ```
     * origin(-8, 0, -8)
     * ```
     */
    fun origin(x: Number, y: Number, z: Number) {
        origin = mutableListOf(x, y, z)
    }

    @SerializedName("size")
    @Expose
    var size: MutableList<Number>? = null

    /**
     * ```
     * size(16, 16, 16)
     * ```
     */
    fun size(x: Number, y: Number, z: Number) {
        size = mutableListOf(x, y, z)
    }

    /**
     * minimal corner of the box, used with [addCollisionBox][BlockComponents.addCollisionBox] from format version 1.26.70
     */
    @SerializedName("min")
    @Expose
    var min: MutableList<Number>? = null

    /**
     * ```
     * min(0, 0, 0)
     * ```
     */
    fun min(x: Number, y: Number, z: Number) {
        min = mutableListOf(x, y, z)
    }

    /**
     * maximal corner of the box, used with [addCollisionBox][BlockComponents.addCollisionBox] from format version 1.26.70
     */
    @SerializedName("max")
    @Expose
    var max: MutableList<Number>? = null

    /**
     * ```
     * max(16, 16, 16)
     * ```
     */
    fun max(x: Number, y: Number, z: Number) {
        max = mutableListOf(x, y, z)
    }
}
