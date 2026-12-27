package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.HolidayCreatorFeature
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.tables.loot.BehLootTables
import com.lop.devtools.monstera.getMonsteraLogger
import java.awt.Color

class BlockComponents : MonsteraRawFile() {
    @SerializedName("minecraft:collision_box")
    @Expose
    @JsonAdapter(BlockValueTypeAdapter::class)
    var collisionBoxData: Any? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * collisionBox {
     *     size()
     *     origin()
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun collisionBox(data: CollisionBox.() -> Unit) {
        collisionBoxData = if (collisionBoxData is CollisionBox) {
            (collisionBoxData as CollisionBox).apply(data)
        } else {
            CollisionBox().apply(data)
        }
    }

    /**
     * add one of multiple collision boxes, the component is then written as a list (at most 16 boxes, 32 from 1.26.70),
     * replaces a previously set [collisionBox]
     *
     * ```
     * //format version 1.26.70 and later
     * addCollisionBox {
     *     min(0, 0, 0)
     *     max(16, 8, 16)
     * }
     * //older format versions
     * addCollisionBox {
     *     origin(-8, 0, -8)
     *     size(16, 8, 16)
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun addCollisionBox(data: CollisionBox.() -> Unit) {
        val boxes = (collisionBoxData as? List<*>)?.filterIsInstance<CollisionBox>() ?: emptyList()
        collisionBoxData = boxes + CollisionBox().apply(data)
    }

    /**
     * use a voxel shape as collision box, requires the VoxelShape experiment
     *
     * ```
     * collisionShape("minecraft:unit_cube")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun collisionShape(identifier: String) {
        collisionBoxData = identifier
    }

    /**
     * enable the default collision box, e.g. to re-enable it in a permutation
     */
    @OptIn(MonsteraBuildSetter::class)
    fun enableCollisionBox() {
        collisionBoxData = true
    }

    /**
     * removes previously added collision box
     */
    @OptIn(MonsteraBuildSetter::class)
    fun disableCollisionBox() {
        collisionBoxData = false
    }

    @HolidayCreatorFeature(till = "1.19.50")
    @SerializedName("minecraft:crafting_table")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var craftingTableData: CraftingTable? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * craftingTable {
     *     tableName = "mykey.name"
     *     craftingTags()
     * }
     * ```
     */
    @HolidayCreatorFeature(till = "1.19.50")
    @OptIn(MonsteraBuildSetter::class)
    fun craftingTable(data: CraftingTable.() -> Unit) {
        craftingTableData = (craftingTableData ?: CraftingTable()).apply(data)
    }

    @SerializedName("minecraft:destructible_by_explosion")
    @Expose
    var destructibleByExplosionData: Any? = null
        @MonsteraBuildSetter set

    /**
     * How resistant your block is to being destroyed by explosions.
     *
     * ```
     * destructibleByExplosion {
     *     explosionResistance = 20
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun destructibleByExplosion(data: DestructibleByExplosion.() -> Unit) {
        destructibleByExplosionData = if (destructibleByExplosionData is DestructibleByExplosion) {
            (destructibleByExplosionData as DestructibleByExplosion).apply(data)
        } else {
            DestructibleByExplosion().apply(data)
        }
    }

    @OptIn(MonsteraBuildSetter::class)
    fun enableDestructionByExplosion() {
        destructibleByExplosionData = true
    }

    @OptIn(MonsteraBuildSetter::class)
    fun disableDestructionByExplosion() {
        destructibleByExplosionData = false
    }

    @SerializedName("minecraft:destructible_by_mining")
    @Expose
    var destructibleByMiningData: Any? = null
        @MonsteraBuildSetter set

    /**
     * How long it takes to mine your block.
     *
     * ```
     * destructibleByMining {
     *     baseTimeToDestroy = 2   //format version 1.26.70 and later
     *     itemSpeed("minecraft:iron_pickaxe", 5)
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun destructibleByMining(data: DestructibleByMining.() -> Unit) {
        destructibleByMiningData = if (destructibleByMiningData is DestructibleByMining) {
            (destructibleByMiningData as DestructibleByMining).apply(data)
        } else {
            DestructibleByMining().apply(data)
        }
    }

    @OptIn(MonsteraBuildSetter::class)
    fun enableDestructionByMining() {
        destructibleByMiningData = true
    }

    @OptIn(MonsteraBuildSetter::class)
    fun disableDestructionByMining() {
        destructibleByMiningData = false
    }

    @SerializedName("minecraft:flammable")
    @Expose
    var flammableData: Any? = null
        @MonsteraBuildSetter set

    /**
     * How flammable your block is.
     *
     * ```
     * flammable {
     *     catchChanceModifier = 5
     *     destroyChanceModifier = 20
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun flammable(data: Flammable.() -> Unit) {
        flammableData = if (flammableData is Flammable) {
            (flammableData as Flammable).apply(data)
        } else {
            Flammable().apply(data)
        }
    }

    @OptIn(MonsteraBuildSetter::class)
    fun enableFlammable() {
        flammableData = true
    }

    @OptIn(MonsteraBuildSetter::class)
    fun disableFlammable() {
        flammableData = false
    }

    @SerializedName("minecraft:loot")
    @Expose
    var loot: String? = null

    @Deprecated("naming", ReplaceWith("lootTable()"))
    fun table(tableName: String, data: BehLootTables.() -> Unit) = lootTable(tableName, data)

    /**
     * ```
     * table("name") {
     *     pool {  }
     * }
     * ```
     */
    fun lootTable(tableName: String, data: BehLootTables.() -> Unit) {
        val lootTables = BehLootTables().apply(data)
        lootTables.debug(tableName)
        val target = BehLootTables.Block(lootTables).build(tableName)
        target.fold({
            loot = BehLootTables.resolveRelative(it)
        }, {
            getMonsteraLogger(this.javaClass.name).warn("Equipment table not added!")
        })
    }

    /**
     * either an rgb list, a hex string or a [MapColor] object
     */
    @SerializedName("minecraft:map_color")
    @Expose
    var mapColorData: Any? = null
        @MonsteraBuildSetter set

    @Suppress("UNCHECKED_CAST")
    var mapColor: MutableList<Number>?
        get() = mapColorData as? MutableList<Number>
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            mapColorData = value
        }

    fun mapColor(color: Color) {
        mapColor = arrayListOf(color.red, color.green, color.blue)
    }

    /**
     * ```
     * mapColor("#ff0000")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun mapColor(hex: String) {
        mapColorData = hex
    }

    /**
     * map color that is additionally tinted
     *
     * ```
     * mapColor(Color.GREEN, TintMethod.GRASS)
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun mapColor(color: Color, tintMethod: TintMethod) {
        mapColorData = MapColor(listOf(color.red, color.green, color.blue), tintMethod)
    }

    @SerializedName("minecraft:placement_filter")
    @Expose
    @HolidayCreatorFeature(till = "1.19.60")
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var placementFilterData: PlacementFilter? = null
        @MonsteraBuildSetter set

    /**
     * Configure conditions for a block to be able to survive. If these conditions are not met, the block will not be placed, or if the block is already placed, it will pop off.
     * ```
     * placementFilter {
     *     condition { }
     * }
     * ```
     */
    @HolidayCreatorFeature(till = "1.19.60")
    @OptIn(MonsteraBuildSetter::class)
    fun placementFilter(data: PlacementFilter.() -> Unit) {
        placementFilterData = (placementFilterData ?: PlacementFilter()).apply(data)
    }

    @SerializedName("minecraft:selection_box")
    @Expose
    @JsonAdapter(BlockValueTypeAdapter::class)
    var selectionBoxData: Any? = null
        @MonsteraBuildSetter set

    /**
     * The selectable area (hitbox) of the block, measured in pixels - must be contained within the block unit (16×16×16).
     * ```
     * selectionBox {
     *     size()
     *     origin()
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    @HolidayCreatorFeature(till = "1.19.60")
    fun selectionBox(data: SelectionBox.() -> Unit) {
        selectionBoxData = if (selectionBoxData is SelectionBox) {
            (selectionBoxData as SelectionBox).apply(data)
        } else {
            SelectionBox().apply(data)
        }
    }

    /**
     * enable the default selection box, e.g. to re-enable it in a permutation
     */
    @OptIn(MonsteraBuildSetter::class)
    fun enableSelectionBox() {
        selectionBoxData = true
    }

    @OptIn(MonsteraBuildSetter::class)
    fun disableSelectionBox() {
        selectionBoxData = false
    }

    @SerializedName("minecraft:transformation")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var transformationData: Transformation? = null
        @MonsteraBuildSetter set


    /**
     * Allows for translation (movement), scaling and rotation of blocks - both visual and functional.
     * Transformed models must not exceed the block geometry limits.
     *
     * ```
     * transformation {
     *     translation(-5, 8, 0)
     *     rotation(90, 180, 0)
     *     scale(0.5, 1, 0.5)
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun transformation(data: Transformation.() -> Unit) {
        transformationData = (transformationData ?: Transformation()).apply(data)
    }

    @SerializedName("minecraft:light_dampening")
    @Expose
    var lightDampening: Number? = null

    @SerializedName("minecraft:light_emission")
    @Expose
    var lightEmission: Number? = null

    @SerializedName("minecraft:friction")
    @Expose
    var friction: Number? = null

    @SerializedName("minecraft:display_name")
    @Expose
    var displayName: String? = null

    /**
     * either the geometry identifier or a [BlockGeometry] object
     */
    @SerializedName("minecraft:geometry")
    @Expose
    @JsonAdapter(BlockValueTypeAdapter::class)
    var geometryData: Any? = null
        @MonsteraBuildSetter set

    /**
     * geometry identifier, e.g. `minecraft:geometry.full_block`
     */
    var geometry: String?
        get() = (geometryData as? BlockGeometry)?.identifier ?: geometryData as? String
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            val detailed = geometryData as? BlockGeometry
            if (detailed != null && value != null) {
                detailed.identifier = value
            } else {
                geometryData = value
            }
        }

