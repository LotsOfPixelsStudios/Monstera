package com.lop.devtools.monstera.files.beh.animations

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.files.MonsteraRawFile

open class BehAnimation : MonsteraRawFile() {
    @SerializedName("timeline")
    @Expose
    var timelineData: MutableMap<String, MutableList<String>>? = null
        @MonsteraBuildSetter set

    @SerializedName("animation_length")
    @Expose
    var animLength: Number? = null

    /**
     * true, false or "hold_on_last_frame"
     */
    @SerializedName("loop")
    @Expose
    var loop: Any? = null

    /**
     * how time passes while playing the animation, molang (String or [Molang]),
     * defaults to "query.anim_time + query.delta_time"
     */
    @SerializedName("anim_time_update")
    @Expose
    var animTimeUpdate: Any? = null
        set(value) {
            field = if (value is Molang) value.data else value
        }

    /**
     * seconds to wait before playing the animation, number or molang (String or [Molang])
     */
    @SerializedName("start_delay")
    @Expose
    var startDelay: Any? = null
        set(value) {
            field = if (value is Molang) value.data else value
        }

    /**
     * seconds to wait before looping the animation, number or molang (String or [Molang])
     */
    @SerializedName("loop_delay")
    @Expose
    var loopDelay: Any? = null
        set(value) {
            field = if (value is Molang) value.data else value
        }

    /**
     * 1
     *
     * @sample sampleTimeLine
     */
    @OptIn(MonsteraBuildSetter::class)
    fun timeline(settings: BehAnimTimeline.() -> Unit) {
        timelineData = (timelineData ?: mutableMapOf()).also {
            it.putAll(BehAnimTimeline(it).apply(settings).keyFrameData)
        }
    }

    /**
     * Sample
     */
    private fun sampleTimeLine() {
        timeline {
            keyFrame(0.2f, "/say hello")
            keyFrame(0.1f, "/say test")
        }
    }
}