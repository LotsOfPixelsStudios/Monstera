package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.data.EventTrigger
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class BehTakeFlower : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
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
     * Maximum rotation (in degrees), on the Y-axis, this entity can rotate its head while trying to look
     * at the target.
     */
    @SerializedName("max_head_rotation_y")
    @Expose
    var maxHeadRotationY: Number? = null

    /**
     * Maximum rotation (in degrees), on the X-axis, this entity can rotate while trying to look at the
     * target.
     */
    @SerializedName("max_rotation_x")
    @Expose
    var maxRotationX: Number? = null

    /**
     * The maximum amount of time (in seconds) for the mob to randomly wait for before taking the flower.
     */
    @SerializedName("max_wait_time")
    @Expose
    var maxWaitTime: Number? = null

    /**
     * Minimum distance (in blocks) for the entity to be considered having reached its target.
     */
    @SerializedName("min_distance_to_target")
    @Expose
    var minDistanceToTarget: Number? = null

    /**
     * The minimum amount of time (in seconds) for the mob to randomly wait for before taking the flower.
     */
    @SerializedName("min_wait_time")
    @Expose
    var minWaitTime: Number? = null

    @SerializedName("on_take_flower")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onTakeFlowerData: EventTrigger? = null
        @MonsteraBuildSetter set

    /**
     * Event triggered when the entity takes a flower from another entity.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onTakeFlower(value: EventTrigger.() -> Unit) {
        onTakeFlowerData = (onTakeFlowerData ?: EventTrigger()).apply(value)
    }

    @SerializedName("search_area")
    @Expose
    var searchAreaData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * The dimensions of the AABB used to search for a potential mob to take a flower from.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun searchArea(vararg value: Number) {
        searchAreaData = (searchAreaData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * Movement speed multiplier of the mob when using this AI Goal.
     */
    @SerializedName("speed_multiplier")
    @Expose
    var speedMultiplier: Number? = null
}
