@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.res.animations

import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.files.beh.animations.BehAnimTimeline

/**
 * [Molang] objects are written as their expression, everything else is kept as it is
 */
private fun toJsonValue(value: Any): Any = if (value is Molang) value.data else value

fun resAnimation(data: ResAnimation.() -> Unit): MutableMap<String, Any> {
    return ResAnimation().apply(data).getData()
}

class ResAnimation {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
        val animations = ResAnimations()
    }

    var formatVersion: String = "1.8.0"
    fun animations(data: ResAnimations.() -> Unit) {
        unsafe.animations.apply(data)
    }

    fun getData(): MutableMap<String, Any> {
        unsafe.general["format_version"] = formatVersion
        unsafe.general["animations"] = unsafe.animations.getData()
        return unsafe.general
    }
}

class ResAnimations {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
    }

    fun animation(name: String, data: ResAnimData.() -> Unit) {
        unsafe.general[name] = ResAnimData().apply(data).getData()
    }

    fun getData(): MutableMap<String, Any> {
        return unsafe.general
    }
}

class ResAnimData {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
        val bones = ResAnimBones()
        val particleEffects = mutableMapOf<String, Any>()
        val soundEffects = mutableMapOf<String, Any>()
        val timeline = mutableMapOf<String, MutableList<String>>()
    }

    var loop: Any = "hold_on_last_frame"
    var animationLength: Number = 0f

    /**
     * how time passes while playing the animation, molang (String or [Molang]),
     * defaults to "query.anim_time + query.delta_time"
     */
    var animTimeUpdate: Any? = null

    /**
     * how much this animation is blended with the others, number or molang (String or [Molang])
     */
    var blendWeight: Any? = null

    /**
     * reset the bones to the default pose before applying this animation
     */
    var overridePreviousAnimation: Boolean? = null

    /**
     * seconds to wait before playing the animation, number or molang (String or [Molang])
     */
    var startDelay: Any? = null

    /**
     * seconds to wait before looping the animation, number or molang (String or [Molang])
     */
    var loopDelay: Any? = null

    fun bones(data: ResAnimBones.() -> Unit) {
        unsafe.bones.apply(data)
    }

    /**
     * start a particle effect at a point in time, multiple effects can be added to the same time
     *
     * ```
     * particleEffect(0.5, "digging", preEffectScript = "variable.x = 1;")
     * ```
     *
     * @param time in seconds
     * @param effect name of the particle effect as defined in the entity resource definition
     * @param locator name of the locator where the effect should be located
     * @param preEffectScript molang run when the particle emitter is initialized
     * @param bindToActor set to false to spawn the effect in the world without being bound to the actor
     */
    fun particleEffect(
        time: Number,
        effect: String,
        locator: String? = null,
        preEffectScript: String? = null,
        bindToActor: Boolean? = null
    ) {
        val data = mutableMapOf<String, Any>("effect" to effect)
        locator?.let { data["locator"] = it }
        preEffectScript?.let { data["pre_effect_script"] = it }
        bindToActor?.let { data["bind_to_actor"] = it }
        addEffect(unsafe.particleEffects, time, data)
    }

    /**
     * play a sound at a point in time, multiple sounds can be added to the same time
     *
     * @param time in seconds
     * @param effect name of the sound effect as defined in the entity resource definition
     * @param locator name of the locator where the sound should originate from
     */
    fun soundEffect(time: Number, effect: String, locator: String? = null) {
        val data = mutableMapOf<String, Any>("effect" to effect)
        locator?.let { data["locator"] = it }
        addEffect(unsafe.soundEffects, time, data)
    }

    /**
     * run events, commands or molang at points in time
     *
     * ```
     * timeline {
     *     keyFrame(0.5, "variable.pop = 1;")
     * }
     * ```
     */
    fun timeline(data: BehAnimTimeline.() -> Unit) {
        BehAnimTimeline(unsafe.timeline).apply(data)
    }

    private fun addEffect(target: MutableMap<String, Any>, time: Number, effect: Map<String, Any>) {
        val key = time.toString()
        target[key] = when (val current = target[key]) {
            null -> effect
            is List<*> -> current + effect
            else -> listOf(current, effect)
        }
    }

    fun getData(): MutableMap<String, Any> {
        unsafe.general["loop"] = loop
        if(animationLength != 0f)
            unsafe.general["animation_length"] = animationLength
        animTimeUpdate?.let { unsafe.general["anim_time_update"] = toJsonValue(it) }
        blendWeight?.let { unsafe.general["blend_weight"] = toJsonValue(it) }
        overridePreviousAnimation?.let { unsafe.general["override_previous_animation"] = it }
        startDelay?.let { unsafe.general["start_delay"] = toJsonValue(it) }
        loopDelay?.let { unsafe.general["loop_delay"] = toJsonValue(it) }
        if (unsafe.bones.getData().isNotEmpty())
            unsafe.general["bones"] = unsafe.bones.getData()
        if (unsafe.particleEffects.isNotEmpty())
            unsafe.general["particle_effects"] = unsafe.particleEffects
        if (unsafe.soundEffects.isNotEmpty())
            unsafe.general["sound_effects"] = unsafe.soundEffects
        if (unsafe.timeline.isNotEmpty())
            unsafe.general["timeline"] = unsafe.timeline
        return unsafe.general
    }
}

class ResAnimBones {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
    }

    fun bone(name: String, data: ResAnimBone.() -> Unit) {
        unsafe.general[name] = ResAnimBone().apply(data).getData()
    }

    fun getData(): MutableMap<String, Any> {
        return unsafe.general
    }
}

