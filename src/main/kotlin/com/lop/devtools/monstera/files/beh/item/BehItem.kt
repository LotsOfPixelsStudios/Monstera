@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.beh.item

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.sanitiseFilename
import com.lop.devtools.monstera.getMonsteraLogger
import java.nio.file.Path

class BehItem : MonsteraBuildableFile, MonsteraRawFile() {
    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.paths?.behItems ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for item file '$filename' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for item file '$filename' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            FileHeader(
                version ?: Addon.active?.config?.formatVersions?.behItem ?: "1.26.70",
                this
            )
        )
        return Result.success(target)
    }

    /**
     * load json blocks with this class
     */
    data class FileHeader(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "",

        @SerializedName("minecraft:item")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var block: BehItem
    ) : MonsteraRawFile()

    @SerializedName("description")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var descriptionData: Description? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * description {
     *      identifier = "namespace:my_item"
     *      menuCategory = Category.ITEMS
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun description(data: Description.() -> Unit) {
        descriptionData = (descriptionData ?: Description()).apply(data)
    }

    @SerializedName("components")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var componentsData: BehItemComponents = BehItemComponents()
        @MonsteraBuildSetter set

    /**
     * Allow Off Hand
     *
     * Block Placer
     *
     * Bundle Interaction
     *
     * Can Destroy In Creative
     *
     * Compostable
     *
     * Cooldown
     *
     * Damage
     *
     * Damage Absorption
     *
     * Digger
     *
     * Display Name
     *
     * Durability
     *
     * Durability Sensor
     *
     * Dyeable
     *
     * Enchantable
     *
     * Entity Placer
     *
     * Fire Resistant
     *
     * Food
     *
     * Fuel
     *
     * Glint
     *
     * Hand Equipped
     *
     * Hover Text Color
     *
     * Icon
     *
     * Interact Button
     *
     * Kinetic Weapon
     *
     * Liquid Clipped
     *
     * Max Stack Size
     *
     * Piercing Weapon
     *
     * Projectile
     *
     * Rarity
     *
     * Record
     *
     * Repairable
     *
     * Shooter
     *
     * Should Despawn
     *
     * Stacked By Data
     *
     * Storage Item
     *
     * Storage Weight Limit
     *
     * Storage Weight Modifier
     *
     * Swing Duration
     *
     * Swing Sounds
     *
     * Tags
     *
     * Throwable
     *
     * Use Animation
     *
     * Use Modifiers
     *
     * Wearable
     */
    fun components(data: BehItemComponents.() -> Unit) {
        componentsData.apply(data)
    }

    class Description : MonsteraRawFile() {
        @SerializedName("identifier")
        @Expose
        var identifier: String? = null

        @SerializedName("menu_category")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var menuCategoryData: CategoryData? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Deprecated("", ReplaceWith("menuCategory { }"))
        var menuCategory = ItemCategory.ITEMS
            set(value) {
                menuCategoryData = CategoryData().also { it.category = value }
                field = value
            }

        /**
         * ```
         * category = Category.EQUIPMENT
         * group = "minecraft:itemGroup.name.chestplate"
         * isHiddenInCommands = true
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun menuCategory(data: CategoryData.() -> Unit) {
            menuCategoryData = (menuCategoryData ?: CategoryData()).apply(data)
        }

        class CategoryData : MonsteraRawFile() {
            /**
             * ```
             * category = ItemCategory.EQUIPMENT
             * ```
             */
            @SerializedName("category")
            @Expose
            var category: String? = null

            /**
             * ```
             * group = ItemGroup.ANVIL
             * ```
             */
            @SerializedName("group")
            @Expose
            var group: String? = null

            @SerializedName("is_hidden_in_commands")
            @Expose
            var isHiddenInCommands: Boolean? = null
        }

        @Deprecated("use top level object", ReplaceWith("ItemCategory"))
        object Category {
            const val ITEMS = "items"
            const val CONSTRUCTION = "construction"
            const val EQUIPMENT = "equipment"
            const val NATURE = "nature"
        }
    }
}

object ItemCategory {
    const val ITEMS = "items"
    const val CONSTRUCTION = "construction"
    const val EQUIPMENT = "equipment"
    const val NATURE = "nature"
    const val NONE = "none"
}

