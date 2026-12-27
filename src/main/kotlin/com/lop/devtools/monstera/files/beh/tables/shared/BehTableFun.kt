package com.lop.devtools.monstera.files.beh.tables.shared

class BehTableFun {
    var functionData = ArrayList<Any>()

    /**
     * applies conditions to all functions declared in [functions]
     *
     * ```
     * withConditions({ conditionEntityProperties(onFire = true) }) {
     *     functionFurnaceSmelt()
     * }
     * ```
     */
    fun withConditions(conditions: BehTableConditions.() -> Unit, functions: BehTableFun.() -> Unit) {
        val added = BehTableConditions().apply(conditions).conditionData
        BehTableFun().apply(functions).functionData.forEach { function ->
            if (function is Map<*, *>) {
                val existing = (function["conditions"] as? List<*>).orEmpty()
                functionData.add(function + ("conditions" to existing + added))
            } else {
                functionData.add(function)
            }
        }
    }

    /**
     * 0..*
     *
     * loot table only, enchants a book with one of the given enchantments
     *
     * ```
     * functionEnchantBookFromList {
     *     enchantment("sharpness", 1, 5)
     * }
     * ```
     */
    fun functionEnchantBookFromList(settings: BehTableEnchantRanges.() -> Unit) {
        functionData.add(
            mutableMapOf(
                "function" to "enchant_book_for_trading",
                "enchantments" to BehTableEnchantRanges().apply(settings).data
            )
        )
    }