    /**
     * geometry with additional settings
     *
     * ```
     * geometry {
     *     identifier = "geometry.my_block"
     *     boneVisibility("lid", "query.block_state('namespace:open') == false")
     *     culling = "namespace:culling.my_block"
     *     uvLock = true
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun geometry(data: BlockGeometry.() -> Unit) {
        geometryData = ((geometryData as? BlockGeometry)
            ?: BlockGeometry().also { it.identifier = geometryData as? String }).apply(data)
    }

    @SerializedName("minecraft:material_instances")
    @Expose
    @JsonAdapter(MaterialInstanceMapTypeAdapter::class)
    var materialInstance: MutableMap<String, MaterialSettings>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * all("path")
     * site("*", "path")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun materialInstance(data: MaterialInstance.() -> Unit) {
        materialInstance = (materialInstance
            ?: mutableMapOf()).also { it.putAll(MaterialInstance().apply(data).materialSettingsSite) }
    }

    @SerializedName("minecraft:block_entity")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var blockEntityData: BlockEntity? = null
        @MonsteraBuildSetter set

    /**
     * Adds per-instance data to the block, not available in permutations.
     *
     * ```
     * blockEntity {
     *     dynamicProperties = true
     *     container {
     *         slotCount = 27
     *     }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun blockEntity(data: BlockEntity.() -> Unit) {
        blockEntityData = (blockEntityData ?: BlockEntity()).apply(data)
    }

    @SerializedName("minecraft:chest_obstruction")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var chestObstructionData: ChestObstruction? = null
        @MonsteraBuildSetter set

    /**
     * How the block reacts to a chest being opened underneath it.
     *
     * ```
     * chestObstruction {
     *     obstructionRule = "never"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun chestObstruction(data: ChestObstruction.() -> Unit) {
        chestObstructionData = (chestObstructionData ?: ChestObstruction()).apply(data)
    }

    @SerializedName("minecraft:connection_rule")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var connectionRuleData: ConnectionRule? = null
        @MonsteraBuildSetter set

    /**
     * Whether fences, walls, bars and glass panes can connect to this block.
     *
     * ```
     * connectionRule {
     *     acceptsConnectionsFrom = "only_fences"
     *     enabledDirections(Face.NORTH, Face.SOUTH)
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun connectionRule(data: ConnectionRule.() -> Unit) {
        connectionRuleData = (connectionRuleData ?: ConnectionRule()).apply(data)
    }

    @SerializedName("minecraft:destruction_particles")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var destructionParticlesData: DestructionParticles? = null
        @MonsteraBuildSetter set

    /**
     * Particles used when the block is destroyed.
     *
     * ```
     * destructionParticles {
     *     texture = "texture_name"
     *     particleCount = 50
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun destructionParticles(data: DestructionParticles.() -> Unit) {
        destructionParticlesData = (destructionParticlesData ?: DestructionParticles()).apply(data)
    }

    @SerializedName("minecraft:embedded_visual")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var embeddedVisualData: BlockVisual? = null
        @MonsteraBuildSetter set

    /**
     * How the block renders when embedded in another block, e.g. a flower pot.
     *
     * ```
     * embeddedVisual {
     *     geometry = "geometry.my_block"
     *     materialInstance { all { texture = "texture_name" } }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun embeddedVisual(data: BlockVisual.() -> Unit) {
        embeddedVisualData = (embeddedVisualData ?: BlockVisual()).apply(data)
    }

    @SerializedName("minecraft:item_visual")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var itemVisualData: BlockVisual? = null
        @MonsteraBuildSetter set

    /**
     * Geometry and material instances of the item of this block.
     *
     * ```
     * itemVisual {
     *     geometry = "geometry.my_block"
     *     materialInstance { all { texture = "texture_name" } }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun itemVisual(data: BlockVisual.() -> Unit) {
        itemVisualData = (itemVisualData ?: BlockVisual()).apply(data)
    }

    @SerializedName("minecraft:entity_fall_on")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var entityFallOnData: EntityFallOn? = null
        @MonsteraBuildSetter set

    /**
     * Configures when an entity falling on the block triggers events.
     *
     * ```
     * entityFallOn {
     *     minFallDistance = 2
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun entityFallOn(data: EntityFallOn.() -> Unit) {
        entityFallOnData = (entityFallOnData ?: EntityFallOn()).apply(data)
    }

    @SerializedName("minecraft:instrument_sound")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var instrumentSoundData: InstrumentSound? = null
        @MonsteraBuildSetter set

    /**
     * Sound of a note block above or below this block.
     *
     * ```
     * instrumentSound {
     *     up = "note.harp"
     *     down = "note.none"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun instrumentSound(data: InstrumentSound.() -> Unit) {
        instrumentSoundData = (instrumentSoundData ?: InstrumentSound()).apply(data)
    }

    @SerializedName("minecraft:leashable")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var leashableData: Leashable? = null
        @MonsteraBuildSetter set

    /**
     * Allows to tie a lead to the block.
     *
     * ```
     * leashable {
     *     offset(0, 8, 0)
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun leashable(data: Leashable.() -> Unit) {
        leashableData = (leashableData ?: Leashable()).apply(data)
    }

    @SerializedName("minecraft:liquid_detection")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var liquidDetectionData: LiquidDetection? = null
        @MonsteraBuildSetter set

    /**
     * How the block behaves when detecting liquid.
     *
     * ```
     * liquidDetection {
     *     detectionRule {
     *         liquidType = "water"
     *         canContainLiquid = true
     *     }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun liquidDetection(data: LiquidDetection.() -> Unit) {
        liquidDetectionData = (liquidDetectionData ?: LiquidDetection()).apply(data)
    }

    @SerializedName("minecraft:movable")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var movableData: Movable? = null
        @MonsteraBuildSetter set

    /**
     * How the block reacts to being moved by e.g. a piston.
     *
     * ```
     * movable {
     *     movementType = "push_pull"
     *     sticky = "same"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun movable(data: Movable.() -> Unit) {
        movableData = (movableData ?: Movable()).apply(data)
    }

    @SerializedName("minecraft:neighbor_change")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var neighborChangeData: NeighborChange? = null
        @MonsteraBuildSetter set

    /**
     * Which neighboring block changes can trigger a custom component event.
     *
     * ```
     * neighborChange {
     *     neighborDirections("up", "down")
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun neighborChange(data: NeighborChange.() -> Unit) {
        neighborChangeData = (neighborChangeData ?: NeighborChange()).apply(data)
    }

    @SerializedName("minecraft:precipitation_interactions")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var precipitationInteractionsData: PrecipitationInteractions? = null
        @MonsteraBuildSetter set

    /**
     * Interaction with rain and snow.
     *
     * ```
     * precipitationInteractions {
     *     precipitationBehavior = "obstruct_rain"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun precipitationInteractions(data: PrecipitationInteractions.() -> Unit) {
        precipitationInteractionsData = (precipitationInteractionsData ?: PrecipitationInteractions()).apply(data)
    }

    @SerializedName("minecraft:random_offset")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var randomOffsetData: RandomOffset? = null
        @MonsteraBuildSetter set

    /**
     * Random position offset of the block.
     *
     * ```
     * randomOffset {
     *     x {
     *         range(-4, 4)
     *         steps = 8
     *     }
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun randomOffset(data: RandomOffset.() -> Unit) {
        randomOffsetData = (randomOffsetData ?: RandomOffset()).apply(data)
    }

    @SerializedName("minecraft:redstone_conductivity")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var redstoneConductivityData: RedstoneConductivity? = null
        @MonsteraBuildSetter set

    /**
     * Basic redstone properties.
     *
     * ```
     * redstoneConductivity {
     *     redstoneConductor = true
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun redstoneConductivity(data: RedstoneConductivity.() -> Unit) {
        redstoneConductivityData = (redstoneConductivityData ?: RedstoneConductivity()).apply(data)
    }

    @SerializedName("minecraft:redstone_consumer")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var redstoneConsumerData: RedstoneConsumer? = null
        @MonsteraBuildSetter set

    /**
     * How the block consumes a redstone signal, not available in permutations and
     * not together with [redstoneProducer].
     *
     * ```
     * redstoneConsumer {
     *     minPower = 1
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun redstoneConsumer(data: RedstoneConsumer.() -> Unit) {
        redstoneConsumerData = (redstoneConsumerData ?: RedstoneConsumer()).apply(data)
    }

    @SerializedName("minecraft:redstone_producer")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var redstoneProducerData: RedstoneProducer? = null
        @MonsteraBuildSetter set

    /**
     * How the block produces a redstone signal.
     *
     * ```
     * redstoneProducer {
     *     power = 15
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun redstoneProducer(data: RedstoneProducer.() -> Unit) {
        redstoneProducerData = (redstoneProducerData ?: RedstoneProducer()).apply(data)
    }

    @SerializedName("minecraft:sound")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var soundData: BlockSound? = null
        @MonsteraBuildSetter set

    /**
     * Sound type of the block.
     *
     * ```
     * sound {
     *     sound = "stone"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun sound(data: BlockSound.() -> Unit) {
        soundData = (soundData ?: BlockSound()).apply(data)
    }

    @SerializedName("minecraft:support")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var supportData: Support? = null
        @MonsteraBuildSetter set

    /**
     * Support shape of the block, not available in permutations.
     *
     * ```
     * support {
     *     shape = "stair"
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun support(data: Support.() -> Unit) {
        supportData = (supportData ?: Support()).apply(data)
    }

    @SerializedName("minecraft:tick")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var tickData: Tick? = null
        @MonsteraBuildSetter set

    /**
     * Makes the block tick in a given interval.
     *
     * ```
     * tick {
     *     intervalRange(10, 20)
     *     looping = true
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun tick(data: Tick.() -> Unit) {
        tickData = (tickData ?: Tick()).apply(data)
    }

    @SerializedName("minecraft:vibration_properties")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var vibrationPropertiesData: VibrationProperties? = null
        @MonsteraBuildSetter set

    /**
     * Interaction of the block with vibrations.
     *
     * ```
     * vibrationProperties {
     *     dampenVibrations = true
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun vibrationProperties(data: VibrationProperties.() -> Unit) {
        vibrationPropertiesData = (vibrationPropertiesData ?: VibrationProperties()).apply(data)
    }

    @SerializedName("minecraft:tags")
    @Expose
    var tagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * tags("minecraft:is_pickaxe_item_destructible", "namespace:my_tag")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun tags(vararg tag: String) {
        tagsData = (tagsData ?: mutableListOf()).apply { addAll(tag) }
    }

    /**
     * allows the block to be placed in between an enchantment table and a bookshelf
     */
    @SerializedName("minecraft:enchantment_power_transmitter")
    @Expose
    var enchantmentPowerTransmitter: Boolean? = null

