package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter

enum class TintMethod {
    @SerializedName("none")
    NONE,
    @SerializedName("default_foliage")
    DEFAULT_FOLIAGE,
    @SerializedName("birch_foliage")
    BIRCH_FOLIAGE,
    @SerializedName("evergreen_foliage")
    EVERGREEN_FOLIAGE,
    @SerializedName("dry_foliage")
    DRY_FOLIAGE,
    @SerializedName("grass")
    GRASS,
    @SerializedName("water")
    WATER
}

class MapColor(
    @SerializedName("color")
    @Expose
    var color: Any,

    @SerializedName("tint_method")
    @Expose
    var tintMethod: TintMethod? = null
)

class BlockEntity : MonsteraRawFile() {
    @SerializedName("dynamic_properties")
    @Expose
    var dynamicProperties: Boolean? = null

    @SerializedName("entity_storage")
    @Expose
    var entityStorage: Boolean? = null

    @SerializedName("container")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var containerData: BlockContainer? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun container(data: BlockContainer.() -> Unit) {
        containerData = (containerData ?: BlockContainer()).apply(data)
    }
}

class BlockContainer : MonsteraRawFile() {
    /**
     * required, 1 to 54
     */
    @SerializedName("slot_count")
    @Expose
    var slotCount: Int? = null

    /**
     * lang key or raw text
     */
    @SerializedName("title")
    @Expose
    var title: String? = null

    @SerializedName("show_ui_on_interaction")
    @Expose
    var showUiOnInteraction: Boolean? = null
}

class ChestObstruction : MonsteraRawFile() {
    /**
     * `always`, `never` or `shape`
     */
    @SerializedName("obstruction_rule")
    @Expose
    var obstructionRule: String? = null
}

class ConnectionRule : MonsteraRawFile() {
    /**
     * `none`, `only_fences` or `all`
     */
    @SerializedName("accepts_connections_from")
    @Expose
    var acceptsConnectionsFrom: String? = null

    @SerializedName("enabled_directions")
    @Expose
    var enabledDirectionsData: MutableList<Face>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun enabledDirections(vararg value: Face) {
        enabledDirectionsData = (enabledDirectionsData ?: mutableListOf()).apply { addAll(value) }
    }
}

class DestructionParticles : MonsteraRawFile() {
    @SerializedName("texture")
    @Expose
    var texture: String? = null

    @SerializedName("tint_method")
    @Expose
    var tintMethod: TintMethod? = null

    /**
     * 0 to 255
     */
    @SerializedName("particle_count")
    @Expose
    var particleCount: Int? = null
}

/**
 * geometry and material instances, used by `embedded_visual` and `item_visual`, both are required
 */
class BlockVisual : MonsteraRawFile() {
    @SerializedName("geometry")
    @Expose
    @JsonAdapter(BlockValueTypeAdapter::class)
    var geometryData: Any? = null
        @MonsteraBuildSetter set

    var geometry: String?
        get() = (geometryData as? BlockGeometry)?.identifier ?: geometryData as? String
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            geometryData = value
        }

    @OptIn(MonsteraBuildSetter::class)
    fun geometry(data: BlockGeometry.() -> Unit) {
        geometryData = ((geometryData as? BlockGeometry)
            ?: BlockGeometry().also { it.identifier = geometryData as? String }).apply(data)
    }

    @SerializedName("material_instances")
    @Expose
    @JsonAdapter(MaterialInstanceMapTypeAdapter::class)
    var materialInstance: MutableMap<String, MaterialSettings>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun materialInstance(data: MaterialInstance.() -> Unit) {
        materialInstance = (materialInstance
            ?: mutableMapOf()).also { it.putAll(MaterialInstance().apply(data).materialSettingsSite) }
    }
}

class BlockGeometry : MonsteraRawFile() {
    @SerializedName("identifier")
    @Expose
    var identifier: String? = null

    /**
     * bone name to a boolean or a molang expression
     */
    @SerializedName("bone_visibility")
    @Expose
    var boneVisibilityData: MutableMap<String, Any>? = null
        @MonsteraBuildSetter set

