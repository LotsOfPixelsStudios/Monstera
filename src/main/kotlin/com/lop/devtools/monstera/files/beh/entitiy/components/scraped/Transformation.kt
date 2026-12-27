package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class Transformation : MonsteraRawFile() {
    @SerializedName("into")
    @Expose
    var into: String? = null
        
    @SerializedName("transformation_sound")
    @Expose
    var transformationSound: String? = null
        
    @SerializedName("keep_level")
    @Expose
    var keepLevel: Boolean? = null
        
    @SerializedName("drop_equipment")
    @Expose
    var dropEquipment: Boolean? = null
        
    @SerializedName("delay")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var delayData: Delay? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * delay {
     *     value = 15
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun delay(value: Delay.() -> Unit) {
        delayData = (delayData ?: Delay()).apply(value)
    }

    @SerializedName("drop_inventory")
    @Expose
    var dropInventory: Boolean? = null
        
    @SerializedName("preserve_equipment")
    @Expose
    var preserveEquipment: Boolean? = null
        
    @SerializedName("begin_transform_sound")
    @Expose
    var beginTransformSound: String? = null
        
    class Delay : MonsteraRawFile() {
        @SerializedName("value")
        @Expose
        var value: Number? = null
            
    }

    @SerializedName("add")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var addData: Add? = null
        @MonsteraBuildSetter set

    /**
     * List of components to add to the entity after the transformation
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun add(value: Add.() -> Unit) {
        addData = (addData ?: Add()).apply(value)
    }

    /**
     * If this entity is owned by another entity, it should remain owned after transformation.
     */
    @SerializedName("keep_owner")
    @Expose
    var keepOwner: Boolean? = null

    class Add : MonsteraRawFile() {

        @SerializedName("component_groups")
        @Expose
        var componentGroupsData: MutableList<String>? = null
            @MonsteraBuildSetter set

        /**
         * Names of component groups to add
         */
        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun componentGroups(vararg value: String) {
            componentGroupsData = (componentGroupsData ?: mutableListOf()).also { it.addAll(value.toList()) }
        }
    }
}
