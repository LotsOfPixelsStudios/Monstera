package com.lop.devtools.monstera.files.beh.entitiy.components.scraped

import com.google.gson.annotations.JsonAdapter
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.beh.entitiy.components.Components

class Offspring : MonsteraRawFile() {

    @SerializedName("blend_attributes")
    @Expose
    var blendAttributes: Boolean? = null

    @SerializedName("inherit_tamed")
    @Expose
    var inheritTamed: Boolean? = null

    @SerializedName("mutation_factor")
    @Expose
    var mutationFactor: MutableMap<String, Any>? = null

    @SerializedName("mutation_strategy")
    @Expose
    var mutationStrategy: String? = null

    @SerializedName("offspring_pairs")
    @Expose
    var offspringPairs: MutableMap<String, Any>? = null

    @SerializedName("parent_centric_attribute_blending")
    @Expose
    var parentCentricAttributeBlendingData: MutableList<String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun parentCentricAttributeBlending(vararg value: String) {
        parentCentricAttributeBlendingData = (parentCentricAttributeBlendingData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("property_inheritance")
    @Expose
    var propertyInheritance: MutableMap<String, Any>? = null

    @SerializedName("random_extra_variant_mutation_interval")
    @Expose
    var randomExtraVariantMutationIntervalData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun randomExtraVariantMutationInterval(vararg value: Number) {
        randomExtraVariantMutationIntervalData = (randomExtraVariantMutationIntervalData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("random_variant_mutation_interval")
    @Expose
    var randomVariantMutationIntervalData: MutableList<Number>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun randomVariantMutationInterval(vararg value: Number) {
        randomVariantMutationIntervalData = (randomVariantMutationIntervalData ?: mutableListOf()).also { it.addAll(value.toList()) }
    }

    @SerializedName("combine_parent_colors")
    @Expose
    var combineParentColors: Boolean? = null

    @SerializedName("deny_parents_variant")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var denyParentsVariantData: DenyParentsVariant? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    @Components.VanillaComponentMarker
    fun denyParentsVariant(value: DenyParentsVariant.() -> Unit) {
        denyParentsVariantData = (denyParentsVariantData ?: DenyParentsVariant()).apply(value)
    }

    class DenyParentsVariant : MonsteraRawFile() {

        @SerializedName("chance")
        @Expose
        var chance: Number? = null

        @SerializedName("max_variant")
        @Expose
        var maxVariant: Number? = null

        @SerializedName("min_variant")
        @Expose
        var minVariant: Number? = null
    }
}