class ResAnimBone {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
        val rotation = ResAnimKeyFrames()
        val position = ResAnimKeyFrames()
        val scale = ResAnimKeyFrames()
    }

    /**
     * set to "entity" to make the bone rotation relative to the entity instead of the parent bone
     */
    var rotationRelativeTo: String? = null

    fun rotation(data: ResAnimKeyFrames.() -> Unit) {
        unsafe.rotation.apply(data)
    }

    /**
     * constant rotation of all axes, without key frames
     */
    fun rotation(value: Number) {
        unsafe.general["rotation"] = value
    }

    /**
     * constant rotation of all axes as molang expression, without key frames
     */
    fun rotation(value: String) {
        unsafe.general["rotation"] = value
    }

    /**
     * constant rotation without key frames, each value can be a number or molang (String or [Molang])
     */
    fun rotation(x: Any, y: Any, z: Any) {
        unsafe.general["rotation"] = listOf(x, y, z).map(::toJsonValue)
    }

    /**
     * rotation applied axis by axis in the given order
     *
     * ```
     * rotationAxes("y" to "180.0 - this", "x" to "query.body_x_rotation")
     * ```
     */
    fun rotationAxes(vararg axes: Pair<String, Any>) {
        unsafe.general["rotation"] = axes.map { (axis, value) -> mapOf(axis to toJsonValue(value)) }
    }

    /**
     * constant position of all axes, without key frames
     */
    fun position(value: Number) {
        unsafe.general["position"] = value
    }

    /**
     * constant position of all axes as molang expression, without key frames
     */
    fun position(value: String) {
        unsafe.general["position"] = value
    }

    /**
     * constant position without key frames, each value can be a number or molang (String or [Molang])
     */
    fun position(x: Any, y: Any, z: Any) {
        unsafe.general["position"] = listOf(x, y, z).map(::toJsonValue)
    }

    /**
     * constant uniform scale, without key frames
     */
    fun scale(value: Number) {
        unsafe.general["scale"] = value
    }

    /**
     * constant uniform scale as molang expression, without key frames
     */
    fun scale(value: String) {
        unsafe.general["scale"] = value
    }

    /**
     * constant scale without key frames, each value can be a number or molang (String or [Molang])
     */
    fun scale(x: Any, y: Any, z: Any) {
        unsafe.general["scale"] = listOf(x, y, z).map(::toJsonValue)
    }

    fun position(data: ResAnimKeyFrames.() -> Unit) {
        unsafe.position.apply(data)
    }

    fun scale(data: ResAnimKeyFrames.() -> Unit) {
        unsafe.scale.apply(data)
    }

    fun getData(): MutableMap<String, Any> {
        if (unsafe.rotation.getData().isNotEmpty())
            unsafe.general["rotation"] = unsafe.rotation.getData()
        if (unsafe.position.getData().isNotEmpty())
            unsafe.general["position"] = unsafe.position.getData()
        if (unsafe.scale.getData().isNotEmpty())
            unsafe.general["scale"] = unsafe.scale.getData()
        rotationRelativeTo?.let { unsafe.general["relative_to"] = mapOf("rotation" to it) }

        return unsafe.general
    }
}

class ResAnimKeyFrames {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
        val keyFrames = arrayListOf<Frame>()
    }

    inner class Frame(
        val time: Number,
        val data: Any
    )

    fun keyFrame(time: Number, data: ResAnimKeyFrame.() -> Unit) {
        keyFrame(time.toString(), data)
    }

    fun keyFrame(time: String, data: ResAnimKeyFrame.() -> Unit) {
        unsafe.keyFrames.add(
            Frame(time.toFloat(), ResAnimKeyFrame().apply(data).getData())
        )
    }

    fun keyFrame(time: String, data: ArrayList<Any>) {
        unsafe.keyFrames.add(
            Frame(time.toFloat(), data.map(::toJsonValue))
        )
    }

    fun keyFrame(time: Number, data: ArrayList<Any>) {
        keyFrame(time.toString(), data)
    }

    fun getData(): MutableMap<String, Any> {
        unsafe.keyFrames.sortBy { it.time.toFloat() }
        unsafe.keyFrames.forEach {
            unsafe.general[it.time.toString()] = it.data
        }
        return unsafe.general
    }
}

class ResAnimKeyFrame {
    val unsafe = Unsafe()

    inner class Unsafe {
        val general = mutableMapOf<String, Any>()
    }

    var post: ArrayList<Any> = arrayListOf()
    var pre: ArrayList<Any> = arrayListOf()
    var lerpMode: String? = null

    fun getData(): MutableMap<String, Any> {
        if (pre.size > 0) {
            val tmp = mutableListOf<Any>()
            pre.forEach {
                try {
                    val data = it.toString().toFloat()
                    tmp.add(data)
                } catch (e: Exception) {
                    tmp.add(toJsonValue(it))
                }
            }
            unsafe.general["pre"] = tmp
        }

        if (post.size > 0){
            val tmp = mutableListOf<Any>()
            post.forEach {
                try {
                    val data = it.toString().toFloat()
                    tmp.add(data)
                } catch (e: Exception) {
                    tmp.add(toJsonValue(it))
                }
            }
            unsafe.general["post"] = tmp
        }
        lerpMode?.let { unsafe.general["lerp_mode"] = it }
        return unsafe.general
    }
}