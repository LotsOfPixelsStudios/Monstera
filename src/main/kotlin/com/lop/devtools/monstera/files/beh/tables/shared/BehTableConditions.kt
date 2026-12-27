package com.lop.devtools.monstera.files.beh.tables.shared

/**
 * conditions of loot tables, usable on pools, entries and functions
 *
 * every condition of the list must be met
 *
 * see https://learn.microsoft.com/en-us/minecraft/creator/documents/loottableconditions
 */
class BehTableConditions {
    var conditionData = ArrayList<Any>()

    private fun add(name: String, vararg values: Pair<String, Any?>) {
        val condition = mutableMapOf<String, Any>("condition" to name)
        values.forEach { (key, value) -> if (value != null) condition[key] = value }
        conditionData.add(condition)
    }

    /**
     * @param tag biome tag like "bamboo"
     * @param operator comparison like "!=", omitted if null
     */
    fun conditionBiomeHasTag(tag: String, operator: String? = null) {
        add("biome_has_tag", "operator" to operator, "tag" to tag)
    }

    /**
     * checks a boolean entity property
     *
     * @param domain the property id like "minecraft:has_flower"
     */
    fun conditionBoolProperty(domain: String, value: Boolean = true) {
        add("bool_property", "domain" to domain, "value" to value)
    }

    /**
     * @param entityType like "minecraft:fireball"
     */
    fun conditionDamagedByEntity(entityType: String) {
        add("damaged_by_entity", "entity_type" to entityType)
    }

    /**
     * @param entityType the killed entity like "minecraft:slime"
     */
    fun conditionEntityKilled(entityType: String) {
        add("entity_killed", "entity_type" to entityType)
    }

    /**
     * @param onFire checks if the entity is on fire
     * @param entity the entity to check
     */
    fun conditionEntityProperties(onFire: Boolean, entity: String = "this") {
        add("entity_properties", "entity" to entity, "properties" to mutableMapOf("on_fire" to onFire))
    }

    fun conditionHasMarkVariant(value: Int) {
        add("has_mark_variant", "value" to value)
    }

    fun conditionHasVariant(value: Int) {
        add("has_variant", "value" to value)
    }

    fun conditionIsBaby() {
        add("is_baby")
    }

    /**
     * @param entityType like "minecraft:skeleton"
     */
    fun conditionKilledByEntity(entityType: String) {
        add("killed_by_entity", "entity_type" to entityType)
    }

    fun conditionKilledByPlayer() {
        add("killed_by_player")
    }

    fun conditionKilledByPlayerOrPets() {
        add("killed_by_player_or_pets")
    }

    /**
     * @param item item id of the used tool
     * @param count amount of the item
     * @param durabilityMin min durability of the item
     * @param durabilityMax max durability of the item
     * @param anyOfTags the tool needs one of these item tags
     * @param allOfTags the tool needs all of these item tags
     * @param noneOfTags the tool must have none of these item tags
     * @param enchantments required enchantments
     */
    fun conditionMatchTool(
        item: String? = null,
        count: Int? = null,
        durabilityMin: Int? = null,
        durabilityMax: Int? = null,
        anyOfTags: List<String>? = null,
        allOfTags: List<String>? = null,
        noneOfTags: List<String>? = null,
        enchantments: ToolEnchantments.() -> Unit = {}
    ) {
        add(
            "match_tool",
            "item" to item,
            "count" to count,
            "durability" to range(durabilityMin, durabilityMax),
            "enchantments" to ToolEnchantments().apply(enchantments).data.ifEmpty { null },
            "minecraft:match_tool_filter_any" to anyOfTags,
            "minecraft:match_tool_filter_all" to allOfTags,
            "minecraft:match_tool_filter_none" to noneOfTags
        )
    }

    /**
     * @param entityType the entity that is ridden like "minecraft:chicken"
     */
    fun conditionPassengerOfEntity(entityType: String) {
        add("passenger_of_entity", "entity_type" to entityType)
    }

    /**
     * @param chance 0.0 to 1.0
     */
    fun conditionRandomChance(chance: Number) {
        add("random_chance", "chance" to chance)
    }

    fun conditionRandomChanceWithLooting(chance: Number, lootingMultiplier: Number) {
        add("random_chance_with_looting", "chance" to chance, "looting_multiplier" to lootingMultiplier)
    }

    fun conditionRandomDifficultyChance(
        defaultChance: Number,
        peaceful: Number? = null,
        easy: Number? = null,
        normal: Number? = null,
        hard: Number? = null
    ) {
        add(
            "random_difficulty_chance",
            "default_chance" to defaultChance,
            "peaceful" to peaceful,
            "easy" to easy,
            "normal" to normal,
            "hard" to hard
        )
    }

    fun conditionRandomRegionalDifficultyChance(maxChance: Number) {
        add("random_regional_difficulty_chance", "max_chance" to maxChance)
    }

    private fun range(min: Int?, max: Int?): Map<String, Int>? {
        val range = mutableMapOf<String, Int>()
        min?.let { range["range_min"] = it }
        max?.let { range["range_max"] = it }
        return range.ifEmpty { null }
    }

    class ToolEnchantments {
        var data = ArrayList<Any>()

        /**
         * @param id enchant name like "sharpness"
         */
        fun enchant(id: String, levelMin: Int? = null, levelMax: Int? = null) {
            val enchantment = mutableMapOf<String, Any>("enchantment" to id)
            val levels = mutableMapOf<String, Int>()
            levelMin?.let { levels["range_min"] = it }
            levelMax?.let { levels["range_max"] = it }
            if (levels.isNotEmpty())
                enchantment["levels"] = levels
            data.add(enchantment)
        }
    }
}