    fun boneVisibility(bone: String, visible: Boolean) = putBone(bone, visible)

    /**
     * only `query.block_state()` is allowed
     */
    fun boneVisibility(bone: String, condition: String) = putBone(bone, condition)

    @OptIn(MonsteraBuildSetter::class)
    private fun putBone(bone: String, value: Any) {
        boneVisibilityData = (boneVisibilityData ?: mutableMapOf()).apply { put(bone, value) }
    }

    /**
     * identifier of the block culling rules
     */
    @SerializedName("culling")
    @Expose
    var culling: String? = null

    @SerializedName("culling_layer")
    @Expose
    var cullingLayer: String? = null

    /**
     * requires the VoxelShape experiment
     */
    @SerializedName("culling_shape")
    @Expose
    var cullingShape: String? = null

    /**
     * either a boolean or a list of bone names
     */
    @SerializedName("uv_lock")
    @Expose
    var uvLockData: Any? = null
        @MonsteraBuildSetter set

    /**
     * lock the uv orientation of all bones
     */
    var uvLock: Boolean?
        get() = uvLockData as? Boolean
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            uvLockData = value
        }

    /**
     * lock the uv orientation of specific bones
     */
    @OptIn(MonsteraBuildSetter::class)
    fun uvLock(vararg bone: String) {
        uvLockData = bone.toList()
    }

    @SerializedName("n_way_visual_rotation")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var nWayVisualRotationData: NWayVisualRotation? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun nWayVisualRotation(data: NWayVisualRotation.() -> Unit) {
        nWayVisualRotationData = (nWayVisualRotationData ?: NWayVisualRotation()).apply(data)
    }
}

class NWayVisualRotation : MonsteraRawFile() {
    /**
     * block state name
     */
    @SerializedName("x")
    @Expose
    var x: String? = null

    /**
     * block state name
     */
    @SerializedName("y")
    @Expose
    var y: String? = null

    /**
     * block state name
     */
    @SerializedName("z")
    @Expose
    var z: String? = null
}

class EntityFallOn : MonsteraRawFile() {
    @SerializedName("min_fall_distance")
    @Expose
    var minFallDistance: Number? = null
}

class InstrumentSound : MonsteraRawFile() {
    @SerializedName("up")
    @Expose
    var up: String? = null

    @SerializedName("down")
    @Expose
    var down: String? = null
}

class Leashable : MonsteraRawFile() {
    @SerializedName("offset")
    @Expose
    var offset: MutableList<Number>? = null

    fun offset(x: Number, y: Number, z: Number) {
        offset = mutableListOf(x, y, z)
    }
}

class LiquidDetection : MonsteraRawFile() {
    @SerializedName("detection_rules")
    @Expose
    var detectionRulesData: MutableList<LiquidDetectionRule>? = null
        @MonsteraBuildSetter set

    /**
     * only one rule per liquid type is used
     */
    @OptIn(MonsteraBuildSetter::class)
    fun detectionRule(data: LiquidDetectionRule.() -> Unit) {
        detectionRulesData = (detectionRulesData ?: mutableListOf()).apply { add(LiquidDetectionRule().apply(data)) }
    }
}

class LiquidDetectionRule {
    /**
     * `water`
     */
    @SerializedName("liquid_type")
    @Expose
    var liquidType: String? = null

    @SerializedName("can_contain_liquid")
    @Expose
    var canContainLiquid: Boolean? = null

    /**
     * `broken`, `popped`, `blocking` or `no_reaction`
     */
    @SerializedName("on_liquid_touches")
    @Expose
    var onLiquidTouches: String? = null

    @SerializedName("stops_liquid_flowing_from_direction")
    @Expose
    var stopsLiquidFlowingFromDirectionData: MutableList<Face>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun stopsLiquidFlowingFromDirection(vararg value: Face) {
        stopsLiquidFlowingFromDirectionData = (stopsLiquidFlowingFromDirectionData ?: mutableListOf()).apply { addAll(value) }
    }

    @SerializedName("use_liquid_clipping")
    @Expose
    var useLiquidClipping: Boolean? = null
}

