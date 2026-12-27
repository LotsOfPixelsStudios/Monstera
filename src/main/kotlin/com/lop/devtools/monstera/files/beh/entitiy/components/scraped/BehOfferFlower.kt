package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class BehOfferFlower : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null
        
    @SerializedName("filters")
    @Expose
    var filtersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * com.lop.devtools.monstera.files.beh.entitiy.components.scraped.com.lop.devtools.monstera.files.beh.entitiy.components.scraped.com.lop.devtools.monstera.files.beh.entitiy.components.scraped.com.lop.devtools.monstera.files.beh.entitiy.components.scraped.Filters allow data objects to specify test criteria which allows their use.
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

    /**
     * Percent chance that the mob will start this goal from 0.0 to 1.0 (where 1.0 = 100%).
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
     * Maximum rotation (in degrees), on the Y-axis, this entity can rotate its head while trying to look
     * at the target.
     */
    @SerializedName("max_head_rotation_y")
    @Expose
    var maxHeadRotationY: Number? = null

    /**
     * The max amount of time (in seconds) that the mob will offer the flower for before exiting the Goal.
     */
    @SerializedName("max_offer_flower_duration")
    @Expose
    var maxOfferFlowerDuration: Number? = null

    /**
     * Maximum rotation (in degrees), on the X-axis, this entity can rotate while trying to look at the
     * target.
     */
    @SerializedName("max_rotation_x")
    @Expose
    var maxRotationX: Number? = null

    @SerializedName("search_area")
    @Expose
    var searchAreaData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * The dimensions of the AABB used to search for a potential mob to offer flower to.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun searchArea(vararg value: Number) {
        searchAreaData = (searchAreaData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }
}
