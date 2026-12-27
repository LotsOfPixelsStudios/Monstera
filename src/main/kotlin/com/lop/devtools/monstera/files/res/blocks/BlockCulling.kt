package com.lop.devtools.monstera.files.res.blocks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.files.sanitiseFilename
import com.lop.devtools.monstera.getMonsteraLogger
import java.nio.file.Path

/**
 * block culling rules, referenced by the `culling` field of the block geometry component
 *
 * ```
 * BlockCulling().apply {
 *     identifier("namespace:culling.my_block")
 *     rule {
 *         direction = "up"
 *         geometryPart("bone", cube = 0, face = "up")
 *     }
 * }.build("my_block")
 * ```
 */
class BlockCulling : MonsteraBuildableFile, MonsteraRawFile() {
    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.resPath?.resolve("block_culling") ?: run {
            val message = "Could not Resolve a path for block culling file '$filename' as no addon was initialized!"
            getMonsteraLogger(this.javaClass.name).error(message)
            return Result.failure(Error(message))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            sanitiseFilename(filename, "json"),
            FileHeader(version ?: "1.21.80", this)
        )
        return Result.success(target)
    }

    data class FileHeader(
        @SerializedName("format_version")
        @Expose
        var formatVersion: String = "1.21.80",

        @SerializedName("minecraft:block_culling_rules")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var rules: BlockCulling
    ) : MonsteraRawFile()

    @SerializedName("description")
    @Expose
    var description: MutableMap<String, String>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun identifier(identifier: String) {
        description = mutableMapOf("identifier" to identifier)
    }

    @SerializedName("rules")
    @Expose
    var rulesData: MutableList<Rule>? = null
        @MonsteraBuildSetter set

    @OptIn(MonsteraBuildSetter::class)
    fun rule(data: Rule.() -> Unit) {
        rulesData = (rulesData ?: mutableListOf()).apply { add(Rule().apply(data)) }
    }

    class Rule {
        /**
         * `down`, `up`, `north`, `south`, `west` or `east`
         */
        @SerializedName("direction")
        @Expose
        var direction: String? = null

        @SerializedName("geometry_part")
        @Expose
        var geometryPart: GeometryPart? = null

        fun geometryPart(bone: String, cube: Int? = null, face: String? = null) {
            geometryPart = GeometryPart(bone, cube, face)
        }

        /**
         * `same_culling_layer`, `same_block` or `same_block_permutation`
         */
        @SerializedName("condition")
        @Expose
        var condition: String? = null

        @SerializedName("cull_against_full_and_opaque")
        @Expose
        var cullAgainstFullAndOpaque: Boolean? = null
    }

    class GeometryPart(
        @SerializedName("bone")
        @Expose
        var bone: String,

        @SerializedName("cube")
        @Expose
        var cube: Int? = null,

        @SerializedName("face")
        @Expose
        var face: String? = null
    )
}