    /**
     * 0..*
     *
     * only trading
     *
     * see https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#enchant_book_for_trading
     */
    fun functionEnchantBook(baseCost: Int, baseRandomCost: Int, perLevelRandomCost: Int, perLevelCost: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "enchant_book_for_trading",
                "base_cost" to baseCost,
                "base_random_cost" to baseRandomCost,
                "per_level_random_cost" to perLevelRandomCost,
                "per_level_cost" to perLevelCost
            )
        )
    }

    /**
     * 0..*
     *
     * see https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#enchant_random_gear
     */
    fun functionEnchantRandomGear(chance: Float) {
        functionData.add(
            mutableMapOf(
                "function" to "enchant_random_gear",
                "chance" to chance
            )
        )
    }

    /**
     * 0..*
     *
     * see https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#enchant_randomly
     */
    fun functionEnchantRandomly(treasure: Boolean = true) {
        functionData.add(
            mutableMapOf(
                "function" to "enchant_randomly",
                "treasure" to treasure
            )
        )
    }

    /**
     * 0..*
     *
     * see https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#enchant_with_levels
     */
    fun functionEnchantWithLevels(treasure: Boolean = false, lvlMin: Int, lvlMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "enchant_with_levels",
                "treasure" to treasure,
                "levels" to mutableMapOf(
                    "min" to lvlMin,
                    "max" to lvlMax
                )
            )
        )
    }

    /**
     * 0..*
     *
     * enchant with a fixed xp level
     */
    fun functionEnchantWithLevels(treasure: Boolean, level: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "enchant_with_levels",
                "treasure" to treasure,
                "levels" to level
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#specific_enchants
     */
    fun functionSpecificEnchants(settings: BehTableEnchants.() -> Unit) {
        val behEcoEnchants = BehTableEnchants().apply { settings(this) }
        functionData.add(
            mutableMapOf(
                "function" to "specific_enchants",
                "enchants" to behEcoEnchants.getData()
            )
        )
    }

    /**
     * 0..*
     *
     * loot table only
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#looting_enchant
     * @param countMin:
     * @param countMax: usually between 1 and 3
     */
    fun functionLootingEnchant(countMin: Int, countMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "looting_enchant",
                "count" to mutableMapOf(
                    "min" to countMin,
                    "max" to countMax
                )
            )
        )
    }

    /**
     * 0..*
     *
     * loot table only
     *
     * @param limit max amount of items after looting is applied
     */
    fun functionLootingEnchant(countMin: Int, countMax: Int, limit: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "looting_enchant",
                "count" to mutableMapOf(
                    "min" to countMin,
                    "max" to countMax
                ),
                "limit" to limit
            )
        )
    }

    /**
     * 0..*
     *
     * sets a block state to a fixed value
     */
    fun functionRandomBlockState(blockState: String, value: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "random_block_state",
                "block_state" to blockState,
                "values" to value
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#random_block_state
     *
     * @param blockState, ex. stone_type => stone (0), granite (1), polished granite (2), diorite (3), polished diorite (4), or andesite (5).
     */
    fun functionRandomBlockState(blockState: String = "stone_type", valueMin: Int, valueMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "random_block_state",
                "block_state" to blockState,
                "values" to mutableMapOf(
                    "min" to valueMin,
                    "max" to valueMax
                )
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#random_aux_value
     */
    fun functionRandomAuxValue(valueMin: Int, valueMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "random_aux_value",
                "values" to mutableMapOf(
                    "min" to valueMin,
                    "max" to valueMax
                )
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_actor_id
     *
     * @param id: entity/item/block, if null -> spawnegg from the initiator
     */
    fun functionSetActorId(id: String? = null) {
        if (id != null) {
            functionData.add(
                mutableMapOf(
                    "function" to "set_actor_id",
                    "id" to id
                )
            )
        } else {
            functionData.add(
                mutableMapOf(
                    "function" to "set_actor_id"
                )
            )
        }
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_banner_details
     */
    fun functionSetBannerDetails(type: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_banner_details",
                "type" to type
            )
        )
    }

    /**
     * 0..*
     *
     * banner with colors and patterns, only default banners (type 0) can have custom patterns
     *
     * ```
     * functionSetBannerDetails(0, "silver") {
     *     pattern("black", "gradient")
     * }
     * ```
     *
     * @param type 0 (default) or 1 (illager captain)
     * @param baseColor like "silver"
     * @param patterns max 6
     */
    fun functionSetBannerDetails(type: Int, baseColor: String, patterns: BehTableBannerPatterns.() -> Unit = {}) {
        val function = mutableMapOf<String, Any>(
            "function" to "set_banner_details",
            "type" to type,
            "base_color" to baseColor
        )
        val data = BehTableBannerPatterns().apply(patterns).data
        if (data.isNotEmpty())
            function["patterns"] = data
        functionData.add(function)
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_book_contents
     */
    fun functionSetBookContents(author: String, title: String, pages: ArrayList<String>) {
        functionData.add(
            mutableMapOf(
                "function" to "set_book_contents",
                "author" to author,
                "title" to title,
                "pages" to pages
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_count
     * Sets the quantity of items returned
     */
    fun functionSetCount(count: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_count",
                "count" to count
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_count
     * Sets the quantity of items returned
     */
    fun functionSetCounts(countMin: Int, countMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_count",
                "count" to mutableMapOf(
                    "min" to countMin,
                    "max" to countMax
                )
            )
        )
    }

    /**
     * 0..1
     *
     * Sets the quantity of items returned
     *
     * @param add if the count is added to the current count instead of replacing it
     */
    fun functionSetCount(count: Int, add: Boolean) {
        functionData.add(
            mutableMapOf(
                "function" to "set_count",
                "count" to count,
                "add" to add
            )
        )
    }

    /**
     * 0..1
     *
     * Sets the quantity of items returned
     *
     * @param add if the count is added to the current count instead of replacing it
     */
    fun functionSetCounts(countMin: Int, countMax: Int, add: Boolean) {
        functionData.add(
            mutableMapOf(
                "function" to "set_count",
                "count" to mutableMapOf(
                    "min" to countMin,
                    "max" to countMax
                ),
                "add" to add
            )
        )
    }

    /**
     * 0..*
     *
     * @param add if the damage is added to the current value instead of replacing it
     */
    fun functionSetDamage(damage: Float, add: Boolean) {
        functionData.add(
            mutableMapOf(
                "function" to "set_damage",
                "damage" to damage,
                "add" to add
            )
        )
    }

    /**
     * 0..*
     *
     * @param add if the damage is added to the current value instead of replacing it
     */
    fun functionSetDamages(damageMin: Float, damageMax: Float, add: Boolean) {
        functionData.add(
            mutableMapOf(
                "function" to "set_damage",
                "damage" to mutableMapOf(
                    "min" to damageMin,
                    "max" to damageMax
                ),
                "add" to add
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_damage
     */
    fun functionSetDamage(damage: Float) {
        functionData.add(
            mutableMapOf(
                "function" to "set_damage",
                "damage" to damage
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_damage
     */
    fun functionSetDamages(damageMin: Float, damageMax: Float) {
        functionData.add(
            mutableMapOf(
                "function" to "set_damage",
                "damage" to mutableMapOf(
                    "min" to damageMin,
                    "max" to damageMax
                )
            )
        )
    }

    /**
     * 0..*
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_data
     */
    fun functionSetData(data: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_data",
                "data" to data
            )
        )
    }

    /**
     * 0..*
     *
     * sets a random data value in the given range
     */
    fun functionSetDatas(dataMin: Int, dataMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_data",
                "data" to mutableMapOf(
                    "min" to dataMin,
                    "max" to dataMax
                )
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_data_from_color_index
     */
    fun functionSetDataFromColorIndex() {
        functionData.add(
            mutableMapOf(
                "function" to "set_data_from_color_index"
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_lore
     */
    fun functionSetLore(lore: ArrayList<String>) {
        functionData.add(
            mutableMapOf(
                "function" to "set_lore",
                "lore" to lore
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#set_name
     */
    fun functionSetName(name: String) {
        functionData.add(
            mutableMapOf(
                "function" to "set_name",
                "name" to name
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#fill_container
     *
     * This function allows you to define the loot table for a chest. When the item is generated and the player places it, it will be full of the contents defined inside the referenced loot table.
     * @param lootTable: path to LootTable like: "loot_tables/chests/simple_dungeon.json"
     */
    fun functionFillContainer(lootTable: String) {
        functionData.add(
            mutableMapOf(
                "function" to "fill_container",
                "loot_table" to lootTable
            )
        )
    }

    /**
     * 0..1
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#exploration_map
     *
     * @param destination: endcity fortress mineshaft monument ruins stronghold temple village mansion shipwreck
     * buriedtreasure pillageroutpost, structure ids like trial_chambers or abandoned_camp_bamboo_jungle also exist
     * todo: make to Enum
     */
    fun functionExplorationMap(destination: String) {
        functionData.add(
            mutableMapOf(
                "function" to "exploration_map",
                "destination" to destination
            )
        )
    }

    /**
     * 0..1
     * loot table only
     *
     * https://compass.minecraft.partners/hc/en-us/articles/360044956673-Loot-and-Trade-Table-Functions#furnace_smelt
     */
    fun functionFurnaceSmelt() {
        functionData.add(
            mutableMapOf(
                "function" to "furnace_smelt"
            )
        )
    }

    /**
     * 0..1
     *
     * @param id potion like "water_breathing"
     */
    fun functionSetPotion(id: String) {
        functionData.add(
            mutableMapOf(
                "function" to "set_potion",
                "id" to id
            )
        )
    }

    /**
     * 0..1
     *
     * one of the effects is picked randomly for a suspicious stew
     */
    fun functionSetStewEffect(vararg effectIds: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "minecraft:set_stew_effect",
                "effects" to effectIds.map { mutableMapOf("id" to it) }
            )
        )
    }

    /**
     * 0..1
     *
     * amplifier of the bad omen effect of an ominous bottle
     */
    fun functionSetOminousBottleAmplifier(amplifier: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_ominous_bottle_amplifier",
                "amplifier" to amplifier
            )
        )
    }

    /**
     * 0..1
     *
     * amplifier of the bad omen effect of an ominous bottle, picked randomly from the range
     */
    fun functionSetOminousBottleAmplifier(amplifierMin: Int, amplifierMax: Int) {
        functionData.add(
            mutableMapOf(
                "function" to "set_ominous_bottle_amplifier",
                "amplifier" to mutableMapOf(
                    "min" to amplifierMin,
                    "max" to amplifierMax
                )
            )
        )
    }

    /**
     * 0..1
     *
     * @param material like "copper"
     * @param pattern like "flow"
     */
    fun functionSetArmorTrim(material: String, pattern: String) {
        functionData.add(
            mutableMapOf(
                "function" to "set_armor_trim",
                "material" to material,
                "pattern" to pattern
            )
        )
    }

    /**
     * 0..1
     *
     * random color for leather items
     */
    fun functionRandomDye() {
        functionData.add(
            mutableMapOf(
                "function" to "random_dye"
            )
        )
    }

    /**
     * 0..1
     *
     * drops of an explosion are destroyed with a chance of 1/explosion radius
     */
    fun functionExplosionDecay() {
        functionData.add(
            mutableMapOf(
                "function" to "explosion_decay"
            )
        )
    }

    /**
     * 0..1
     *
     * affects the type of items a fisherman trades for
     */
    fun functionTraderMaterialType() {
        functionData.add(
            mutableMapOf(
                "function" to "trader_material_type"
            )
        )
    }

    class BehTableEnchantRanges {
        var data = ArrayList<Any>()

        /**
         * 1..*
         *
         * @param name enchant name like sharpness
         */
        fun enchantment(name: String, levelMin: Int, levelMax: Int) {
            data.add(
                mutableMapOf(
                    "name" to name,
                    "min" to levelMin,
                    "max" to levelMax
                )
            )
        }
    }

    class BehTableBannerPatterns {
        var data = ArrayList<Any>()

        fun pattern(color: String, pattern: String) {
            data.add(
                mutableMapOf(
                    "color" to color,
                    "pattern" to pattern
                )
            )
        }
    }

    class BehTableEnchants {
        var general = ArrayList<Any>()

        /**
         * 1..*
         *
         * @param id: enchant name like knockback, unbreaking
         * @param level: usually form 1 to 5
         */
        fun enchant(id: String, level: Int) {
            general.add(
                mutableMapOf(
                    "id" to id,
                    "level" to level
                )
            )
        }

        /**
         * enchant with a level picked by the game
         */
        fun enchant(id: String) {
            general.add(id)
        }

        /**
         * enchant with a random level in the given range
         */
        fun enchant(id: String, levelMin: Int, levelMax: Int) {
            general.add(
                mutableMapOf(
                    "id" to id,
                    "level" to listOf(levelMin, levelMax)
                )
            )
        }

        fun getData(): ArrayList<Any> {
            return general
        }
    }
}