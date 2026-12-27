@file:Suppress("MemberVisibilityCanBePrivate", "unused")

package com.lop.devtools.monstera.files.res.attachables

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.addon.molang.Molang
import com.lop.devtools.monstera.addon.molang.Query
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.sanitiseFilename
import com.lop.devtools.monstera.getMonsteraLogger
import java.nio.file.Path

class ResAttachable : MonsteraBuildableFile, MonsteraRawFile() {
    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        if(isEmpty())
            return Result.failure(Error("File is empty!"))
        val selPath = path ?: Addon.active?.config?.paths?.resAttachable ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for attachable file '$filename' as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for attachable file '$filename' as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            FileHeader(
                version ?: Addon.active?.config?.formatVersions?.resAttachable ?: "1.10.0",
                this
            )
        )
        return Result.success(target)
    }

    fun isEmpty() = descriptionData == null

    /**
     * load json blocks with this class
     */
    data class FileHeader(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.10.0",

        @SerializedName("minecraft:attachable")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var attachable: ResAttachable
    ): MonsteraRawFile()

    @SerializedName("description")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var descriptionData: Description? = null
        @MonsteraBuildSetter set

    /**
     * ```
     * description {
     *      identifier = "namespace:my_attachable"
     *      material {
     *          default = "entity"
     *          enchanted = "entity_alphatest_glint"
     *      }
     *      textures {
     *          default = "textures/entity/steve"
     *          enchanted = "textures/misc/enchanted_item_glint"
     *      }
     *      geometry {
     *           default = "geometry.wiki.steve_head"
     *      }
     *      animation("hold_first_person", "animation.steve_head.hold_first_person")
     *      animation("hold_third_person", "animation.steve_head.hold_third_person")
     *      scripts {
     *          animate("hold_first_person", Query.isFirstPerson)
     *          animate("hold_third_person", !Query.isFirstPerson)
     *          parentSetup = "v.chest_layer_visible = 0.0;"
     *      }
     *      renderController("controller.render.armor")
     *      item("minecraft:my_item", Query("query.owner_identifier == 'minecraft:player'"))
     * }
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun description(data: Description.() -> Unit) {
        descriptionData = (descriptionData ?: Description()).apply(data)
    }

    class Description: MonsteraRawFile() {
        @SerializedName("identifier")
        @Expose
        var identifier: String? = null

        @SerializedName("item")
        @Expose
        var itemData: MutableMap<String, String>? = null
            @MonsteraBuildSetter set

        /**
         * binds the attachable to an item, only needed if the identifier of the attachable differs from the
         * identifier of the item, can be called multiple times
         *
         * ```
         * item("minecraft:diamond_boots", Query("query.owner_identifier == 'minecraft:player'"))
         * ```
         *
         * @param itemIdentifier the identifier of the item
         * @param condition when this attachable is used for the item
         */
        @OptIn(MonsteraBuildSetter::class)
        fun item(itemIdentifier: String, condition: Molang = Query.True) {
            itemData = (itemData ?: mutableMapOf()).apply { put(itemIdentifier, condition.data) }
        }

        @SerializedName("materials")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var materialsData: Materials? = null
            @MonsteraBuildSetter set

        /**
         * ```
         * material {
         *     default = "entity"
         *     enchanted = "entity_alphatest_glint"
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun material(data: Materials.() -> Unit) {
            materialsData = (materialsData ?: Materials()).apply(data)
        }

        @SerializedName("textures")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var texturesData: Textures? = null
            @MonsteraBuildSetter set

        /**
         * ```
         * textures {
         *     default = "textures/entity/steve"
         *     enchanted = "textures/misc/enchanted_item_glint"
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun textures(data: Textures.() -> Unit) {
            texturesData = (texturesData ?: Textures()).apply(data)
        }

        @SerializedName("geometry")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var geometryData: Geometry? = null
            @MonsteraBuildSetter set

        /**
         * ```
         * geometry {
         *     default = "geometry.wiki.steve_hea"
         * }
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun geometry(data: Geometry.() -> Unit) {
            geometryData = (geometryData ?: Geometry()).apply(data)
        }

        @SerializedName("animations")
        @Expose
        var animationsData: MutableMap<String, String>? = null
            @MonsteraBuildSetter set

        /**
         * adds an animation, call be called multiple times
         */
        @OptIn(MonsteraBuildSetter::class)
        fun animation(name: String, id: String) {
            animationsData = (animationsData ?: mutableMapOf()).apply { put(name, id) }
        }

        @SerializedName("scripts")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var scriptsData: Scripts? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun scripts(data: Scripts.() -> Unit) {
            scriptsData = (scriptsData ?: Scripts()).apply(data)
        }

        @SerializedName("render_controllers")
        @Expose
        var renderControllerData: MutableList<Any>? = null
            @MonsteraBuildSetter set

        @OptIn(MonsteraBuildSetter::class)
        fun renderController(vararg controller: String) {
            renderControllerData = (renderControllerData ?: mutableListOf()).apply {
                addAll(controller)
            }
        }

        @OptIn(MonsteraBuildSetter::class)
        fun renderController(controller: List<String>) {
            renderControllerData = (renderControllerData ?: mutableListOf()).apply {
                addAll(controller)
            }
        }
    }

    open class Materials: MonsteraRawFile() {
        @SerializedName("default")
        @Expose
        var default: String? = null

        @SerializedName("enchanted")
        @Expose
        var enchanted: String? = null

        /**
         * adds a material with a custom name, can be called multiple times
         *
         * ```
         * material("glow", "entity_emissive")
         * ```
         */
        fun material(name: String, material: String) {
            when (name) {
                "default" -> default = material
                "enchanted" -> enchanted = material
                else -> additionalKeys = (additionalKeys ?: emptyMap()) + (name to material)
            }
        }
    }

    open class Textures: MonsteraRawFile() {
        @SerializedName("default")
        @Expose
        var default: String? = null

        @SerializedName("enchanted")
        @Expose
        var enchanted: String? = null

        /**
         * adds a texture with a custom name, can be called multiple times
         *
         * ```
         * texture("bow_pulling_0", "textures/items/bow_pulling_0")
         * ```
         */
        fun texture(name: String, path: String) {
            when (name) {
                "default" -> default = path
                "enchanted" -> enchanted = path
                else -> additionalKeys = (additionalKeys ?: emptyMap()) + (name to path)
            }
        }
    }

    open class Geometry: MonsteraRawFile() {
        @SerializedName("default")
        @Expose
        var default: String? = null

        /**
         * adds a geometry with a custom name, can be called multiple times
         *
         * ```
         * geometry("bow_pulling_0", "geometry.bow_pulling_0")
         * ```
         */
        fun geometry(name: String, geoID: String) {
            when (name) {
                "default" -> default = geoID
                else -> additionalKeys = (additionalKeys ?: emptyMap()) + (name to geoID)
            }
        }
    }

    open class Scripts: MonsteraRawFile() {
        @SerializedName("animate")
        @Expose
        var animateData: MutableList<MutableMap<String, String>>? = null
            @MonsteraBuildSetter set

        /**
         * call multiple times
         */
        @OptIn(MonsteraBuildSetter::class)
        fun animate(name: String, query: Molang = Query.True) {
            animateData = (animateData ?: mutableListOf()).apply { add(mutableMapOf(name to query.data)) }
        }

        @SerializedName("initialize")
        @Expose
        var initializeData: MutableList<String>? = null
            @MonsteraBuildSetter set

        /**
         * molang executed once when the attachable is created, can be called multiple times
         *
         * ```
         * initializeEntry("variable.main_hand_first_person_pos_x = 5.3;")
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun initializeEntry(entry: String) {
            initializeData = (initializeData ?: mutableListOf()).apply { add(entry) }
        }

        @SerializedName("pre_animation")
        @Expose
        var preAnimationData: MutableList<String>? = null
            @MonsteraBuildSetter set

        /**
         * molang executed before the animations are processed, can be called multiple times
         *
         * ```
         * preAnimationEntry("variable.is_blocking = query.blocking;")
         * ```
         */
        @OptIn(MonsteraBuildSetter::class)
        fun preAnimationEntry(entry: String) {
            preAnimationData = (preAnimationData ?: mutableListOf()).apply { add(entry) }
        }

        @SerializedName("parent_setup")
        @Expose
        var parentSetup: String? = null
    }
}