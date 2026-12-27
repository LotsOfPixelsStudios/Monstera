package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class EntitySensor : MonsteraRawFile() {
    @SerializedName("sensor_range")
    @Expose
    var sensorRange: Number? = null
        
    @SerializedName("relative_range")
    @Expose
    var relativeRange: Boolean? = null
        
    @SerializedName("event_filters")
    @Expose
    var eventFiltersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * eventFilters {
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun eventFilters(value: BehEntityFilter.() -> Unit) {
        eventFiltersData = (eventFiltersData ?: BehEntityFilter()).apply(value)
    }

    @SerializedName("event")
    @Expose
    var event: String? = null
        
    @SerializedName("minimum_count")
    @Expose
    var minimumCount: Number? = null
        
    @SerializedName("require_all")
    @Expose
    var requireAll: Boolean? = null

    @SerializedName("find_players_only")
    @Expose
    var findPlayersOnly: Boolean? = null

    @SerializedName("subsensors")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var subsensorsData: MutableList<Subsensors>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun subsensors(value: Subsensors.() -> Unit) {
        subsensorsData = (subsensorsData ?: mutableListOf()).also { it.add(Subsensors().apply(value)) }
    }

    class Subsensors : MonsteraRawFile() {

        @SerializedName("cooldown")
        @Expose
        var cooldown: Number? = null

        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("event_filters")
        @Expose
        var eventFiltersData: BehEntityFilter? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun eventFilters(value: BehEntityFilter.() -> Unit) {
            eventFiltersData = (eventFiltersData ?: BehEntityFilter()).apply(value)
        }

        @SerializedName("maximum_count")
        @Expose
        var maximumCount: Number? = null

        @SerializedName("minimum_count")
        @Expose
        var minimumCount: Number? = null

        @SerializedName("range")
        @Expose
        var rangeData: MutableList<Number>? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun range(vararg value: Number) {
            rangeData = (rangeData ?: mutableListOf()).also { it.addAll(value.toList()) }
        }

        @SerializedName("require_all")
        @Expose
        var requireAll: Boolean? = null

        @SerializedName("y_offset")
        @Expose
        var yOffset: Number? = null
    }
}
