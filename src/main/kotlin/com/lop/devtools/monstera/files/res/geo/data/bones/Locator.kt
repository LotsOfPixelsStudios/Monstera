package com.lop.devtools.monstera.files.res.geo.data.bones

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter

/**
 * a point bound to a bone
 *
 * @param offset position of the locator in model space
 * @param rotation rotation of the locator in model space
 * @param ignoreInheritedScale discard the scale inherited from the parent bone
 * @param arrayForm write the locator in the short form `[x, y, z]`, only applies if nothing but [offset] is set
 */
@JsonAdapter(LocatorJsonAdapter::class)
data class Locator(
    @Expose
    var offset: MutableList<Number>? = null,
    @Expose
    var rotation: MutableList<Number>? = null,
    @Expose
    var ignoreInheritedScale: Boolean? = null,
    var arrayForm: Boolean = false
)
