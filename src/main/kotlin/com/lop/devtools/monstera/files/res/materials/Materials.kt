package com.lop.devtools.monstera.files.res.materials

import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraFile
import com.lop.devtools.monstera.addon.api.MonsteraUnsafeMap
import com.lop.devtools.monstera.addon.entity.resource.ResourceEntity
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.getMonsteraLogger

/**
 * this is experimental as there should be only one entity.material file, use Material.modify()
 */
fun Addon.resMaterial(filename: String, data: Materials.() -> Unit) {
    Materials(filename).apply(data).unsafe.build(addon = this)
}

fun ResourceEntity.newMaterial(material: Material, data: MaterialsDef.() -> Unit) =
    unsafeMaterials.newMaterial(material, data)

interface MaterialExtensions {
    infix fun String.extends(data: Material) = Material("$this:${data.name}")
}

class Materials(val fileName: String) : MonsteraFile, MaterialExtensions {
    override val unsafe = Unsafe()
    private fun logger() = getMonsteraLogger("Material")

    companion object {
        private val instances = mutableMapOf<Int, Materials>()

        fun instance(addon: Addon): Materials {
            return instances[addon.hashCode()] ?: Materials("entity").also {
                instances[addon.hashCode()] = it
            }
        }
    }


    inner class Unsafe : MonsteraUnsafeMap {
        val general = mutableMapOf<String, Any>()
        val materialDefs = mutableMapOf<String, MaterialsDef>()

        override fun getData(): MutableMap<String, Any> {
            general.putAll(materialDefs.map { (id, material) -> id to material.unsafe.getData() })
            if (!general.containsKey("version")) {
                logger().error("Build failed, no version found, materials won't be applied!")
            }
            return mutableMapOf("materials" to general)
        }

        fun build(addon: Addon) {
            MonsteraBuilder.legacyBuilder(addon.config.paths.resMaterials, "$fileName.material", getData(), true)
        }
    }

    /**
     * the version, should be always "1.0.0"
     */
    fun version(data: String) {
        unsafe.general["version"] = data
    }

    /**
     * the id of the new material
     *
     * @return the name of the material (not the identifier)
     */
    fun newMaterial(material: Material, data: MaterialsDef.() -> Unit): String {
        if (unsafe.materialDefs.containsKey(material.name)) {
            unsafe.materialDefs[material.name]?.apply(data) ?: logger().error(
                "Invalid state. This should not happen! Material list contained key '$material' but when trying to apply data it was null!"
            )
        } else {
            unsafe.materialDefs[material.name] = MaterialsDef().apply(data)
        }

        return material.name.split(":").first()
    }
}

class MaterialsDef : MonsteraFile, MaterialExtensions {
    override val unsafe = Unsafe()

    inner class Unsafe : MonsteraUnsafeMap {
        val general = mutableMapOf<String, Any>()

        val defines = mutableListOf<String>()
        val removedDefines = mutableListOf<String>()
        val states = mutableListOf<String>()
        val addedStates = mutableListOf<String>()
        val samplerStates = mutableListOf<Map<String, Any>>()
        val vertexFields = mutableListOf<String>()
        val variants = mutableMapOf<String, MaterialsDef>()

        override fun getData(): MutableMap<String, Any> {
            if (defines.isNotEmpty()) {
                general["+defines"] = defines
            }
            if (removedDefines.isNotEmpty()) {
                general["-defines"] = removedDefines
            }
            if (states.isNotEmpty()) {
                general["states"] = states
            }
            if (addedStates.isNotEmpty()) {
                general["+states"] = addedStates
            }
            if (samplerStates.isNotEmpty()) {
                general["+samplerStates"] = samplerStates
            }
            if (vertexFields.isNotEmpty()) {
                general["vertexFields"] = vertexFields.map { mapOf("field" to it) }
            }
            if (variants.isNotEmpty()) {
                general["variants"] = variants.map { (name, variant) -> mapOf(name to variant.unsafe.getData()) }
            }
            return general
        }
    }

    fun defines(vararg enum: String) {
        unsafe.defines.addAll(enum)
    }