class Movable : MonsteraRawFile() {
    /**
     * required, `push_pull`, `push`, `popped` or `immovable`
     */
    @SerializedName("movement_type")
    @Expose
    var movementType: String? = null

    /**
     * `none` or `same`
     */
    @SerializedName("sticky")
    @Expose
    var sticky: String? = null
}

class NeighborChange : MonsteraRawFile() {
    /**
     * `all`, `up`, `down`, `north`, `south`, `west` or `east`
     */
    @SerializedName("neighbor_directions")
    @Expose
    var neighborDirectionsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun neighborDirections(vararg value: String) {
        neighborDirectionsData = (neighborDirectionsData ?: mutableListOf()).apply { addAll(value) }
    }
}

class PrecipitationInteractions : MonsteraRawFile() {
    /**
     * `none`, `obstruct_rain`, `obstruct_rain_accumulate_snow` or `snowlogging`
     */
    @SerializedName("precipitation_behavior")
    @Expose
    var precipitationBehavior: String? = null
}

class RandomOffset : MonsteraRawFile() {
    @SerializedName("x")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var xData: RandomOffsetAxis? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun x(data: RandomOffsetAxis.() -> Unit) {
        xData = (xData ?: RandomOffsetAxis()).apply(data)
    }

    @SerializedName("y")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var yData: RandomOffsetAxis? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun y(data: RandomOffsetAxis.() -> Unit) {
        yData = (yData ?: RandomOffsetAxis()).apply(data)
    }

    @SerializedName("z")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var zData: RandomOffsetAxis? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun z(data: RandomOffsetAxis.() -> Unit) {
        zData = (zData ?: RandomOffsetAxis()).apply(data)
    }
}

class RandomOffsetAxis : MonsteraRawFile() {
    @SerializedName("range")
    @Expose
    var range: Range? = null

    fun range(min: Number, max: Number) {
        range = Range(min, max)
    }

    @SerializedName("steps")
    @Expose
    var steps: Int? = null
}

class Range(
    @SerializedName("min")
    @Expose
    var min: Number,

    @SerializedName("max")
    @Expose
    var max: Number
)

class RedstoneConductivity : MonsteraRawFile() {
    @SerializedName("redstone_conductor")
    @Expose
    var redstoneConductor: Boolean? = null

    @SerializedName("allows_wire_to_step_down")
    @Expose
    var allowsWireToStepDown: Boolean? = null
}

class RedstoneConsumer : MonsteraRawFile() {
    /**
     * 0 to 15
     */
    @SerializedName("min_power")
    @Expose
    var minPower: Int? = null

    @SerializedName("propagates_power")
    @Expose
    var propagatesPower: Boolean? = null
}

class RedstoneProducer : MonsteraRawFile() {
    /**
     * required, 0 to 15
     */
    @SerializedName("power")
    @Expose
    var power: Int? = null

    @SerializedName("strongly_powered_face")
    @Expose
    var stronglyPoweredFace: Face? = null

    @SerializedName("connected_faces")
    @Expose
    var connectedFacesData: MutableList<Face>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun connectedFaces(vararg value: Face) {
        connectedFacesData = (connectedFacesData ?: mutableListOf()).apply { addAll(value) }
    }

    @SerializedName("transform_relative")
    @Expose
    var transformRelative: Boolean? = null
}

class BlockSound : MonsteraRawFile() {
    @SerializedName("sound")
    @Expose
    var sound: String? = null
}

class Support : MonsteraRawFile() {
    /**
     * required, `fence` or `stair`
     */
    @SerializedName("shape")
    @Expose
    var shape: String? = null
}

class Tick : MonsteraRawFile() {
    @SerializedName("interval_range")
    @Expose
    var intervalRange: MutableList<Int>? = null

    fun intervalRange(min: Int, max: Int) {
        intervalRange = mutableListOf(min, max)
    }

    @SerializedName("looping")
    @Expose
    var looping: Boolean? = null
}

class VibrationProperties : MonsteraRawFile() {
    @SerializedName("dampen_vibrations")
    @Expose
    var dampenVibrations: Boolean? = null

    @SerializedName("occlude_vibrations")
    @Expose
    var occludeVibrations: Boolean? = null
}
