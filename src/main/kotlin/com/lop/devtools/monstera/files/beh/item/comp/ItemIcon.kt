package com.lop.devtools.monstera.files.beh.item.comp

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.MonsteraRawFile

class ItemIcon : MonsteraRawFile() {
    /**
     * textures of the icon, the values are keys of the item_texture.json
     */
    @SerializedName("textures")
    @Expose
    var textures: MutableMap<String, String>? = null
        @MonsteraBuildSetter set

    /**
     * the default icon texture, a key of the item_texture.json
     */
    var texture: String?
        get() = textures?.get("default")
        set(value) {
            if (value == null) removeTexture("default") else texture("default", value)
        }

    /**
     * ```
     * texture("bundle_open_back", "bundle_red_open_back")
     * texture("bundle_open_front", "bundle_red_open_front")
     * ```
     */
    @OptIn(MonsteraBuildSetter::class)
    fun texture(key: String, texture: String) {
        textures = (textures ?: mutableMapOf()).apply { put(key, texture) }
    }

    @OptIn(MonsteraBuildSetter::class)
    private fun removeTexture(key: String) {
        textures = textures?.apply { remove(key) }?.ifEmpty { null }
    }
}
