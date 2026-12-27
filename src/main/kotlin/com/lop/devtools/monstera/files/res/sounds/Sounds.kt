package com.lop.devtools.monstera.files.res.sounds

import com.google.gson.annotations.Expose
import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName
import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.addon.api.MonsteraBuildableFile
import com.lop.devtools.monstera.files.MonsteraBuilder
import com.lop.devtools.monstera.files.MonsteraMapFileTypeAdapter
import com.lop.devtools.monstera.files.MonsteraRawFile
import com.lop.devtools.monstera.files.MonsteraRawFileTypeAdapter
import com.lop.devtools.monstera.getMonsteraLogger
import java.lang.Error
import java.nio.file.Path

class Sounds : MonsteraBuildableFile, MonsteraRawFile() {
    /**
     * @param filename ignored, is always sounds.json
     */
    override fun build(filename: String, path: Path?, version: String?): Result<Path> {
        val selPath = path ?: Addon.active?.config?.resPath ?: run {
            getMonsteraLogger(this.javaClass.name).error("Could not Resolve a path for sounds.json as no addon was initialized!")
            return Result.failure(Error("Could not Resolve a path for sounds.json as no addon was initialized!"))
        }

        val target = MonsteraBuilder.buildTo(
            selPath,
            "sounds.json",
            this
        )
        return Result.success(target)
    }

    @SerializedName("block_sounds")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var blockSoundsData: MutableMap<String, SoundEvents>? = null
        @MonsteraBuildSetter set

    @SerializedName("entity_sounds")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var entitySoundsData: EntitySpecSound? = null
        @MonsteraBuildSetter set

    /**
     * the format has no groups for individual event sounds, the events of all entries are merged
     */
    @SerializedName("individual_event_sounds")
    @Expose
    @JsonAdapter(IndividualEventSoundsTypeAdapter::class)
    var individualEventSoundData: MutableMap<String, SoundEvents>? = null
        @MonsteraBuildSetter set

    @SerializedName("individual_named_sounds")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var individualNamedSoundData: NamedSounds? = null
        @MonsteraBuildSetter set

    @SerializedName("interactive_sounds")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var interactiveData: InteractiveSounds? = null
        @MonsteraBuildSetter set

    /**
     * the block sounds of [interactiveData]
     */
    var interactiveSoundData: MutableMap<String, SoundEvents>?
        get() = interactiveData?.blockSoundsData
        @OptIn(MonsteraBuildSetter::class)
        @MonsteraBuildSetter set(value) {
            if (value != null || interactiveData != null)
                interactiveData = (interactiveData ?: InteractiveSounds()).apply { blockSoundsData = value }
        }

    class EntitySpecSound : MonsteraRawFile() {
        @SerializedName("entities")
        @Expose
        @JsonAdapter(MonsteraMapFileTypeAdapter::class)
        var entitiesData: MutableMap<String, SoundEvents>? = null
            @MonsteraBuildSetter set

        @SerializedName("defaults")
        @Expose
        @JsonAdapter(MonsteraRawFileTypeAdapter::class)
        var defaultsData: SoundEvents? = null
            @MonsteraBuildSetter set
    }

    /**
     * 0..1
     *
     * sound category of blocks
     * @param soundIdGroups manage sound events
     * @sample sample
     */
    @OptIn(MonsteraBuildSetter::class)
    fun blockSounds(soundIdGroups: SpecSounds.() -> Unit) {
        blockSoundsData = (blockSoundsData ?: mutableMapOf()).apply {
            SpecSounds().apply(soundIdGroups).eventData.forEach { (name, setting) ->
                get(name)?.apply(setting) ?: put(name, SoundEvents().apply(setting))
            }
        }
    }

    /**
     * 0..1
     *
     * sound category of entities
     * @param soundIdGroups manage sound events
     * @sample sample
     */
    @OptIn(MonsteraBuildSetter::class)
    fun entitySounds(soundIdGroups: SpecSounds.() -> Unit) {
        entitySoundsData = (entitySoundsData ?: EntitySpecSound()).apply {
            entitiesData = (entitiesData ?: mutableMapOf()).apply {
                SpecSounds().apply(soundIdGroups).eventData.forEach { (name, setting) ->
                    get(name)?.apply(setting) ?: put(name, SoundEvents().apply(setting))
                }
            }
        }
    }

    /**
     * 0..1
     *
     * sound category of entities
     * @param events manage sound events
     * @sample sample
     */
    @OptIn(MonsteraBuildSetter::class)
    fun defaultEntitySounds(events: SoundEvents.() -> Unit) {
        entitySoundsData = (entitySoundsData ?: EntitySpecSound()).apply {
            defaultsData = (defaultsData ?: SoundEvents()).apply(events)
        }
    }

