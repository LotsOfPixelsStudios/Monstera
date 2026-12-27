package com.lop.devtools.monstera.files.res.entities.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.addon.molang.Query
import com.lop.devtools.monstera.files.MonsteraRawFile

class ResEntityScripts : MonsteraRawFile() {
    @SerializedName("animate")
    @Expose
    var animateData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    /**
     * animate a animation controller
     */
    @OptIn(MonsteraBuildSetter::class)
    fun animate(animationRef: String, condition: Molang = Query.True) {
        animateData = (animateData ?: mutableListOf()).apply {
            if (condition == Query.True)
                add(animationRef)
            else
                add(mutableMapOf(animationRef to condition.data))
        }
    }

    @SerializedName("initialize")
    @Expose
    var initializeData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun initializeEntry(entry: String) {
        initializeData = (initializeData ?: mutableListOf()).apply {
            add(entry)
        }
    }

    @SerializedName("pre_animation")
    @Expose
    var preAnimationData: MutableList<Any>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun preAnimationEntry(entry: String) {
        preAnimationData = (preAnimationData ?: mutableListOf()).apply {
            add(entry)
        }
    }

    /**
     * scales the whole entity, molang expression
     */
    @SerializedName("scale")
    @Expose
    var scale: String? = null

    @SerializedName("scaleX")
    @Expose
    var scaleX: Any? = null

    @SerializedName("scaleY")
    @Expose
    var scaleY: Any? = null

    @SerializedName("scaleZ")
    @Expose
    var scaleZ: Any? = null

    /**
     * molang expression, the held items are not rendered while it evaluates to true
     *
     * ```
     * hideHeldItems = "variable.has_absorbed_tnt"
     * ```
     */
    @SerializedName("hide_held_items")
    @Expose
    var hideHeldItems: String? = null

    /**
     * molang expression, keeps updating effects (particles, sounds) while the entity is not on screen
     *
     * ```
     * shouldUpdateEffectsOffscreen = "1.0"
     * ```
     */
    @SerializedName("should_update_effects_offscreen")
    @Expose
    var shouldUpdateEffectsOffscreen: String? = null

    /**
     * molang expression, keeps updating bones and effects while the entity is not on screen
     *
     * ```
     * shouldUpdateBonesAndEffectsOffscreen = "1.0"
     * ```
     */
    @SerializedName("should_update_bones_and_effects_offscreen")
    @Expose
    var shouldUpdateBonesAndEffectsOffscreen: String? = null

    @SerializedName("variables")
    @Expose
    var variablesData: MutableMap<String, String>? = null
        @MonsteraBuildSetter set

    /**
     * sets the accessibility of a variable, e.g. to make it readable by attachables, can be called multiple times
     *
     * ```
     * variable("variable.attack_time")
     * ```
     *
     * @param name full name of the variable
     * @param access accessibility of the variable
     */
    @OptIn(MonsteraBuildSetter::class)
    fun variable(name: String, access: String = "public") {
        variablesData = (variablesData ?: mutableMapOf()).apply {
            put(name, access)
        }
    }
}