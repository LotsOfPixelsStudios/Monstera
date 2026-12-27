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

class BehMoveAroundTarget : MonsteraRawFile() {

    @SerializedName("control_flags")
    @Expose
    var controlFlagsData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun controlFlags(vararg value: String) {
        controlFlagsData = (controlFlagsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * This angle (in degrees) is used for controlling the spread when picking a destination position
     * behind the target. A zero spread angle means the destination position will be straight behind the
     * target with no variance. A 90 degree spread angle means the destination position can be up to 45
     * degrees to the left and to the right of the position straight behind the target's view direction.
     */
    @SerializedName("destination_pos_spread_degrees")
    @Expose
    var destinationPosSpreadDegrees: Number? = null

    @SerializedName("destination_position_range")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var destinationPositionRangeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * The range of distances from the target entity within which the goal should look for a position to
     * move the owner entity to.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun destinationPositionRange(value: ValueRange.() -> Unit) {
        destinationPositionRangeData = (destinationPositionRangeData ?: ValueRange()).apply(value)
    }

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
     * Distance in height (in blocks) between the owner entity and the target has to be less than this
     * value when owner checks if it is too close and should move away from the target. This value needs to
     * be bigger than zero for the move away logic to trigger.
     */
    @SerializedName("height_difference_limit")
    @Expose
    var heightDifferenceLimit: Number? = null

    /**
     * Horizontal search distance (in blocks) when searching for a position to move away from target.
     */
    @SerializedName("horizontal_search_distance")
    @Expose
    var horizontalSearchDistance: Number? = null

    /**
     * The speed with which the entity should move to its target position.
     */
    @SerializedName("movement_speed")
    @Expose
    var movementSpeed: Number? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    /**
     * Vertical search distance (in blocks) when searching for a position to move away from target.
     */
    @SerializedName("vertical_search_distance")
    @Expose
    var verticalSearchDistance: Number? = null
}
