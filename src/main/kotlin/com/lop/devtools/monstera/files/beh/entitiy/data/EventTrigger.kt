package com.lop.devtools.monstera.files.beh.entitiy.data

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile

class EventTrigger : MonsteraRawFile() {
    @SerializedName("event")
    @Expose
    var event: String? = null

    @SerializedName("target")
    @Expose
    var target: Subject? = null

    @SerializedName("filters")
    @Expose
    var filtersData: BehEntityFilter? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun filters(value: BehEntityFilter.() -> Unit) {
        filtersData = (filtersData ?: BehEntityFilter()).apply(value)
    }
}
