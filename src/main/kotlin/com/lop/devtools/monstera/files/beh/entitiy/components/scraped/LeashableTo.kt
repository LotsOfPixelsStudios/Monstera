package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class LeashableTo : MonsteraRawFile() {

    @SerializedName("can_retrieve_from")
    @Expose
    var canRetrieveFrom: Boolean? = null

    @SerializedName("unleash_on_removal")
    @Expose
    var unleashOnRemoval: Boolean? = null
}
