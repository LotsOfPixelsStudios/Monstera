package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.MonsteraRawFile

class JumpDynamic : MonsteraRawFile() {
    @SerializedName("fast_skip_data")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var fastSkipDataData: FastSkipData? = null
        @MonsteraBuildSetter set

    /**
     * The jump data used for the fast skip.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun fastSkipData(value: FastSkipData.() -> Unit) {
        fastSkipDataData = (fastSkipDataData ?: FastSkipData()).apply(value)
    }

    @SerializedName("regular_skip_data")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var regularSkipDataData: RegularSkipData? = null
        @MonsteraBuildSetter set

    /**
     * The jump data used for the regular skip.
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun regularSkipData(value: RegularSkipData.() -> Unit) {
        regularSkipDataData = (regularSkipDataData ?: RegularSkipData()).apply(value)
    }

    class FastSkipData : MonsteraRawFile() {

        /**
         * Duration of the jump animation.
         */
        @SerializedName("animation_duration")
        @Expose
        var animationDuration: Number? = null

        /**
         * The multiplier applied to horizontal velocity when jumping.
         */
        @SerializedName("distance_scale")
        @Expose
        var distanceScale: Number? = null

        /**
         * The force applied vertically when jumping.
         */
        @SerializedName("height")
        @Expose
        var height: Number? = null

        /**
         * Amount of ticks between sequential jumps.
         */
        @SerializedName("jump_delay")
        @Expose
        var jumpDelay: Number? = null
    }

    class RegularSkipData : MonsteraRawFile() {

        /**
         * Duration of the jump animation.
         */
        @SerializedName("animation_duration")
        @Expose
        var animationDuration: Number? = null

        /**
         * The multiplier applied to horizontal velocity when jumping.
         */
        @SerializedName("distance_scale")
        @Expose
        var distanceScale: Number? = null

        /**
         * The force applied vertically when jumping.
         */
        @SerializedName("height")
        @Expose
        var height: Number? = null

        /**
         * Amount of ticks between sequential jumps.
         */
        @SerializedName("jump_delay")
        @Expose
        var jumpDelay: Number? = null
    }
}
