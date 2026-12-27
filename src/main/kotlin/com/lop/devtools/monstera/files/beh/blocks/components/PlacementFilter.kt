package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.files.MonsteraRawFile

class PlacementFilter : MonsteraRawFile() {
    @SerializedName("conditions")
    @Expose
    var conditionsData: MutableList<Condition>? = null
        @MonsteraBuildSetter set

    /**
     * add a condition for the placement of the block
     *
     * ```
     * condition {
     *     allowedFaces(Face.UP, Face.DOWN)
     *     blockFilter { }
     *     blockFilter("minecraft:dirt")
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun condition(data: Condition.() -> Unit) {
        conditionsData = (conditionsData ?: mutableListOf()).apply {
            add(Condition().apply(data))
        }
    }

    open class Condition {
        @SerializedName("allowed_faces")
        @Expose
        var allowedFacesData: MutableList<Face>? = null
        
        fun allowedFaces(vararg face: Face) {
            allowedFacesData = (allowedFacesData ?: mutableListOf()).apply {
                addAll(face)
            }
        }

        @SerializedName("block_filter")
        @Expose
        var blockFilterData: MutableList<Any>? = null
            @MonsteraBuildSetter set
        
        /**
         * ```
         * blockFilter {
         *     tags(Query.anyTag("stone", "monstera"))
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun blockFilter(tag: TagFilter.() -> Unit) {
            blockFilterData = (blockFilterData ?: mutableListOf()).apply {
                add(TagFilter().apply(tag))
            }
        }
        
        @OptIn(MonsteraBuildSetter::class)
        fun blockFilter(blockIdentifier: String) {
            blockFilterData = (blockFilterData ?: mutableListOf()).apply {
                add(blockIdentifier)
            }
        }
    }
    
    /**
     * block descriptor, filter blocks by name, states or tags
     */
    class TagFilter {
        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("states")
        @Expose
        var statesData: MutableMap<String, Any>? = null
            @MonsteraBuildSetter set

        /**
         * ```
         * state("minecraft:vertical_half", "top")
         * ```
         */
        fun state(name: String, value: String) = putState(name, value)

        fun state(name: String, value: Int) = putState(name, value)

        fun state(name: String, value: Boolean) = putState(name, value)

        @OptIn(MonsteraBuildSetter::class)
        private fun putState(name: String, value: Any) {
            statesData = (statesData ?: mutableMapOf()).apply { put(name, value) }
        }

        @SerializedName("tags")
        @Expose
        var tagsData: String? = null
            @MonsteraBuildSetter set
        
        fun tags(query: Molang) {
            tags(query.data)   
        }
        
        @OptIn(MonsteraBuildSetter::class)
        fun tags(query: String) {
            tagsData = query
        }
    }
}

enum class Face {
    @SerializedName("up")
    UP,
    @SerializedName("down")
    DOWN,
    @SerializedName("north")
    NORTH,
    @SerializedName("east")
    EAST,
    @SerializedName("south")
    SOUTH,
    @SerializedName("west")
    WEST,
    @SerializedName("side")
    SIDE
}