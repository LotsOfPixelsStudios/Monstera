package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class BehPlay : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
        
    @SerializedName("friend_types")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var friendTypesData: MutableList<FriendTypes>? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * friendTypes {
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun friendTypes(value: FriendTypes.() -> Unit) {
        friendTypesData = (friendTypesData ?: mutableListOf()).also { it.add(FriendTypes().apply(value)) }
    }

    class FriendTypes : MonsteraRawFile() {
        @SerializedName("filters")
        @Expose
        var filtersData: BehEntityFilter? = null
            @MonsteraBuildSetter set

        /**
         * com.lop.devtools.monstera.files.beh.entitiy.components.scraped.Filters allow data objects to specify test criteria which allows their use.
         * ```
         * filters {
         * }
         *```
         */
        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun filters(value: BehEntityFilter.() -> Unit) {
            filtersData = (filtersData ?: BehEntityFilter()).apply(value)
        }
    }

    /**
     * Percent chance that the mob will start this goal, from 0 to 1.
     */
    @SerializedName("chance_to_start")
    @Expose
    var chanceToStart: Number? = null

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
     * The distance (in blocks) that the mob tries to be in range of the friend it's following.
     */
    @SerializedName("follow_distance")
    @Expose
    var followDistance: Number? = null

    @SerializedName("friend_search_area")
    @Expose
    var friendSearchAreaData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * The dimensions of the AABB used to search for a potential friend to play with.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun friendSearchArea(vararg value: Number) {
        friendSearchAreaData = (friendSearchAreaData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * The max amount of seconds that the mob will play for before exiting the Goal.
     */
    @SerializedName("max_play_duration_seconds")
    @Expose
    var maxPlayDurationSeconds: Number? = null

    /**
     * The height (in blocks) that the mob will search within to find a random position position to move
     * to. Must be at least 1.
     */
    @SerializedName("random_pos_search_height")
    @Expose
    var randomPosSearchHeight: Number? = null

    /**
     * The distance (in blocks) on ground that the mob will search within to find a random position to move
     * to. Must be at least 1.
     */
    @SerializedName("random_pos_search_range")
    @Expose
    var randomPosSearchRange: Number? = null
}
