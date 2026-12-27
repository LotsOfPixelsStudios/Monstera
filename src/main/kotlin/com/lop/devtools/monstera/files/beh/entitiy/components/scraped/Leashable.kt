package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.data.BehEntityFilter
import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject

class Leashable : MonsteraRawFile() {
    @SerializedName("soft_distance")
    @Expose
    var softDistance: Number? = null

    @SerializedName("hard_distance")
    @Expose
    var hardDistance: Number? = null

    @SerializedName("max_distance")
    @Expose
    var maxDistance: Number? = null

    @SerializedName("can_be_stolen")
    @Expose
    var canBeStolen: Boolean? = null

    @SerializedName("on_leash")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onLeashData: OnLeash? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onLeash {
     *     event = minecraft:on_leash
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onLeash(value: OnLeash.() -> Unit) {
        onLeashData = (onLeashData ?: OnLeash()).apply(value)
    }

    @SerializedName("on_unleash")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var onUnleashData: OnUnleash? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * onUnleash {
     *     event = minecraft:on_unleash
     *     target = self
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun onUnleash(value: OnUnleash.() -> Unit) {
        onUnleashData = (onUnleashData ?: OnUnleash()).apply(value)
    }

    class OnLeash : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null


        @SerializedName("target")
        @Expose
        var target: Subject? = null

    }

    class OnUnleash : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    @SerializedName("presets")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var presetsData: MutableList<Presets>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun presets(value: Presets.() -> Unit) {
        presetsData = (presetsData ?: mutableListOf()).also { it.add(Presets().apply(value)) }
    }

    @SerializedName("unleash_on_removal")
    @Expose
    var unleashOnRemoval: Boolean? = null

    class Presets : MonsteraRawFile() {

        @SerializedName("filter")
        @Expose
        var filterData: BehEntityFilter? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun filter(value: BehEntityFilter.() -> Unit) {
            filterData = (filterData ?: BehEntityFilter()).apply(value)
        }

        @SerializedName("hard_distance")
        @Expose
        var hardDistance: Number? = null

        @SerializedName("max_distance")
        @Expose
        var maxDistance: Number? = null

        @SerializedName("soft_distance")
        @Expose
        var softDistance: Number? = null

        @SerializedName("rotation_adjustment")
        @Expose
        var rotationAdjustment: Number? = null

        @SerializedName("spring_type")
        @Expose
        var springType: String? = null
    }
}