    /**
     * 0..1
     *
     * sound category of individual events
     * @param soundIdGroups manage sound events
     * @sample sample
     */
    @OptIn(MonsteraBuildSetter::class)
    fun individualEventSounds(soundIdGroups: SpecSounds.() -> Unit) {
        individualEventSoundData = (individualEventSoundData ?: mutableMapOf()).apply {
            SpecSounds().apply(soundIdGroups).eventData.forEach { (name, setting) ->
                get(name)?.apply(setting) ?: put(name, SoundEvents().apply(setting))
            }
        }
    }

    /**
     * 0..1
     *
     * sound category of interactive sounds, written to "interactive_sounds.block_sounds"
     * @param soundIdGroups manage sound events
     * @sample sample
     */
    @OptIn(MonsteraBuildSetter::class)
    fun interactiveSounds(soundIdGroups: SpecSounds.() -> Unit) {
        interactiveSoundData = (interactiveSoundData ?: mutableMapOf()).apply {
            SpecSounds().apply(soundIdGroups).eventData.forEach { (name, setting) ->
                get(name)?.apply(setting) ?: put(name, SoundEvents().apply(setting))
            }
        }
    }

    /**
     * 0..1
     *
     * a single individual event sound
     *
     * ```
     * individualEventSound("block.beehive.drip") {
     *     sound = "block.beehive.drip"
     *     volume(0.3f)
     *     pitch(0.9f to 1f)
     * }
     * ```
     *
     * @param soundIdentifier the event, like "block.beehive.drip"
     */
    @OptIn(MonsteraBuildSetter::class)
    fun individualEventSound(soundIdentifier: String, settings: SoundEventSettings.() -> Unit) {
        individualEventSoundData = (individualEventSoundData ?: mutableMapOf()).apply {
            getOrPut("events") { SoundEvents() }.event(soundIdentifier, settings)
        }
    }

    /**
     * 0..1
     *
     * named sounds, used for example by the ambient sounds of biomes
     *
     * ```
     * individualNamedSound("ambient.cave") {
     *     sound = "ambient.cave"
     *     volume(0.7f)
     *     pitch(0.8f to 1f)
     * }
     * ```
     *
     * @param name the name of the sound, like "ambient.cave"
     */
    @OptIn(MonsteraBuildSetter::class)
    fun individualNamedSound(name: String, settings: SoundEventSettings.() -> Unit) {
        individualNamedSoundData = (individualNamedSoundData ?: NamedSounds()).apply {
            soundsData = (soundsData ?: mutableMapOf()).apply {
                getOrPut(name) { SoundEventSettings() }.apply(settings)
            }
        }
    }

    /**
     * 0..1
     *
     * interactive sounds of an entity, which depend on the block the entity interacts with
     *
     * ```
     * interactiveEntitySounds("horse") {
     *     volume(0.45f)
     *     event(SoundEvent.STEP) { sound = "mob.horse.soft" }
     *     event(SoundEvent.STEP, "wood") { sound = "mob.horse.wood" }
     * }
     * ```
     *
     * @param entity the entity name, like "horse"
     */
    @OptIn(MonsteraBuildSetter::class)
    fun interactiveEntitySounds(entity: String, settings: InteractiveEntitySound.() -> Unit) {
        val data = interactiveData ?: InteractiveSounds().also { interactiveData = it }
        val entitySounds = data.entitySoundsData ?: InteractiveEntitySoundGroup().also { data.entitySoundsData = it }
        entitySounds.entitiesData = (entitySounds.entitiesData ?: mutableMapOf()).apply {
            getOrPut(entity) { InteractiveEntitySound() }.apply(settings)
        }
    }

    /**
     * 0..1
     *
     * default interactive sounds of all entities
     * @see interactiveEntitySounds
     */
    @OptIn(MonsteraBuildSetter::class)
    fun defaultInteractiveEntitySounds(settings: InteractiveEntitySound.() -> Unit) {
        val data = interactiveData ?: InteractiveSounds().also { interactiveData = it }
        val entitySounds = data.entitySoundsData ?: InteractiveEntitySoundGroup().also { data.entitySoundsData = it }
        entitySounds.defaultsData = (entitySounds.defaultsData ?: InteractiveEntitySound()).apply(settings)
    }

