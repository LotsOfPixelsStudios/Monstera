package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class FreeCameraControlled : MonsteraRawFile() {

    @SerializedName("backwards_movement_modifier")
    @Expose
    var backwardsMovementModifier: Number? = null

    @SerializedName("strafe_speed_modifier")
    @Expose
    var strafeSpeedModifier: Number? = null
}
