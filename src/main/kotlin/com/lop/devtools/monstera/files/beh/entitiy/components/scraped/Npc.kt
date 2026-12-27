package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class Npc : MonsteraRawFile() {

    @SerializedName("npc_data")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var npcDataData: NpcData? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun npcData(value: NpcData.() -> Unit) {
        npcDataData = (npcDataData ?: NpcData()).apply(value)
    }

    class NpcData : MonsteraRawFile() {

        @SerializedName("picker_offsets")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var pickerOffsetsData: PickerOffsets? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun pickerOffsets(value: PickerOffsets.() -> Unit) {
            pickerOffsetsData = (pickerOffsetsData ?: PickerOffsets()).apply(value)
        }

        @SerializedName("portrait_offsets")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var portraitOffsetsData: PortraitOffsets? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun portraitOffsets(value: PortraitOffsets.() -> Unit) {
            portraitOffsetsData = (portraitOffsetsData ?: PortraitOffsets()).apply(value)
        }

        @SerializedName("skin_list")
        @Expose
        @JsonAdapter(MonsteraListFileTypeAdapter::class)
        var skinListData: MutableList<SkinList>? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        @Components.VanillaComponentMarker
        fun skinList(value: SkinList.() -> Unit) {
            skinListData = (skinListData ?: mutableListOf()).also { it.add(SkinList().apply(value)) }
        }

        class PickerOffsets : MonsteraRawFile() {

            @SerializedName("scale")
            @Expose
            var scaleData: MutableList<Number>? = null
                @MonsteraBuildSetter set

            @OptIn(MonsteraBuildSetter::class)
            @Components.VanillaComponentMarker
            fun scale(vararg value: Number) {
                scaleData = (scaleData ?: mutableListOf()).also { it.addAll(value.toList()) }
            }

            @SerializedName("translate")
            @Expose
            var translateData: MutableList<Number>? = null
                @MonsteraBuildSetter set

            @OptIn(MonsteraBuildSetter::class)
            @Components.VanillaComponentMarker
            fun translate(vararg value: Number) {
                translateData = (translateData ?: mutableListOf()).also { it.addAll(value.toList()) }
            }
        }

        class PortraitOffsets : MonsteraRawFile() {

            @SerializedName("scale")
            @Expose
            var scaleData: MutableList<Number>? = null
                @MonsteraBuildSetter set

            @OptIn(MonsteraBuildSetter::class)
            @Components.VanillaComponentMarker
            fun scale(vararg value: Number) {
                scaleData = (scaleData ?: mutableListOf()).also { it.addAll(value.toList()) }
            }

            @SerializedName("translate")
            @Expose
            var translateData: MutableList<Number>? = null
                @MonsteraBuildSetter set

            @OptIn(MonsteraBuildSetter::class)
            @Components.VanillaComponentMarker
            fun translate(vararg value: Number) {
                translateData = (translateData ?: mutableListOf()).also { it.addAll(value.toList()) }
            }
        }

        class SkinList : MonsteraRawFile() {

            @SerializedName("variant")
            @Expose
            var variant: Number? = null
        }
    }
}
