@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.beh.tables.loot

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.tables.shared.BehTableConditions
import com.lop.devtools.monstera.files.beh.tables.shared.BehTableFun
import com.lop.devtools.monstera.files.sanitiseFilename
import com.lop.devtools.monstera.getMonsteraLogger
import java.nio.file.Path

class BehLootTables: MonsteraRawFile() {
    companion object {
        fun resolveRelative(path: Path): String {
            val sub = path.toString().split("loot_tables").last().replace("\\", "/")
            return "loot_tables$sub"
        }
        private val logger = getMonsteraLogger(this::class.simpleName ?: "BehLootTables")
    }
    class Block(val data: BehLootTables) : MonsteraBuildableFile {
        override fun build(filename: String, path: Path?, version: String?): Result<Path> {
            val selPath = path ?: Addon.active?.config?.paths?.lootTableBlock ?: run {
                logger.error("Could not Resolve a path for block loot file '$filename' as no addon was initialized!")
                return Result.failure(Error("Could not Resolve a path for block loot file '$filename' as no addon was initialized!"))
            }
            val target = MonsteraBuilder.buildTo(
                selPath,
                sanitiseFilename(filename, "json"),
                data
            )
            return Result.success(target)
        }
    }

    class Entity(val data: BehLootTables) : MonsteraBuildableFile {
        override fun build(filename: String, path: Path?, version: String?): Result<Path> {
            val sanFile = filename
                .removeSuffix(".json")
                .replace("-", "_")
                .replace(" ", "_")
            val selPath = path ?: Addon.active?.config?.paths?.lootTableEntity ?: run {
                logger.error("Could not Resolve a path for entity loot file '$sanFile' as no addon was initialized!")
                return Result.failure(Error("Could not Resolve a path for entity loot file '$sanFile' as no addon was initialized!"))
            }

            val target = MonsteraBuilder.buildTo(
                selPath,
                "$sanFile.json",
                data
            )
            return Result.success(target)
        }
    }

    /**
     * returns true if no pool is defined
     */
    fun isEmpty() = poolsData.isNullOrEmpty()

    /**
     * debug print infos and warnings
     */
    fun debug(idInfo: String) {
        poolsData?.firstOrNull { it.rollsData == null && it.tiersData == null }?.run {
            logger.warn("($idInfo) rolls not set - handled as implicit 0")
        }
    }

    /**
     * optional type of the table like "minecraft:chest"
     */
    @SerializedName("type")
    @Expose
    var type: String? = null

    @SerializedName("pools")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var poolsData: MutableList<Pool>? = null
        @MonsteraBuildSetter set

    /**
     * add a pool, can be called multiple times
     *
     * ```
     * pool {
     *     rolls(2)
     *     //or
     *     rolls(1, 2)
     *
     *     entry { }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun pool(data: Pool.() -> Unit) {
        poolsData = (poolsData ?: mutableListOf()).apply { add(Pool().apply(data)) }
    }

    open class Pool : MonsteraRawFile() {
        @SerializedName("rolls")
        @Expose
        var rollsData: Any? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun rolls(number: Int) {
            rollsData = number
        }

        @OptIn(MonsteraBuildSetter::class)
        fun rolls(min: Int, max: Int) {
            rollsData = Rolls().apply {
                this.min = min
                this.max = max
            }
        }

        @SerializedName("bonus_rolls")
        @Expose
        var bonusRollsData: Any? = null
            @MonsteraBuildSetter set

        /**
         * additional rolls per luck level
         */
        @OptIn(MonsteraBuildSetter::class)
        fun bonusRolls(number: Int) {
            bonusRollsData = number
        }

        @OptIn(MonsteraBuildSetter::class)
        fun bonusRolls(min: Int, max: Int) {
            bonusRollsData = Rolls().apply {
                this.min = min
                this.max = max
            }
        }

        @SerializedName("tiers")
        @Expose
        var tiersData: Tiers? = null
            @MonsteraBuildSetter set

        /**
         * picks the entry by tier instead of by weight, used for equipment tables, replaces rolls
         *
         * @param initialRange the first tier is picked randomly between 1 and this value
         * @param bonusRolls amount of chances to get a higher tier
         * @param bonusChance chance per bonus roll to increase the tier
         */
        @OptIn(MonsteraBuildSetter::class)
        fun tiers(initialRange: Int? = null, bonusRolls: Int? = null, bonusChance: Number? = null) {
            tiersData = Tiers().apply {
                this.initialRange = initialRange
                this.bonusRolls = bonusRolls
                this.bonusChance = bonusChance
            }
        }

        @SerializedName("conditions")
        @Expose
        var conditionData: MutableList<Any>? = null
            @MonsteraBuildSetter set

