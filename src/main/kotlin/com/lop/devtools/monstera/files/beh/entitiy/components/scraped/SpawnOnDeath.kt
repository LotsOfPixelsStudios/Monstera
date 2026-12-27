package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class SpawnOnDeath : MonsteraRawFile() {

    @SerializedName("additional_spawn_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var additionalSpawnRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * Additional random range of entities to spawn, defaults to 0, 0 when not set
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun additionalSpawnRange(value: ValueRange.() -> Unit) {
        additionalSpawnRangeData = (additionalSpawnRangeData ?: ValueRange()).apply(value)
    }

    /**
     * What entity to spawn, defaults to owning entity when not set
     */
    @SerializedName("entity_to_spawn")
    @Expose
    var entityToSpawn: String? = null

    @SerializedName("filters")
    @Expose
    var filtersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    /**
     * Conditions that need to be met for the behavior to start.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun filters(value: BehEntityFilter.() -> Unit) {
        filtersData = (filtersData ?: BehEntityFilter()).apply(value)
    }

    /**
     * If true, the entity will inherit the name of the parent entity, defaults to true when not set
     */
    @SerializedName("inherit_parent_name")
    @Expose
    var inheritParentName: Boolean? = null

    /**
     * How many entities to spawn, defaults to 1 when not set
     */
    @SerializedName("spawn_amount")
    @Expose
    var spawnAmount: Number? = null

    /**
     * Spawn method. born, spawned, or summoned, defaults to spawned when not set
     */
    @SerializedName("spawn_method")
    @Expose
    var spawnMethod: String? = null
}
