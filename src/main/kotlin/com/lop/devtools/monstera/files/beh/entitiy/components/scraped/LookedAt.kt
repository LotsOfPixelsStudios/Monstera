package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter

class LookedAt : MonsteraRawFile() {

    @SerializedName("field_of_view")
    @Expose
    var fieldOfView: Number? = null

    @SerializedName("filters")
    @Expose
    var filtersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun filters(value: BehEntityFilter.() -> Unit) {
        filtersData = (filtersData ?: BehEntityFilter()).apply(value)
    }

    @SerializedName("find_players_only")
    @Expose
    var findPlayersOnly: Boolean? = null

    @SerializedName("line_of_sight_obstruction_type")
    @Expose
    var lineOfSightObstructionType: String? = null

    @SerializedName("look_at_locations")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var lookAtLocationsData: MutableList<LookAtLocations>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun lookAtLocations(value: LookAtLocations.() -> Unit) {
        lookAtLocationsData = (lookAtLocationsData ?: mutableListOf()).also { it.add(LookAtLocations().apply(value)) }
    }

    @SerializedName("looked_at_cooldown")
    @Expose
    var lookedAtCooldown: Any? = null

    @SerializedName("looked_at_event")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var lookedAtEventData: LookedAtEvent? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun lookedAtEvent(value: LookedAtEvent.() -> Unit) {
        lookedAtEventData = (lookedAtEventData ?: LookedAtEvent()).apply(value)
    }

    @SerializedName("min_looked_at_duration")
    @Expose
    var minLookedAtDuration: Number? = null

    @SerializedName("not_looked_at_event")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var notLookedAtEventData: NotLookedAtEvent? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun notLookedAtEvent(value: NotLookedAtEvent.() -> Unit) {
        notLookedAtEventData = (notLookedAtEventData ?: NotLookedAtEvent()).apply(value)
    }

    @SerializedName("scale_fov_by_distance")
    @Expose
    var scaleFovByDistance: Boolean? = null

    @SerializedName("search_radius")
    @Expose
    var searchRadius: Number? = null

    @SerializedName("set_target")
    @Expose
    var setTarget: String? = null

    class LookAtLocations : MonsteraRawFile() {

        @SerializedName("location")
        @Expose
        var location: String? = null

        @SerializedName("vertical_offset")
        @Expose
        var verticalOffset: Number? = null
    }

    class LookedAtEvent : MonsteraRawFile() {

        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("filter")
        @Expose
        var filter: String? = null
    }

    class NotLookedAtEvent : MonsteraRawFile() {

        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("filter")
        @Expose
        var filter: String? = null
    }
}