        /**
         * the pool is only used if all conditions are met, can be called multiple times
         *
         * ```
         * conditions {
         *     conditionKilledByPlayer()
         *     conditionRandomChance(0.5)
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun conditions(data: BehTableConditions.() -> Unit) {
            conditionData = (conditionData ?: mutableListOf()).apply {
                addAll(BehTableConditions().apply(data).conditionData)
            }
        }

        @SerializedName("entries")
        @Expose
        @JsonAdapter(MonsteraListFileTypeAdapter::class)
        var entryData: MutableList<Entry>? = null
            @MonsteraBuildSetter set

        /**
         * can be called multiple times
         *
         * ```
         * entry {
         *     type = "item" //or "loot_table" (identifier is the table path), "empty"
         *     identifier = "minecraft:golden_apple"    //or minecraft:spawn_egg
         *     weight = 20
         *     functions { }
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun entry(data: Entry.() -> Unit) {
            entryData = (entryData ?: mutableListOf()).apply { add(Entry().apply(data)) }
        }
    }

    class Rolls {
        @SerializedName("min")
        @Expose
        var min: Int? = null

        @SerializedName("max")
        @Expose
        var max: Int? = null
    }

    class Tiers {
        @SerializedName("initial_range")
        @Expose
        var initialRange: Int? = null

        @SerializedName("bonus_rolls")
        @Expose
        var bonusRolls: Int? = null

        @SerializedName("bonus_chance")
        @Expose
        var bonusChance: Number? = null
    }

    open class Entry : MonsteraRawFile() {
        @SerializedName("type")
        @Expose
        var type: String? = null

        @SerializedName("name")
        @Expose
        var identifier: String? = null

        @SerializedName("weight")
        @Expose
        var weight: Int? = null

        @SerializedName("functions")
        @Expose
        var functionData: MutableList<Any>? = null
            @MonsteraBuildSetter set

        /**
         * in older monstera version the identifier field was known as "name"
         */
        @Deprecated("", ReplaceWith("identifier"))
        var name: String?
            get() = identifier
            set(value) {
                identifier = value
            }

        @SerializedName("count")
        @Expose
        var count: Int? = null

        /**
         * modifies the weight per luck level, can be negative
         */
        @SerializedName("quality")
        @Expose
        var quality: Int? = null

        @SerializedName("conditions")
        @Expose
        var conditionData: MutableList<Any>? = null
            @MonsteraBuildSetter set

        /**
         * the entry can only be picked if all conditions are met, can be called multiple times
         *
         * ```
         * conditions {
         *     conditionBiomeHasTag("bamboo")
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun conditions(data: BehTableConditions.() -> Unit) {
            conditionData = (conditionData ?: mutableListOf()).apply {
                addAll(BehTableConditions().apply(data).conditionData)
            }
        }

        @SerializedName("pools")
        @Expose
        @JsonAdapter(MonsteraListFileTypeAdapter::class)
        var poolsData: MutableList<Pool>? = null
            @MonsteraBuildSetter set

        /**
         * nested pool which is rolled if this entry is picked, can be called multiple times
         */
        @OptIn(MonsteraBuildSetter::class)
        fun pool(data: Pool.() -> Unit) {
            poolsData = (poolsData ?: mutableListOf()).apply { add(Pool().apply(data)) }
        }

        /**
         * ```
         * functions {
         *     functionEnchantBook(2, 3, 4, 2)
         *     functionEnchantRandomGear(0.2f)
         *     functionEnchantRandomly(true)
         *     functionEnchantWithLevels(true, 1, 3)
         *     functionSpecificEnchants {
         *         enchant("unbreaking", 2)
         *         enchant("looting", 3)
         *     }
         *     functionLootingEnchant(1, 2)
         *     functionRandomBlockState("wood_type", valueMax = 1, valueMin = 2)
         *     functionRandomAuxValue(2, 3)
         *     functionSetActorId("minecraft:zombie")
         *     functionSetBannerDetails(2)
         *     functionSetBookContents("12Build", "Lore", arrayListOf("bla", "bla"))
         *     functionSetCount(2)
         *     functionSetCounts(1, 2)
         *     functionSetDamage(4.5f)
         *     functionSetDamages(0.5f, 1f)
         *     functionSetData(2)
         *     functionSetDataFromColorIndex()
         *     functionSetLore(arrayListOf("bla", "bla"))
         *     functionSetName("test")
         *     functionFillContainer("loot_tables/chests/simple_dungeon.json")
         *     functionExplorationMap("fortress")
         *     functionFurnaceSmelt()
         *     functionSetPotion("water_breathing")
         *     functionSetStewEffect(0, 3)
         *     functionSetOminousBottleAmplifier(0, 1)
         *     functionSetArmorTrim("copper", "flow")
         *     functionRandomDye()
         *     functionExplosionDecay()
         *     withConditions({ conditionEntityProperties(onFire = true) }) { functionFurnaceSmelt() }
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun functions(data: BehTableFun.() -> Unit) {
            functionData = (functionData ?: mutableListOf()).apply { addAll(BehTableFun().apply(data).functionData) }
        }
    }
}