object ItemGroup {
    const val ANVIL = "minecraft:itemGroup.name.anvil"
    const val ARROW = "minecraft:itemGroup.name.arrow"
    const val AXE = "minecraft:itemGroup.name.axe"
    const val BANNER = "minecraft:itemGroup.name.banner"
    const val BANNER_PATTERN = "minecraft:itemGroup.name.banner_pattern"
    const val BED = "minecraft:itemGroup.name.bed"
    const val BOAT = "minecraft:itemGroup.name.boat"
    const val BOOTS = "minecraft:itemGroup.name.boots"
    const val BUTTONS = "minecraft:itemGroup.name.buttons"
    const val CANDLES = "minecraft:itemGroup.name.candles"
    const val CHALKBOARD = "minecraft:itemGroup.name.chalkboard"
    const val CHEST = "minecraft:itemGroup.name.chest"
    const val CHESTBOAT = "minecraft:itemGroup.name.chestboat"
    const val CHESTPLATE = "minecraft:itemGroup.name.chestplate"
    const val CONCRETE = "minecraft:itemGroup.name.concrete"
    const val CONCRETE_POWDER = "minecraft:itemGroup.name.concretePowder"
    const val COOKED_FOOD = "minecraft:itemGroup.name.cookedFood"
    const val COPPER = "minecraft:itemGroup.name.copper"
    const val CORAL = "minecraft:itemGroup.name.coral"
    const val CORAL_DECORATIONS = "minecraft:itemGroup.name.coral_decorations"
    const val CROP = "minecraft:itemGroup.name.crop"
    const val DOOR = "minecraft:itemGroup.name.door"
    const val DYE = "minecraft:itemGroup.name.dye"
    const val ENCHANTED_BOOK = "minecraft:itemGroup.name.enchantedBook"
    const val FENCE = "minecraft:itemGroup.name.fence"
    const val FENCE_GATE = "minecraft:itemGroup.name.fenceGate"
    const val FIREWORK = "minecraft:itemGroup.name.firework"
    const val FIREWORK_STARS = "minecraft:itemGroup.name.fireworkStars"
    const val FLOWER = "minecraft:itemGroup.name.flower"
    const val GLASS = "minecraft:itemGroup.name.glass"
    const val GLASS_PANE = "minecraft:itemGroup.name.glassPane"
    const val GLAZED_TERRACOTTA = "minecraft:itemGroup.name.glazedTerracotta"
    const val GOAT_HORN = "minecraft:itemGroup.name.goatHorn"
    const val GRASS = "minecraft:itemGroup.name.grass"
    const val HANGING_SIGN = "minecraft:itemGroup.name.hanging_sign"
    const val HELMET = "minecraft:itemGroup.name.helmet"
    const val HOE = "minecraft:itemGroup.name.hoe"
    const val HORSE_ARMOR = "minecraft:itemGroup.name.horseArmor"
    const val LEAVES = "minecraft:itemGroup.name.leaves"
    const val LEGGINGS = "minecraft:itemGroup.name.leggings"
    const val LINGERING_POTION = "minecraft:itemGroup.name.lingeringPotion"
    const val LOG = "minecraft:itemGroup.name.log"
    const val MINECART = "minecraft:itemGroup.name.minecart"
    const val MISC_FOOD = "minecraft:itemGroup.name.miscFood"
    const val MOB_EGG = "minecraft:itemGroup.name.mobEgg"
    const val MONSTER_STONE_EGG = "minecraft:itemGroup.name.monsterStoneEgg"
    const val MUSHROOM = "minecraft:itemGroup.name.mushroom"
    const val NETHER_WART_BLOCK = "minecraft:itemGroup.name.netherWartBlock"
    const val ORE = "minecraft:itemGroup.name.ore"
    const val PERMISSION = "minecraft:itemGroup.name.permission"
    const val PICKAXE = "minecraft:itemGroup.name.pickaxe"
    const val PLANKS = "minecraft:itemGroup.name.planks"
    const val POTION = "minecraft:itemGroup.name.potion"
    const val POTTERY_SHERDS = "minecraft:itemGroup.name.potterySherds"
    const val PRESSURE_PLATE = "minecraft:itemGroup.name.pressurePlate"
    const val RAIL = "minecraft:itemGroup.name.rail"
    const val RAW_FOOD = "minecraft:itemGroup.name.rawFood"
    const val RECORD = "minecraft:itemGroup.name.record"
    const val SANDSTONE = "minecraft:itemGroup.name.sandstone"
    const val SAPLING = "minecraft:itemGroup.name.sapling"
    const val SCULK = "minecraft:itemGroup.name.sculk"
    const val SEED = "minecraft:itemGroup.name.seed"
    const val SHOVEL = "minecraft:itemGroup.name.shovel"
    const val SHULKER_BOX = "minecraft:itemGroup.name.shulkerBox"
    const val SIGN = "minecraft:itemGroup.name.sign"
    const val SKULL = "minecraft:itemGroup.name.skull"
    const val SLAB = "minecraft:itemGroup.name.slab"
    const val SMITHING_TEMPLATES = "minecraft:itemGroup.name.smithing_templates"
    const val SPLASH_POTION = "minecraft:itemGroup.name.splashPotion"
    const val STAINED_CLAY = "minecraft:itemGroup.name.stainedClay"
    const val STAIRS = "minecraft:itemGroup.name.stairs"
    const val STONE = "minecraft:itemGroup.name.stone"
    const val STONE_BRICK = "minecraft:itemGroup.name.stoneBrick"
    const val SWORD = "minecraft:itemGroup.name.sword"
    const val TRAPDOOR = "minecraft:itemGroup.name.trapdoor"
    const val WALLS = "minecraft:itemGroup.name.walls"
    const val WOOD = "minecraft:itemGroup.name.wood"
    const val WOOL = "minecraft:itemGroup.name.wool"
    const val WOOL_CARPET = "minecraft:itemGroup.name.woolCarpet"
}

object ItemRarity {
    const val COMMON = "common"
    const val UNCOMMON = "uncommon"
    const val RARE = "rare"
    const val EPIC = "epic"
}

object ItemUseAnimation {
    const val NONE = "none"
    const val EAT = "eat"
    const val DRINK = "drink"
    const val BLOCK = "block"
    const val BOW = "bow"
    const val CAMERA = "camera"
    const val CROSSBOW = "crossbow"
    const val SPEAR = "spear"
    const val SPYGLASS = "spyglass"
    const val BRUSH = "brush"
}
