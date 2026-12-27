package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class BehTransportItems : MonsteraRawFile() {

    /**
     * When true the mob will wait until a container is not used by other entities before starting to
     * interact with it.
     */
    @SerializedName("allow_simultaneous_interaction")
    @Expose
    var allowSimultaneousInteraction: Boolean? = null

    @SerializedName("allowed_items")
    @Expose
    var allowedItemsData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * A list of item descriptors that are the only items the mob is allowed to transport. If this and
     * "disallowed_items" are both empty, then all items are allowed. If non-empty "disallowed_items" must
     * be empty.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun allowedItems(vararg value: Any) {
        allowedItemsData = (allowedItemsData ?: mutableListOf()).also { it.addAll(value.toList()) }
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

    @SerializedName("destination_container_types")
    @Expose
    var destinationContainerTypesData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * A list of block descriptors that should be a container type to put items in.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun destinationContainerTypes(vararg value: Any) {
        destinationContainerTypesData = (destinationContainerTypesData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("disallowed_items")
    @Expose
    var disallowedItemsData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * A list of item descriptors that are the mob is not allowed to transport. If non-empty
     * "allowed_items" must be empty.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun disallowedItems(vararg value: Any) {
        disallowedItemsData = (disallowedItemsData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * When the mob cannot find a container in which to get or put items, the goal will stop being active
     * for this amount of time in seconds.
     */
    @SerializedName("idle_cooldown")
    @Expose
    var idleCooldown: Number? = null

    /**
     * How long the mob will wait after spawning or getting the goal added before the goal can start.
     */
    @SerializedName("initial_cooldown")
    @Expose
    var initialCooldown: Number? = null

    /**
     * The amount of time in seconds spent interacting with the containers.
     */
    @SerializedName("interaction_time")
    @Expose
    var interactionTime: Number? = null

    /**
     * The maximum stack size that the mob will try to take from a container.
     */
    @SerializedName("max_stack_size")
    @Expose
    var maxStackSize: Number? = null

    /**
     * The maximum number of containers that the mob will try to take/place items from before going on
     * cooldown and starting over.
     */
    @SerializedName("max_visited_containers")
    @Expose
    var maxVisitedContainers: Number? = null

    /**
     * The strategy to use for placing the transported item. Any - always place if there is room, With
     * matching - place if there is a matching item in the container, With matching or empty - like With
     * matching but will also place in empty containers One of: any, with_matching, with_matching_or_empty
     */
    @SerializedName("place_strategy")
    @Expose
    var placeStrategy: String? = null

    @SerializedName("priority")
    @Expose
    var priority: Number? = null

    @SerializedName("search_distance")
    @Expose
    var searchDistanceData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    /**
     * The maximum search distance horizontally and vertically at which to find containers for taking or
     * placing items.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun searchDistance(vararg value: Number) {
        searchDistanceData = (searchDistanceData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    /**
     * The strategy to use for finding source or destination containers. The nearest valid container or a
     * random valid container in range. One of: nearest, random
     */
    @SerializedName("search_strategy")
    @Expose
    var searchStrategy: String? = null

    @SerializedName("source_container_types")
    @Expose
    var sourceContainerTypesData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * A list of block descriptors that should be a container type to get items from.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun sourceContainerTypes(vararg value: Any) {
        sourceContainerTypesData = (sourceContainerTypesData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }
}
