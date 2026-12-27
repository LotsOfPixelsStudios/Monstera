package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class BehGoAndGiveItemsToNoteblock : MonsteraRawFile() {
    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("run_speed")
    @Expose
    var runSpeed: Number? = null

    @SerializedName("throw_sound")
    @Expose
    var throwSound: String? = null

    @SerializedName("on_item_throw")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var onItemThrowData: MutableList<OnItemThrow>? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onItemThrow {
     *     event = pickup_item_delay
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onItemThrow(value: OnItemThrow.() -> Unit) {
        onItemThrowData = (onItemThrowData ?: mutableListOf()).also { it.add(OnItemThrow().apply(value)) }
    }

    class OnItemThrow : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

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
     * Sets the time an entity should continue delivering items to a noteblock after hearing it.
     */
    @SerializedName("listen_time")
    @Expose
    var listenTime: Number? = null

    /**
     * Sets the desired distance to be reached before throwing the items towards the block.
     */
    @SerializedName("reach_block_distance")
    @Expose
    var reachBlockDistance: Number? = null

    /**
     * Sets the throw force.
     */
    @SerializedName("throw_force")
    @Expose
    var throwForce: Number? = null

    /**
     * Sets the vertical throw multiplier that is applied on top of the throw force in the vertical
     * direction.
     */
    @SerializedName("vertical_throw_mul")
    @Expose
    var verticalThrowMul: Number? = null
}
