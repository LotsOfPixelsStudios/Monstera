package com.lop.devtools.monstera.files.beh.spawnrules.conditions

import com.google.gson.*
import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import java.lang.reflect.Type

/**
 * A biome filter. Calling multiple tests on the same level (optionally mixed with groups) generates an array,
 * which requires all entries to pass.
 */
@JsonAdapter(SpawnBiomeFilterTypeAdapter::class)
class SpawnBiomeFilter : MonsteraRawFile() {
    /** tests and groups in the order they were added */
    internal val filterEntries = mutableListOf<SpawnBiomeFilter>()

    /** a value which is not a [BiomeTag] */
    internal var customValue: Any? = null

    @OptIn(MonsteraBuildSetter::class)
    fun filterEntry(value: BiomeTag, operator: String = "==") {
        this.operator = operator
        this.value = value
        customValue = null

        filterEntries.add(SpawnBiomeFilter().also {
            it.operator = operator
            it.value = value
        })
    }

    /**
     * test for a biome tag which is not listed in [BiomeTag], for example a custom one
     */
    fun filterEntry(value: String, operator: String = "==") {
        filterTest("has_biome_tag", operator, value)
    }

    /**
     * add any filter test
     *
     * ```
     * filterTest("is_humid", value = true)
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun filterTest(test: String, operator: String? = null, value: Any? = null) {
        this.test = test
        this.operator = operator
        this.value = null
        customValue = value

        filterEntries.add(SpawnBiomeFilter().also {
            it.test = test
            it.operator = operator
            it.customValue = value
        })
    }

    fun isSnowCovered() {
        filterTest("is_snow_covered")
    }

    @OptIn(MonsteraBuildSetter::class)
    fun anyOf(data: SpawnBiomeFilter.() -> Unit) {
        val members = SpawnBiomeFilter().apply(data).filterEntries
        clearTest()

        val group = anyOfData ?: mutableListOf<SpawnBiomeFilter>().also { list ->
            anyOfData = list
            addGroup { it.anyOfData = list }
        }
        group.addAll(members)
    }


    @OptIn(MonsteraBuildSetter::class)
    fun allOf(data: SpawnBiomeFilter.() -> Unit) {
        val members = SpawnBiomeFilter().apply(data).filterEntries
        clearTest()

        val group = allOfData ?: mutableListOf<SpawnBiomeFilter>().also { list ->
            allOfData = list
            addGroup { it.allOfData = list }
        }
        group.addAll(members)
    }

    @OptIn(MonsteraBuildSetter::class)
    fun noneOf(data: SpawnBiomeFilter.() -> Unit) {
        val members = SpawnBiomeFilter().apply(data).filterEntries
        clearTest()

        val group = noneOfData ?: mutableListOf<SpawnBiomeFilter>().also { list ->
            noneOfData = list
            addGroup { it.noneOfData = list }
        }
        group.addAll(members)
    }

    @OptIn(MonsteraBuildSetter::class)
    private fun clearTest() {
        test = null
        operator = null
        value = null
        customValue = null
    }

    @OptIn(MonsteraBuildSetter::class)
    private fun addGroup(init: (SpawnBiomeFilter) -> Unit) {
        filterEntries.add(SpawnBiomeFilter().also {
            it.test = null
            init(it)
        })
    }

    @SerializedName("test")
    @Expose
    var test: String? = "has_biome_tag"
        @MonsteraBuildSetter set

    @SerializedName("operator")
    @Expose
    var operator: String? = null
        @MonsteraBuildSetter set

    @SerializedName("value")
    @Expose
    var value: BiomeTag? = null
        @MonsteraBuildSetter set

    @SerializedName("any_of")
    @Expose
    var anyOfData: MutableList<SpawnBiomeFilter>? = null

    @SerializedName("all_of")
    @Expose
    var allOfData: MutableList<SpawnBiomeFilter>? = null

    @SerializedName("none_of")
    @Expose
    var noneOfData: MutableList<SpawnBiomeFilter>? = null
}

class SpawnBiomeFilterTypeAdapter : JsonSerializer<SpawnBiomeFilter> {
    override fun serialize(src: SpawnBiomeFilter?, typeOfSrc: Type?, context: JsonSerializationContext): JsonElement {
        if (src == null) return JsonNull.INSTANCE

        //multiple tests on one level can't be represented by a single object
        val entries = src.filterEntries
        if (entries.size > 1 && entries.any { it.test != null }) {
            return JsonArray().also { arr -> entries.forEach { arr.add(serialize(it, typeOfSrc, context)) } }
        }

        fun list(items: List<SpawnBiomeFilter>) = JsonArray().also { arr ->
            items.forEach { arr.add(serialize(it, typeOfSrc, context)) }
        }

        return JsonObject().apply {
            src.test?.let { addProperty("test", it) }
            src.operator?.let { addProperty("operator", it) }
            (src.customValue ?: src.value)?.let { add("value", context.serialize(it)) }
            src.anyOfData?.let { add("any_of", list(it)) }
            src.allOfData?.let { add("all_of", list(it)) }
            src.noneOfData?.let { add("none_of", list(it)) }
            src.additionalKeys?.forEach { (k, v) -> add(k, context.serialize(v)) }
        }
    }
}
