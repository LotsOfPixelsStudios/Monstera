package com.lop.devtools.monstera.files.beh.blocks.components

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter

class MaterialInstance {
    val materialSettingsSite = mutableMapOf<String, MaterialSettings>()

    fun all(settings: MaterialSettings.() -> Unit) {
        instance("*", settings)
    }

    /**
     * settings for a face (`up`, `down`, `north`, `south`, `east`, `west`) or a material instance of the geometry
     *
     * ```
     * instance("up") {
     *     texture = "texture_name"
     * }
     * ```
     */
    fun instance(name: String, settings: MaterialSettings.() -> Unit) {
        materialSettingsSite.getOrPut(name) { MaterialSettings() }.apply(settings)
    }

    /**
     * reuse the settings of another instance
     *
     * ```
     * reference("north", "up")
     * ```
     */
    fun reference(name: String, target: String) {
        materialSettingsSite[name] = MaterialSettings().also { it.reference = target }
    }
}

class MaterialSettings {
    /**
     * if set, the instance is written as name of the referenced instance, all other settings are ignored
     */
    var reference: String? = null

    @SerializedName("texture")
    @Expose
    var texture: String? = null

    @SerializedName("render_method")
    @Expose
    var renderMethod: RenderMethod? = null

    @SerializedName("ambient_occlusion")
    @Expose
    var ambientOcclusionData: Any? = null
        @MonsteraBuildSetter set

    /**
     * boolean form, newer format versions expect a number, see [ambientOcclusionExponent]
     */
    var ambientOcclusion: Boolean?
        get() = ambientOcclusionData as? Boolean
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            ambientOcclusionData = value
        }

    /**
     * exponent applied to the ambient occlusion value, 0 to 10
     */
    var ambientOcclusionExponent: Number?
        get() = ambientOcclusionData as? Number
        @OptIn(MonsteraBuildSetter::class)
        set(value) {
            ambientOcclusionData = value
        }

    @SerializedName("face_dimming")
    @Expose
    var faceDimming: Boolean? = null

    /**
     * randomize the uvs of the faces
     */
    @SerializedName("isotropic")
    @Expose
    var isotropic: Boolean? = null

    @SerializedName("tint_method")
    @Expose
    var tintMethod: TintMethod? = null

    /**
     * multiply the tint by the alpha channel, requires a [tintMethod] and [RenderMethod.OPAQUE]
     */
    @SerializedName("alpha_masked_tint")
    @Expose
    var alphaMaskedTint: Boolean? = null

    enum class RenderMethod(val s: String) {
        @SerializedName("opaque")
        OPAQUE("opaque"),
        @SerializedName("double_sided")
        DOUBLE_SIDED("double_sided"),
        @SerializedName("alpha_test")
        ALPHA_TEST("alpha_test"),
        @SerializedName("blend")
        BLEND("blend"),
        @SerializedName("alpha_test_single_sided")
        ALPHA_TEST_SINGLE_SIDED("alpha_test_single_sided"),
        @SerializedName("blend_to_opaque")
        BLEND_TO_OPAQUE("blend_to_opaque"),
        @SerializedName("alpha_test_to_opaque")
        ALPHA_TEST_TO_OPAQUE("alpha_test_to_opaque"),
        @SerializedName("alpha_test_single_sided_to_opaque")
        ALPHA_TEST_SINGLE_SIDED_TO_OPAQUE("alpha_test_single_sided_to_opaque");

        override fun toString(): String {
            return s
        }
    }
}
