package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.files.MonsteraRawFile

class DashAction : MonsteraRawFile() {

    /**
     * Whether the entity can dash underwater
     */
    @SerializedName("can_dash_underwater")
    @Expose
    var canDashUnderwater: Boolean? = null

    /**
     * The dash cooldown in seconds
     */
    @SerializedName("cooldown_time")
    @Expose
    var cooldownTime: Number? = null

    /**
     * Should the momentum be applied in the direction of the 'entity' or 'passenger'. When 'entity' is
     * used the momentum is applied horizontally according to the direction the entity is looking, using
     * only the entity's yaw. When 'passenger' is used the momentum will be applied in the direction the
     * controlling passenger is looking, using the passenger's pitch and yaw. One of: entity, passenger
     */
    @SerializedName("direction")
    @Expose
    var direction: String? = null

    /**
     * Horizontal momentum of the dash.
     */
    @SerializedName("horizontal_momentum")
    @Expose
    var horizontalMomentum: Number? = null

    /**
     * Vertical momentum of the dash.
     */
    @SerializedName("vertical_momentum")
    @Expose
    var verticalMomentum: Number? = null
}
