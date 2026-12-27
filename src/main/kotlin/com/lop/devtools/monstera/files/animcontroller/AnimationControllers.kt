@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.animcontroller

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.addon.api.MonsteraExperimental
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.addon.molang.Query
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraListFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraMapFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.sanitiseFilename
import com.lop.devtools.monstera.getMonsteraLogger
import java.nio.file.Path

class AnimationControllers : MonsteraBuildableFile, MonsteraRawFile() {
    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        if (animationControllersData.isEmpty())
            return Result.failure(Error("Animation Controller Data is empty, building does nothing!"))

        if (path == null)
            error("path may not be null! can't build anim controller when not clear if beh or res.")

        val target = MonsteraBuilder.buildTo(path, sanitiseFilename(filename, "json"), this)
        return Result.success(target)
    }

    /**
     * returns true if no controller was defined
     */
    fun isEmpty() = animationControllersData.isEmpty()

    @SerializedName("format_version")
    @Expose
    var formatVersion: String = "1.10.0"

    @SerializedName("animation_controllers")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var animationControllersData: MutableMap<String, Controller> = mutableMapOf()
        @MonsteraBuildSetter set

    /**
     * adds an anim controller
     *
     * ```
     * animController("controller.animation.pig.walk_controller") {
     *     initialState = "default"
     *     state("default") { ... }
     * }
     * ```
     *
     * @param name should contain the fully qualified name like: controller.animation.pig.walk_controller
     */
    fun animController(name: String, data: Controller.() -> Unit) {
        animationControllersData[name]?.apply(data) ?: run {
            animationControllersData.put(name, Controller().apply(data))
        }
    }

    open class Controller : MonsteraRawFile() {
        @SerializedName("initial_state")
        @Expose
        var initialState: String? = null

        @SerializedName("states")
        @Expose
        @JsonAdapter(MonsteraMapFileTypeAdapter::class)
        var statesData: MutableMap<String, State>? = null

        fun state(name: String, data: State.() -> Unit) {
            statesData = (statesData ?: mutableMapOf()).apply {
                //check if a state with this name already exists and apply if it does
                get(name)?.apply(data) ?: run {
                    //if missing create a mew state amd apply
                    put(name, State().apply(data))
                }
            }
        }

        /**
         * initialize variables to use in transitions, onEntry & onExit
         *
         * Note: this is a "legacy" feature it might work to just initialize the variables yourself, this is just a fallback
         * option to create the states that try to initialize the variables
         *
         * ```
         * variables {
         *      set("my_var", Query.bodyYRotation(1))
         *      set("my_var", "5")
         *      set(Variable.new("my_var" to Query.headXRotation(2)))
         * }
         * ```
         */
        @MonsteraExperimental
        fun variables(data: VariableApi.() -> Unit) {
            if (initialState == null) {
                getMonsteraLogger(this::class.simpleName ?: "Animation Controller")
                    .warn("Variable initialisation 'variable { ... }' is only possible after 'initialState' is set!")
            }

            val vars = VariableApi().apply(data).variables
            val normalIni = initialState ?: "default"

            state("variable_init") {
                onEntry = vars
                transition("variable_init_2", Query.True)
            }
            state("variable_init_2") {
                onEntry = vars
                transition(normalIni, Query.True)
            }

            initialState = "variable_init"
        }
    }

    open class State : MonsteraRawFile() {

        /**
         * resource pack only!
         */
        @SerializedName("blend_transition")
        @Expose
        var blendTransition: Number? = null

        /**
         * resource pack only!
         *
         * blend rotations over the shortest path while transitioning
         */
        @SerializedName("blend_via_shortest_path")
        @Expose
        var blendViaShortestPath: Boolean? = null

        /**
         * resource pack only!
         */
        @SerializedName("particle_effects")
        @Expose
        @JsonAdapter(MonsteraListFileTypeAdapter::class)
        var particleEffectsData: MutableList<ParticleEffect>? = null
            @MonsteraBuildSetter set

        /**
         * resource pack only!
         */
        @SerializedName("sound_effects")
        @Expose
        @JsonAdapter(MonsteraListFileTypeAdapter::class)
        var soundEffectsData: MutableList<SoundEffect>? = null
            @MonsteraBuildSetter set

        @SerializedName("variables")
        @Expose
        @JsonAdapter(MonsteraMapFileTypeAdapter::class)
        var variablesData: MutableMap<String, StateVariable>? = null
            @MonsteraBuildSetter set

        /**
         * resource pack only!
         *
         * start a particle effect when entering the state, it is terminated when the state is exited
         *
         * ```
         * particleEffect("bubbles") {
         *     locator = "bubble_particle_emitter"
         * }
         * ```
         *
         * @param effect name of the particle effect as defined in the entity resource definition
         */
        @OptIn(MonsteraBuildSetter::class)
        fun particleEffect(effect: String, data: ParticleEffect.() -> Unit = {}) {
            particleEffectsData = (particleEffectsData ?: mutableListOf()).apply {
                add(ParticleEffect(effect).apply(data))
            }
        }

        /**
         * resource pack only!
         *
         * play a sound when entering the state
         *
         * @param effect name of the sound effect as defined in the entity resource definition
         */
        @OptIn(MonsteraBuildSetter::class)
        fun soundEffect(effect: String, data: SoundEffect.() -> Unit = {}) {
            soundEffectsData = (soundEffectsData ?: mutableListOf()).apply {
                add(SoundEffect(effect).apply(data))
            }
        }

        /**
         * define a variable which only exists while this state is processed
         *
         * ```
         * variable("ground_speed_curve", "query.ground_speed") {
         *     remap(0.0, 0.2)
         *     remap(1.0, 0.7)
         * }
         * ```
         *
         * @param name of the variable without the "variable." prefix
         * @param input molang expression which defines the value
         */
        @OptIn(MonsteraBuildSetter::class)
        fun variable(name: String, input: String, data: StateVariable.() -> Unit = {}) {
            variablesData = (variablesData ?: mutableMapOf()).apply {
                put(name, StateVariable(input).apply(data))
            }
        }

        fun variable(name: String, input: Molang, data: StateVariable.() -> Unit = {}) {
            variable(name, input.data, data)
        }

        @SerializedName("animations")
        @Expose
        var animations: MutableList<Any>? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun animations(vararg values: String) {
            animations = (animations ?: mutableListOf()).also { it.addAll(values) }
        }

        @OptIn(MonsteraBuildSetter::class)
        fun animation(id: String, query: Molang) {
            animations = (animations ?: mutableListOf()).also { it.add(mutableMapOf(id to query.data)) }
        }

        /**
         * Reference an Animation Controller and decide when it should activate with a query
         *
         * @param identifier the name of the anim controller, if the name misses the `controller.animation` in the name it is assumed
         * that the entity has the controller defined, if this is not the case you have to provide the entity
         * @param query the query when the controller should be active
         */
        fun controller(identifier: String, query: Query) {
            val sanitisedName = identifier.removePrefix("controller.animation.")
            animation("controller.animation.$sanitisedName", query)
        }

        /**
         * Reference an Animation Controller and decide when it should activate with a query
         *
         * @param identifier the name of the anim controller, if the name misses the `controller.animation` in the name it is assumed
         * that the entity has the controller defined, if this is not the case you have to provide the entity
         * @param query the query when the controller should be active
         */
        fun controller(identifier: String, query: () -> Query) {
            controller(identifier, query())
        }

        @SerializedName("transitions")
        @Expose
        var transitionsData: MutableList<MutableMap<String, String>>? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun transition(state: String, condition: Molang) {
            transitionsData = (transitionsData ?: mutableListOf()).apply { add(mutableMapOf(state to condition.data)) }
        }

        /**
         * note: this is only available in the beh pack
         *
         * executes commands like "/say hello" or can trigger events like "@s namespace:my_event"
         */
        @SerializedName("on_entry")
        @Expose
        var onEntry: MutableList<String>? = null
            set(value) {
                value?.forEach {
                    warnOnInvalidCommandInput(it)
                }
                field = value
            }

        /**
         * note: this is only available in the beh pack
         *
         * executes commands like "/say hello" or can trigger events like "@s namespace:my_event"
         */
        @SerializedName("on_exit")
        @Expose
        var onExit: MutableList<String>? = null
            set(value) {
                value?.forEach {
                    warnOnInvalidCommandInput(it)
                }
                field = value
            }

        private fun warnOnInvalidCommandInput(value: String) {
            if (!value.startsWith("@") && !value.startsWith("/") && !value.endsWith(";"))
                getMonsteraLogger("Anim Controller").warn(
                    "Found onEntry/onExit Command/Event without correct prefix: '$value'," +
                            " expected: '@$value' or '/$value'"
                )
        }
    }

    open class ParticleEffect(
        @SerializedName("effect")
        @Expose
        var effect: String
    ) : MonsteraRawFile() {
        /**
         * name of the locator where the effect should be located
         */
        @SerializedName("locator")
        @Expose
        var locator: String? = null

        /**
         * molang run when the particle emitter is initialized
         */
        @SerializedName("pre_effect_script")
        @Expose
        var preEffectScript: String? = null

        /**
         * set to false to spawn the effect in the world without being bound to the actor
         */
        @SerializedName("bind_to_actor")
        @Expose
        var bindToActor: Boolean? = null
    }

    open class SoundEffect(
        @SerializedName("effect")
        @Expose
        var effect: String
    ) : MonsteraRawFile() {
        /**
         * name of the locator where the sound should originate from
         */
        @SerializedName("locator")
        @Expose
        var locator: String? = null
    }

    open class StateVariable(
        @SerializedName("input")
        @Expose
        var input: String
    ) : MonsteraRawFile() {
        /**
         * remaps the input value by linear interpolation
         */
        @SerializedName("remap_curve")
        @Expose
        var remapCurve: MutableMap<String, Number>? = null

        fun remap(input: Number, output: Number) {
            remapCurve = (remapCurve ?: mutableMapOf()).apply { put(input.toFloat().toString(), output) }
        }
    }
}
