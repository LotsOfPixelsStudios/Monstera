package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject
import com.lop.devtools.monstera.files.beh.entitiy.data.ValueRange

class Timer : MonsteraRawFile() {
    @SerializedName("looping")
    @Expose
    var looping: Boolean? = null

    @SerializedName("time")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var timeData: ValueRange? = null
        @MonsteraBuildSetter set

    /**
     * fixed time in seconds, shorthand for a [time] range where min and max are the same
     *
     * The time is written as an object (`{ "min": 3, "max": 3 }`), as required by entity format version 1.26.70.
     * If an older format version needs the plain number, use `additionalKeys = mapOf("time" to 3)`
     */
    @OptIn(MonsteraBuildSetter::class)
    var time: Number?
        get() = timeData?.min
        set(value) {
            timeData = value?.let {
                ValueRange().apply {
                    min = it
                    max = it
                }
            }
        }

    /**
     * time range in seconds
     *
     * ```
     * time {
     *     min = 1
     *     max = 3
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun time(value: ValueRange.() -> Unit) {
        timeData = (timeData ?: ValueRange()).apply(value)
    }

    @SerializedName("time_down_event")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var timeDownEventData: TimeDownEvent? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * timeDownEvent {
     *     event = pickup_item_delay_complete
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun timeDownEvent(value: TimeDownEvent.() -> Unit) {
        timeDownEventData = (timeDownEventData ?: TimeDownEvent()).apply(value)
    }

    @SerializedName("randomInterval")
    @Expose
    var randomInterval: Boolean? = null


    @SerializedName("random_time_choices")
    @Expose
    @JsonAdapter(MonsteraListFileTypeAdapter::class)
    var randomTimeChoicesData: MutableList<RandomTimeChoices>? = null
        @MonsteraBuildSetter set

    /**
     *
     * ```
     * randomTimeChoices {
     *     weight = 50
     *     value = 2400
     * }
     *```
     */
    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun randomTimeChoices(value: RandomTimeChoices.() -> Unit) {
        randomTimeChoicesData =
            (randomTimeChoicesData ?: mutableListOf()).also { it.add(RandomTimeChoices().apply(value)) }
    }

    class TimeDownEvent : MonsteraRawFile() {
        @SerializedName("event")
        @Expose
        var event: String? = null

        @SerializedName("target")
        @Expose
        var target: Subject? = null
    }

    class RandomTimeChoices : MonsteraRawFile() {
        @SerializedName("weight")
        @Expose
        var weight: Number? = null

        @SerializedName("value")
        @Expose
        var value: Number? = null
    }
}