    @SerializedName("minecraft:flower_pottable")
    @Expose
    var flowerPottableData: Map<String, Any>? = null
        @MonsteraBuildSetter set

    /**
     * allows the block to be placed into a flower pot, requires [geometry] and [materialInstance]
     */
    @OptIn(MonsteraBuildSetter::class)
    fun flowerPottable() {
        flowerPottableData = mutableMapOf()
    }

    @SerializedName("minecraft:replaceable")
    @Expose
    var replaceableData: Map<String, Any>? = null
        @MonsteraBuildSetter set

    /**
     * the block gets replaced when another block is placed at the same position
     */
    @OptIn(MonsteraBuildSetter::class)
    fun replaceable() {
        replaceableData = mutableMapOf()
    }

    @SerializedName("minecraft:jukebox_playlist_source")
    @Expose
    var jukeboxPlaylistSourceData: Map<String, Any>? = null
        @MonsteraBuildSetter set

    /**
     * a jukebox below this block uses its container as playlist, requires format version 1.26.70 and the
     * Upcoming Creator Features experiment
     */
    @OptIn(MonsteraBuildSetter::class)
    fun jukeboxPlaylistSource() {
        jukeboxPlaylistSourceData = mutableMapOf()
    }

    /**
     * add a script api custom component to the block
     *
     * ```
     * customComponent("namespace:my_component", mapOf("value" to 1))
     * ```
     */
    fun customComponent(identifier: String, parameters: Map<String, Any> = emptyMap()) {
        additionalKeys = (additionalKeys ?: emptyMap()) + (identifier to parameters)
    }
}
