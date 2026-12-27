package com.lop.devtools.monstera.files.res.materials

/**
 * render states of a material, used in "states" and "+states"
 */
data class MaterialState(val data: String) {
    companion object {
        val BLENDING = MaterialState("Blending")
        val DISABLE_ALPHA_WRITE = MaterialState("DisableAlphaWrite")
        val DISABLE_COLOR_WRITE = MaterialState("DisableColorWrite")
        val DISABLE_CULLING = MaterialState("DisableCulling")
        val DISABLE_DEPTH_WRITE = MaterialState("DisableDepthWrite")
        val ENABLE_ALPHA_TO_COVERAGE = MaterialState("EnableAlphaToCoverage")
    }
}
