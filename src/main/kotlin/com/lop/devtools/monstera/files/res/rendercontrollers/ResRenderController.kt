@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.res.rendercontrollers

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.addon.molang.Query
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import java.awt.Color

@OptIn(MonsteraBuildSetter::class)
open class ResRenderController : MonsteraRawFile() {
    @SerializedName("textures")
    @Expose
    var texturesData: MutableList<String>? = null
        @MonsteraBuildSetter set

    /**
     * @param texture like "Texture.default" or Array.<namespace>[<query>]
     */
    @OptIn(MonsteraBuildSetter::class)
    fun texture(texture: String = "Texture.default", uniqe: Boolean = true) {
        texturesData = (texturesData ?: mutableListOf()).apply {
            if(!uniqe || !contains(texture))
                add(texture)
        }
    }

    @SerializedName("geometry")
    @Expose
    var geometry: String? = null

    /**
     * @param geometry like "Geometry.default" or Array.<namespace>[<query>]
     */
    @Deprecated("Use field", ReplaceWith("this.geometry = geometry"))
    fun geometry(geometry: String = "Geometry.default") {
        this.geometry = geometry
    }

    @SerializedName("materials")
    @Expose
    var materialsData: MutableList<MutableMap<String, String>>? = null
        @MonsteraBuildSetter set

    /**
     * 1
     */
    fun materials(material: String = "Material.default") {
        materialsData = (materialsData ?: mutableListOf()).apply {
            add(mutableMapOf("*" to material))
        }
    }

    fun material(applyTo: String, material: String) {
        materialsData = (materialsData ?: mutableListOf()).apply {
            add(mutableMapOf(applyTo to material))
        }
    }

    @SerializedName("arrays")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var arraysData: ResRenderControllerArrays? = null
        @MonsteraBuildSetter set

    /**
     * Define multiple Textures or Geometries
     */
    fun arrays(data: ResRenderControllerArrays.() -> Unit) {
        arraysData = (arraysData ?: ResRenderControllerArrays(this)).apply(data)
    }

    @SerializedName("uv_anim")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var uvAnimData: ResRenConUvAnim? = null
        @MonsteraBuildSetter set

    fun uvAnim(data: ResRenConUvAnim.() -> Unit) {
        uvAnimData = (uvAnimData ?: ResRenConUvAnim()).apply(data)
    }

    @SerializedName("on_fire_color")
    @Expose
    var onFireColorData: MutableMap<String, Number>? = null
        @MonsteraBuildSetter set

    /**
     * 0..1
     *
     * @param r: 0.0f to 1.0f
     * @param g: 0.0f to 1.0f
     * @param b: 0.0f to 1.0f
     * @param a: 0.0f to 1.0f
     */
    fun onFireColor(r: Number, g: Number, b: Number, a: Number) {
        onFireColorData = mutableMapOf(
            "r" to r,
            "g" to g,
            "b" to b,
            "a" to a
        )
    }

    /**
     * 0..1
     *
     * @param color a java.awt.Color to choose from
     */
    fun onFireColor(color: Color) {
        onFireColor(
            color.red   / 255.0,
            color.green / 255.0,
            color.blue  / 255.0,
            color.alpha / 255.0
        )
    }


    @SerializedName("is_hurt_color")
    @Expose
    var isHurtColorData: MutableMap<String, Number>? = null
        @MonsteraBuildSetter set

    /**
     * 0..1
     *
     * @param r 0.0f to 1.0f
     * @param g 0.0f to 1.0f
     * @param b 0.0f to 1.0f
     * @param a 0.0f to 1.0f
     *
     * ```
     * onHurtColor(0.2f, 0.1f, 0.8f, 0.5f)
     * ```
     */
    fun onHurtColor(r: Number, g: Number, b: Number, a: Number) {
        isHurtColorData = mutableMapOf(
            "r" to r,
            "g" to g,
            "b" to b,
            "a" to a
        )
    }

    /**
     * 0..1
     *
     * @param color a java.awt.Color to choose from
     */
    fun onHurtColor(color: Color) {
        onHurtColor(
            color.red   / 255.0,
            color.green / 255.0,
            color.blue  / 255.0,
            color.alpha / 255.0
        )
    }


    /**
     * same as [onFireColor] but each channel can be a molang expression, use "this" to keep the current value
     *
     * note: reading [onFireColorData] values as Number will fail if set by this function
     */
    fun onFireColor(r: String, g: String, b: String, a: String) {
        onFireColorData = expressionColor(r, g, b, a)
    }

    /**
     * same as [onHurtColor] but each channel can be a molang expression, use "this" to keep the current value
     *
     * ```
     * onHurtColor("this", "this", "this", "query.death_ticks > 1.0 ? variable.death_alpha : this")
     * ```
     *
     * note: reading [isHurtColorData] values as Number will fail if set by this function
     */
    fun onHurtColor(r: String, g: String, b: String, a: String) {
        isHurtColorData = expressionColor(r, g, b, a)
    }