    fun defines(vararg enum: MaterialDefinition) {
        unsafe.defines.addAll(enum.map { it.data })
    }

    /**
     * remove defines inherited from the parent material ("-defines")
     */
    fun removeDefines(vararg enum: String) {
        unsafe.removedDefines.addAll(enum)
    }

    /**
     * remove defines inherited from the parent material ("-defines")
     */
    fun removeDefines(vararg enum: MaterialDefinition) {
        unsafe.removedDefines.addAll(enum.map { it.data })
    }

    /**
     * replace the states of the parent material ("states")
     */
    fun states(vararg state: MaterialState) {
        unsafe.states.addAll(state.map { it.data })
    }

    /**
     * add states in addition to the ones of the parent material ("+states")
     */
    fun addStates(vararg state: MaterialState) {
        unsafe.addedStates.addAll(state.map { it.data })
    }

    /**
     * add a sampler state ("+samplerStates")
     *
     * ```
     * samplerState(0, textureWrap = "Repeat")
     * ```
     *
     * @param samplerIndex index of the texture the state applies to
     * @param textureFilter "Point", "Bilinear" or "TexelAA"
     * @param textureWrap "Clamp" or "Repeat"
     */
    fun samplerState(samplerIndex: Int, textureFilter: String? = null, textureWrap: String? = null) {
        val state = mutableMapOf<String, Any>("samplerIndex" to samplerIndex)
        textureFilter?.let { state["textureFilter"] = it }
        textureWrap?.let { state["textureWrap"] = it }
        unsafe.samplerStates.add(state)
    }

    /**
     * @param path like "shaders/entity.vertex"
     */
    fun vertexShader(path: String) {
        unsafe.general["vertexShader"] = path
    }

    /**
     * @param path like "shaders/entity.fragment"
     */
    fun fragmentShader(path: String) {
        unsafe.general["fragmentShader"] = path
    }

    /**
     * @param path like "shaders/entity.geometry"
     */
    fun vrGeometryShader(path: String) {
        unsafe.general["vrGeometryShader"] = path
    }

    /**
     * @param factor like "SourceAlpha" or "One"
     */
    fun blendSrc(factor: String) {
        unsafe.general["blendSrc"] = factor
    }

    /**
     * @param factor like "OneMinusSrcAlpha" or "One"
     */
    fun blendDst(factor: String) {
        unsafe.general["blendDst"] = factor
    }

    /**
     * @param function like "Equal" or "LessEqual"
     */
    fun depthFunc(function: String) {
        unsafe.general["depthFunc"] = function
    }

    /**
     * sets "depthBias" and "depthBiasOGL"
     */
    fun depthBias(bias: Number, ogl: Number? = null) {
        unsafe.general["depthBias"] = bias
        ogl?.let { unsafe.general["depthBiasOGL"] = it }
    }

    /**
     * sets "slopeScaledDepthBias" and "slopeScaledDepthBiasOGL"
     */
    fun slopeScaledDepthBias(bias: Number, ogl: Number? = null) {
        unsafe.general["slopeScaledDepthBias"] = bias
        ogl?.let { unsafe.general["slopeScaledDepthBiasOGL"] = it }
    }

    /**
     * @param mode like "Line"
     */
    fun primitiveMode(mode: String) {
        unsafe.general["primitiveMode"] = mode
    }

    /**
     * @param support like "Both"
     */
    fun msaaSupport(support: String) {
        unsafe.general["msaaSupport"] = support
    }

    /**
     * define a variant of this material, like "skinning"
     */
    fun variant(name: String, data: MaterialsDef.() -> Unit) {
        unsafe.variants.getOrPut(name) { MaterialsDef() }.apply(data)
    }

    @Deprecated("Does nothing without fields, pass the field names")
    fun vertexFields() {
        TODO("Not yet implemented")
    }

    /**
     * @param field like "Position", "Normal", "UV0", "UV1", "Color" or "BoneId0"
     */
    fun vertexFields(vararg field: String) {
        unsafe.vertexFields.addAll(field)
    }
}