    private fun sample() {
        blockSounds {
            soundEventGroup("test") {
                event(SoundEvent.ATTACK) {
                    sound("test.sound")
                    volume(0.2f)
                }
                event(SoundEvent.AMBIENT) {
                    sound("test2.sound")
                    pitch(0.3f)
                }
            }
            soundEventGroup("test2") {
                event(SoundEvent.SCREAM) { }
            }
        }
    }


}

open class SpecSounds {
    val eventData = mutableMapOf<String, SoundEvents.() -> Unit>()

    /**
     * 0..1
     *
     * set events with sounds
     * @param soundIdentifier like "ambient.candle" or "villager"
     */
    fun soundEventGroup(soundIdentifier: String, events: SoundEvents.() -> Unit) {
        eventData[soundIdentifier] = events
    }
}

open class SoundEvents : MonsteraRawFile() {
    @SerializedName("events")
    @Expose
    @JsonAdapter(MonsteraMapFileTypeAdapter::class)
    var eventsData: MutableMap<String, SoundEventSettings>? = null
        @MonsteraBuildSetter set

    fun event(event: SoundEvent, settings: SoundEventSettings.() -> Unit) {
        event(event.toString(), settings)
    }

    /**
     * volume of all events, a number or a [min, max] list
     */
    @SerializedName("volume")
    @Expose
    var volumeData: Any? = null
        @MonsteraBuildSetter set

    /**
     * pitch of all events, a number or a [min, max] list
     */
    @SerializedName("pitch")
    @Expose
    var pitchData: Any? = null
        @MonsteraBuildSetter set

    /**
     * block sounds only: name of the block sound to inherit from, like "stone"
     */
    @SerializedName("base")
    @Expose
    var base: String? = null

    /**
     * entity sounds only: sounds depending on a molang expression
     */
    @SerializedName("variants")
    @Expose
    @JsonAdapter(MonsteraRawFileTypeAdapter::class)
    var variantsData: SoundVariants? = null
        @MonsteraBuildSetter set

    /**
     * entity sounds only: molang version used to evaluate the key of [variants]
     */
    @SerializedName("__molang_version")
    @Expose
    var molangVersion: Int? = null

    @OptIn(MonsteraBuildSetter::class)
    fun volume(value: Number) {
        volumeData = value
    }

    @OptIn(MonsteraBuildSetter::class)
    fun volume(value: Pair<Number, Number>) {
        volumeData = toRange(value)
    }

    @OptIn(MonsteraBuildSetter::class)
    fun pitch(value: Number) {
        pitchData = value
    }

    @OptIn(MonsteraBuildSetter::class)
    fun pitch(value: Pair<Number, Number>) {
        pitchData = toRange(value)
    }

    /**
     * 0..1
     *
     * ```
     * variants("query.property('minecraft:sound_variant')") {
     *     variant("default") {
     *         event(SoundEvent.AMBIENT) { sound = "mob.cow.say" }
     *     }
     * }
     * ```
     *
     * @param key molang expression that selects the variant
     */
    @OptIn(MonsteraBuildSetter::class)
    fun variants(key: String, settings: SoundVariants.() -> Unit) {
        variantsData = (variantsData ?: SoundVariants()).apply {
            this.key = key
            settings()
        }
    }

    @OptIn(MonsteraBuildSetter::class)
    fun event(event: String, settings: SoundEventSettings.() -> Unit) {
        eventsData = (eventsData ?: mutableMapOf()).also {
            it[event]?.apply(settings) ?: run {
                it.put(event, SoundEventSettings().apply(settings))
            }
        }
    }
}

open class SoundEventSettings : MonsteraRawFile() {
    @SerializedName("volume")
    @Expose
    var volumeData: Any? = null
        @MonsteraBuildSetter set

    @SerializedName("pitch")
    @Expose
    var pitchData: Any? = null
        @MonsteraBuildSetter set

    @SerializedName("sound")
    @Expose
    var sound: String? = null

    @OptIn(MonsteraBuildSetter::class)
    fun volume(value: Number) {
        volumeData = value
    }

    @OptIn(MonsteraBuildSetter::class)
    fun volume(value: Pair<Number, Number>) {
        volumeData = toRange(value)
    }

    @OptIn(MonsteraBuildSetter::class)
    fun pitch(value: Number) {
        pitchData = value
    }

    @OptIn(MonsteraBuildSetter::class)
    fun pitch(value: Pair<Number, Number>) {
        pitchData = toRange(value)
    }

    fun sound(value: String) {
        sound = value
    }
}

internal fun toRange(value: Pair<Number, Number>): Any =
    if (value.first == value.second)
        value.first
    else
        listOf(value.first, value.second)