    //the public map types are kept for backwards compatibility, gson serializes the values by their runtime type
    @Suppress("UNCHECKED_CAST")
    private fun expressionColor(r: String, g: String, b: String, a: String): MutableMap<String, Number> =
        mutableMapOf<String, Any>("r" to r, "g" to g, "b" to b, "a" to a) as MutableMap<String, Number>

    @SerializedName("color")
    @Expose
    var colorData: MutableMap<String, Any>? = null
        @MonsteraBuildSetter set

    /**
     * the color the model is tinted with, 0..1
     *
     * @param r 0.0f to 1.0f
     * @param g 0.0f to 1.0f
     * @param b 0.0f to 1.0f
     * @param a 0.0f to 1.0f
     */
    fun color(r: Number, g: Number, b: Number, a: Number) {
        colorData = mutableMapOf("r" to r, "g" to g, "b" to b, "a" to a)
    }

    /**
     * the color the model is tinted with, each channel can be a molang expression
     *
     * ```
     * color(
     *     "query.armor_color_slot(4, 0)",
     *     "query.armor_color_slot(4, 1)",
     *     "query.armor_color_slot(4, 2)",
     *     "query.armor_color_slot(4, 3)"
     * )
     * ```
     */
    fun color(r: String, g: String, b: String, a: String) {
        colorData = mutableMapOf("r" to r, "g" to g, "b" to b, "a" to a)
    }

    /**
     * the color the model is tinted with
     *
     * @param color a java.awt.Color to choose from
     */
    fun color(color: Color) {
        color(
            color.red   / 255.0,
            color.green / 255.0,
            color.blue  / 255.0,
            color.alpha / 255.0
        )
    }

    /**
     * render the model without any lighting applied
     */
    @SerializedName("ignore_lighting")
    @Expose
    var ignoreLighting: Boolean? = null

    @SerializedName("filter_lighting")
    @Expose
    var filterLighting: Boolean? = null

    /**
     * factor the light color is multiplied with, e.g. 1.8 for a brighter model
     */
    @SerializedName("light_color_multiplier")
    @Expose
    var lightColorMultiplier: Number? = null

    @SerializedName("rebuild_animation_matrices")
    @Expose
    var rebuildAnimationMatrices: Boolean? = null

    @SerializedName("part_visibility")
    @Expose
    var partVisibilityData: MutableList<MutableMap<String, Any>>? = null
        @MonsteraBuildSetter set

    /**
     * show or hide bones of the geometry, later entries override earlier ones
     *
     * ```
     * partVisibility("*", false)
     * partVisibility("head", "query.is_saddled")
     * ```
     *
     * @param part name of the bone, "*" can be used as wildcard
     */
    fun partVisibility(part: String, visible: Boolean) {
        addPartVisibility(part, visible)
    }

    /**
     * @param part name of the bone, "*" can be used as wildcard
     * @param condition molang expression, the part is visible if it evaluates to true
     */
    fun partVisibility(part: String, condition: String) {
        addPartVisibility(part, condition)
    }

    /**
     * @param part name of the bone, "*" can be used as wildcard
     * @param condition molang expression, the part is visible if it evaluates to true
     */
    fun partVisibility(part: String, condition: Molang) {
        addPartVisibility(part, condition.data)
    }

    private fun addPartVisibility(part: String, value: Any) {
        partVisibilityData = (partVisibilityData ?: mutableListOf()).apply {
            add(mutableMapOf(part to value))
        }
    }

    @SerializedName("overlay_color")
    @Expose
    var overlayColorData: MutableMap<String, String>? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * overlayColor(
     *       "variable.is_invulnerable ? 1.0 : this",
     *       "variable.is_invulnerable ? 1.0 : this",
     *       "variable.is_invulnerable ? 1.0 : this",
     *       "variable.is_invulnerable ? query.overlay_alpha : this"
     * )
     * ```
     *
     * @param r: "0.0" to "1.0", query can be attached
     * @param g: "0.0" to "1.0", query can be attached
     * @param b: "0.0" to "1.0", query can be attached
     * @param a: "0.0" to "1.0", query can be attached
     */
    fun overlayColor(r: String, g: String, b: String, a: String) {
        overlayColorData = mutableMapOf(
            "r" to r,
            "g" to g,
            "b" to b,
            "a" to a
        )
    }

    /**
     * 0..1, see [overlayColor] for the usage of queries
     */
    fun overlayColor(r: Number, g: Number, b: Number, a: Number) {
        overlayColor(r.toString(), g.toString(), b.toString(), a.toString())
    }

    /**
     * 0..1
     *
     * @param color a java.awt.Color to choose from
     */
    fun overlayColor(color: Color) {
        overlayColor(
            (color.red   / 255.0).toString(),
            (color.green / 255.0).toString(),
            (color.blue  / 255.0).toString(),
            (color.alpha / 255.0).toString()
        )
    }

    private fun sampleTextures() {
        arrays {
            textures("variants", Query.variant.toString()) {
                add("var1")
                add("var2")
                addAll(arrayListOf("var3", "var4"))
            }
        }
    }

    private fun sampleGeo() {
        arrays {
            geometries("variants", Query.variant.toString()) {
                add("var1")
                add("var2")
                addAll(arrayListOf("var3", "var4"))
            }
        }
    }
}