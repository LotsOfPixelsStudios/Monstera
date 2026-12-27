@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.beh.recipes

import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonPrimitive
import com.google.gson.JsonSerializationContext
import com.google.gson.JsonSerializer
import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.files.*
import com.lop.devtools.monstera.getMonsteraLogger
import java.lang.reflect.Type
import java.nio.file.Path

class BehRecipeShaped : MonsteraBuildableFile, MonsteraRawFile() {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for crafting recipe file '$filename' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for crafting recipe file '$filename' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            BehRecipe.FileHeaderShaped(
                version ?: Addon.active?.config?.formatVersions?.behRecipe ?: "1.17.41",
                data
            )
        )
        return Result.success(target)
    }
}

class BehRecipeFurnace : MonsteraBuildableFile {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val sanFile = filename
            .removeSuffix(".json")
            .replace("-", "_")
            .replace(" ", "_")
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for furnace recipe file '$sanFile' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for furnace recipe file '$sanFile' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            "$sanFile.json",
            BehRecipe.FileHeaderFurnace(
                version ?: Addon.active?.config?.formatVersions?.behRecipe ?: "1.17.41",
                data
            )
        )
        return Result.success(target)
    }
}

class BehRecipeBrewingMix : MonsteraBuildableFile {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val sanFile = filename
            .removeSuffix(".json")
            .replace("-", "_")
            .replace(" ", "_")
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for brewing mix recipe file '$sanFile' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for brewing mix recipe file '$sanFile' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            "$sanFile.json",
            BehRecipe.FileHeaderBrewingMix(
                version ?: Addon.active?.config?.formatVersions?.behRecipe ?: "1.17.41",
                data
            )
        )
        return Result.success(target)
    }
}

class BehRecipeBrewingContainer : MonsteraBuildableFile {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val sanFile = filename
            .removeSuffix(".json")
            .replace("-", "_")
            .replace(" ", "_")
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for brew container recipe file '$sanFile' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for brew container recipe file '$sanFile' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            "$sanFile.json",
            BehRecipe.FileHeaderBrewingContainer(
                version ?: Addon.active?.config?.formatVersions?.behRecipe ?: "1.17.41",
                data
            )
        )
        return Result.success(target)
    }
}

class BehRecipeShapeless : MonsteraBuildableFile {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for shapeless recipe file '$filename' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for shapeless recipe file '$filename' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            BehRecipe.FileHeaderShapeless(
                version ?: Addon.active?.config?.formatVersions?.behRecipe ?: "1.17.41",
                data
            )
        )
        return Result.success(target)
    }
}

/**
 * upgrades an item in the smithing table, e.g. diamond to netherite
 *
 * uses at least format version 1.20.10 unless a version is passed to [build]
 */
class BehRecipeSmithingTransform : MonsteraBuildableFile {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for smithing transform recipe file '$filename' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for smithing transform recipe file '$filename' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            BehRecipe.FileHeaderSmithingTransform(
                version ?: atLeastVersion(Addon.active?.config?.formatVersions?.behRecipe, "1.20.10"),
                data
            )
        )
        return Result.success(target)
    }
}

/**
 * applies an armor trim in the smithing table
 *
 * uses at least format version 1.20.10 unless a version is passed to [build]
 */
class BehRecipeSmithingTrim : MonsteraBuildableFile {
    var data = BehRecipe()

    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.paths?.behRecipe ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for smithing trim recipe file '$filename' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for smithing trim recipe file '$filename' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            BehRecipe.FileHeaderSmithingTrim(
                version ?: atLeastVersion(Addon.active?.config?.formatVersions?.behRecipe, "1.20.10"),
                data
            )
        )
        return Result.success(target)
    }
}

private fun atLeastVersion(version: String?, minimum: String): String {
    if (version == null) return minimum
    val current = version.split(".").map { it.toIntOrNull() ?: 0 }
    val required = minimum.split(".").map { it.toIntOrNull() ?: 0 }
    for (i in 0 until maxOf(current.size, required.size)) {
        val diff = current.getOrElse(i) { 0 } - required.getOrElse(i) { 0 }
        if (diff != 0) return if (diff > 0) version else minimum
    }
    return version
}

