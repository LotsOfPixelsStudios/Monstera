package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class Addrider : MonsteraRawFile() {

    @SerializedName("entity_type")
    @Expose
    var entityType: String? = null

    @SerializedName("spawn_event")
    @Expose
    var spawnEvent: String? = null

    @SerializedName("riders")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var ridersData: MutableList<Riders>? = null
        @MonsteraBuildSetter set

    /**
     * List of riders to be added to the entity. Can only spawn as many riders as "minecraft:rideable" has
     * "seat_count".
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun riders(value: Riders.() -> Unit) {
        ridersData = (ridersData ?: mutableListOf()).also { it.add(Riders().apply(value)) }
    }

    class Riders : MonsteraRawFile() {

        /**
         * The entity type that will be riding this entity.
         */
        @SerializedName("entity_type")
        @Expose
        var entityType: String? = null

        /**
         * The spawn event that will be used when the riding entity is created.
         */
        @SerializedName("spawn_event")
        @Expose
        var spawnEvent: String? = null
    }
}