class BehRecipe : MonsteraRawFile() {
    /**
     * load json blocks with this class
     */
    data class FileHeaderShaped(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.17.41",

        @SerializedName("minecraft:recipe_shaped")
        @Expose
        @JsonAdapter(BehRecipeTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    data class FileHeaderFurnace(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.17.41",

        @SerializedName("minecraft:recipe_furnace")
        @Expose
        @JsonAdapter(BehRecipeOutputTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    data class FileHeaderBrewingMix(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.17.41",

        @SerializedName("minecraft:recipe_brewing_mix")
        @Expose
        @JsonAdapter(BehRecipeOutputTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    data class FileHeaderBrewingContainer(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.17.41",

        @SerializedName("minecraft:recipe_brewing_container")
        @Expose
        @JsonAdapter(BehRecipeOutputTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    data class FileHeaderShapeless(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.17.41",

        @SerializedName("minecraft:recipe_shapeless")
        @Expose
        @JsonAdapter(BehRecipeShapelessTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    data class FileHeaderSmithingTransform(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.20.10",

        @SerializedName("minecraft:recipe_smithing_transform")
        @Expose
        @JsonAdapter(BehRecipeSmithingTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    data class FileHeaderSmithingTrim(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.20.10",

        @SerializedName("minecraft:recipe_smithing_trim")
        @Expose
        @JsonAdapter(BehRecipeTypeAdapter::class)
        var recipe: BehRecipe
    ) : MonsteraRawFile()

    @SerializedName("description")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var descriptionData: Description? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun description(identifier: String) {
        descriptionData = Description().apply { this.identifier = identifier }
    }

    class Description : MonsteraRawFile() {
        @SerializedName("identifier")
        @Expose
        var identifier: String? = null
    }

    /**
     * used for furnace and brewing recipes
     *
     * use the [input] function for the object form (tag, data, count)
     */
    @SerializedName("input")
    @Expose
    var input: String? = null

    /**
     * object form of [input], takes precedence over [input]
     */
    var inputData: ItemInfo? = null
        @MonsteraBuildSetter set

    /**
     * object form of the input, used for furnace recipes
     * ```
     * input {
     *     tag = "minecraft:logs_that_burn"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun input(data: ItemInfo.() -> Unit) {
        inputData = ItemInfo().apply(data)
    }

    /**
     * used for brewing
     */
    @SerializedName("reagent")
    @Expose
    var reagent: String? = null

    /**
     * the resulting item of furnace and brewing recipes, e.g. "minecraft:cooked_beef"
     */
    @SerializedName("output")
    @Expose
    var output: String? = null

    /**
     * used for smithing recipes
     */
    @SerializedName("template")
    @Expose
    var template: String? = null

    /**
     * object form of [template], takes precedence over [template]
     */
    var templateData: ItemInfo? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * template {
     *     tag = "minecraft:trim_templates"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun template(data: ItemInfo.() -> Unit) {
        templateData = ItemInfo().apply(data)
    }

    /**
     * used for smithing recipes
     */
    @SerializedName("base")
    @Expose
    var base: String? = null

    /**
     * object form of [base], takes precedence over [base]
     */
    var baseData: ItemInfo? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * base {
     *     tag = "minecraft:trimmable_armors"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun base(data: ItemInfo.() -> Unit) {
        baseData = ItemInfo().apply(data)
    }

    /**
     * used for smithing recipes
     */
    @SerializedName("addition")
    @Expose
    var addition: String? = null

    /**
     * object form of [addition], takes precedence over [addition]
     */
    var additionData: ItemInfo? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * addition {
     *     tag = "minecraft:trim_materials"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun addition(data: ItemInfo.() -> Unit) {
        additionData = ItemInfo().apply(data)
    }

    /**
     * recipes of the same group are combined in the recipe book
     */
    @SerializedName("group")
    @Expose
    var group: String? = null

    /**
     * used if multiple recipes match the same input
     */
    @SerializedName("priority")
    @Expose
    var priority: Int? = null

    /**
     * for shaped recipes, determines if the pattern also matches mirrored
     */
    @SerializedName("assume_symmetry")
    @Expose
    var assumeSymmetry: Boolean? = null

    @SerializedName("tags")
    @Expose
    var tags: MutableList<RecipeTags>? = null

    /**
     * tags which are not part of [RecipeTags], e.g. of custom crafting tables, appended to "tags"
     */
    var customTags: MutableList<String>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * customTag("my_namespace:workbench")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun customTag(vararg tag: String) {
        customTags = (customTags ?: mutableListOf()).apply { addAll(tag) }
    }

    @SerializedName("pattern")
    @Expose
    var pattern: MutableList<String>? = null

    @SerializedName("key")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var key: MutableMap<String, ItemInfo>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun addKey(key: String, item: String) {
        this.key = (this.key ?: mutableMapOf()).apply { put(key, ItemInfo().apply { this.item = item }) }
    }

    @OptIn(MonsteraBuildSetter::class)
    fun addKey(key: String, item: ItemInfo.() -> Unit) {
        this.key = (this.key ?: mutableMapOf()).apply { put(key, ItemInfo().apply(item)) }
    }

    @SerializedName("unlock")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var unlockData: MutableList<ItemInfo>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * unlockRequirement {
     *     item = "minecraft:planks"
     *     data(2)
     *     count = 3
     *
     *     item = "minecraft:spawn_egg"
     *     data("q.get_actor_info_id('minecraft:chicken')")
     *
     *     item = "minecraft:potion_type:strength"
     * }
     * ```
     *
     * a single requirement which only defines a context is written as an object instead of a list:
     * ```
     * unlockRequirement {
     *     context("AlwaysUnlocked")
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun unlockRequirement(option: ItemInfo.() -> Unit) {
        unlockData = (unlockData ?: mutableListOf()).apply { add(ItemInfo().apply(option)) }
    }

    @SerializedName("result")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var resultData: MutableList<ItemInfo>? = null
        @MonsteraBuildSetter set


    /**
     * can be called multiple times if there should be more than one item as a result
     *
     * furnace and brewing recipes write a single result as "output", smithing transform recipes as an item name
     * ```
     * result {
     *     item = "minecraft:planks"
     *     data(2)
     *     count = 3
     *
     *     item = "minecraft:spawn_egg"
     *     data("q.get_actor_info_id('minecraft:chicken')")
     *
     *     item = "minecraft:potion_type:strength"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun result(data: ItemInfo.() -> Unit) {
        resultData = (resultData ?: mutableListOf()).apply { add(ItemInfo().apply(data)) }
    }

    @SerializedName("ingredients")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var ingredientsData: MutableList<ItemInfo>? = null
        @MonsteraBuildSetter set

    /**
     * can be called multiple times if there should be more than one ingredient
     * ```
     * ingredient {
     *     item = "minecraft:planks"
     *     data(2)
     *     count = 3
     *
     *     item = "minecraft:spawn_egg"
     *     data("q.get_actor_info_id('minecraft:chicken')")
     *
     *     item = "minecraft:potion_type:strength"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun ingredient(data: ItemInfo.() -> Unit) {
        ingredientsData = (ingredientsData ?: mutableListOf()).apply { add(ItemInfo().apply(data)) }
    }

    open class ItemInfo : MonsteraRawFile() {
        @SerializedName("item")
        @Expose
        var item: String? = null

        /**
         * item tag, can be used instead of [item]
         */
        @SerializedName("tag")
        @Expose
        var tag: String? = null

        @SerializedName("data")
        @Expose
        var data: Any? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun data(value: Int) {
            data = value
        }

        @OptIn(MonsteraBuildSetter::class)
        fun data(value: String) {
            data = value
        }

        @SerializedName("context")
        @Expose
        var context: String? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun context() {
            context = "PlayerInWater"
        }

        /**
         * e.g. "PlayerInWater", "PlayerHasManyItems", "AlwaysUnlocked" or "None"
         */
        @OptIn(MonsteraBuildSetter::class)
        fun context(value: String) {
            context = value
        }

        @SerializedName("count")
        @Expose
        var count: Int? = null
    }

}

enum class RecipeTags {
    @SerializedName("furnace")
    FURNACE,

    @SerializedName("blast_furnace")
    BLAST_FURNACE,

    @SerializedName("smoker")
    SMOKER,

    @SerializedName("campfire")
    CAMPFIRE,

    @SerializedName("soul_campfire")
    SOUL_CAMPFIRE,

    @SerializedName("crafting_table")
    CRAFTING_TABLE,

    @SerializedName("stonecutter")
    STONECUTTER,

    @SerializedName("smithing_table")
    SMITHING_TABLE,

    @SerializedName("brewing_stand")
    BREWING_STAND,

    @SerializedName("cartography_table")
    CARTOGRAPHY_TABLE;

    override fun toString(): String {
        return super.toString().lowercase()
    }
}

/**
 * serializes a [BehRecipe] including the object forms and additional keys
 */
open class BehRecipeTypeAdapter : JsonSerializer<BehRecipe> {
    override fun serialize(src: BehRecipe, typeOfSrc: Type, context: JsonSerializationContext): JsonElement {
        val obj = context.serialize(src).asJsonObject

        fun addItem(key: String, item: BehRecipe.ItemInfo?) {
            if (item != null) obj.add(key, serializeItem(item, context))
        }
        addItem("input", src.inputData)
        addItem("template", src.templateData)
        addItem("base", src.baseData)
        addItem("addition", src.additionData)

        src.customTags?.let { custom ->
            val tags = obj.getAsJsonArray("tags") ?: com.google.gson.JsonArray().also { obj.add("tags", it) }
            custom.forEach { tags.add(it) }
        }

        //unlocking by context only is defined as an object
        val unlock = src.unlockData?.singleOrNull()
        if (unlock != null && unlock.context != null && unlock.item == null && unlock.tag == null
            && unlock.data == null && unlock.count == null
        ) {
            obj.add("unlock", serializeItem(unlock, context))
        }

        adjust(src, obj, context)

        src.additionalKeys?.forEach { (k, v) ->
            obj.add(k, context.serialize(v))
        }
        return obj
    }

    /**
     * changes which are specific to a recipe type
     */
    protected open fun adjust(src: BehRecipe, obj: JsonObject, context: JsonSerializationContext) {}

    protected fun serializeItem(item: BehRecipe.ItemInfo, context: JsonSerializationContext): JsonObject {
        val obj = context.serialize(item).asJsonObject
        item.additionalKeys?.forEach { (k, v) ->
            obj.add(k, context.serialize(v))
        }
        return obj
    }

    /**
     * replace a single "result" with [key], written as item name if possible
     */
    protected fun resultAsName(src: BehRecipe, obj: JsonObject, key: String, context: JsonSerializationContext) {
        val result = src.resultData?.singleOrNull() ?: return
        val item = result.item
        val isName = item != null && result.tag == null && result.count == null && result.context == null
                && result.additionalKeys == null
        obj.remove("result")
        obj.add(
            key,
            when {
                isName && result.data == null -> JsonPrimitive(item.orEmpty())
                isName -> JsonPrimitive("$item:${result.data}")
                else -> serializeItem(result, context)
            }
        )
    }
}

/**
 * shapeless recipes define a single result as an object
 */
class BehRecipeShapelessTypeAdapter : BehRecipeTypeAdapter() {
    override fun adjust(src: BehRecipe, obj: JsonObject, context: JsonSerializationContext) {
        val result = src.resultData?.singleOrNull() ?: return
        obj.add("result", serializeItem(result, context))
    }
}

/**
 * furnace and brewing recipes use "output" instead of "result"
 */
class BehRecipeOutputTypeAdapter : BehRecipeTypeAdapter() {
    override fun adjust(src: BehRecipe, obj: JsonObject, context: JsonSerializationContext) {
        if (src.output == null) resultAsName(src, obj, "output", context)
    }
}

/**
 * smithing transform recipes define the result as an item name
 */
class BehRecipeSmithingTypeAdapter : BehRecipeTypeAdapter() {
    override fun adjust(src: BehRecipe, obj: JsonObject, context: JsonSerializationContext) {
        resultAsName(src, obj, "result", context)
    }
}
