package com.lop.devtools.monstera.addon.sound

import com.lop.devtools.monstera.addon.Addon
import com.lop.devtools.monstera.addon.api.MonsteraBuildSetter
import com.lop.devtools.monstera.files.res.sounds.CategorySound
import com.lop.devtools.monstera.files.res.sounds.SoundEventSettings

/**
 * applies the sound data to the addon
 *
 * @param isEntity whether the sounds belong to an entity, decides where interactive sounds are written to
 */
@OptIn(MonsteraBuildSetter::class)
fun Addon.unsafeApplySoundData(soundData: List<Sound>, groupName: String, isEntity: Boolean = false) {
    sounds {
        soundsDefinitions {
            soundData.forEach {
                if (!it.skipSoundDefComponent) {
                    newSoundDef(it.identifier) {
                        category = it.category
                        if (it.maxDistance.toFloat() > 0)
                            maxDistance = it.maxDistance
                        if (it.minDistance.toFloat() > 0)
                            minDistance = it.minDistance
                        it.getAsSoundComponent().forEach { comp ->
                            sound(comp)
                        }
                    }
                }
            }
        }
        categorySounds {
            soundData.filter { it.categorySound == CategorySound.BLOCK }.forEach {
                blockSounds {
                    soundEventGroup(groupName) {
                        eventsData = (eventsData ?: mutableMapOf()).apply {
                            putAll(it.soundEvents.map { event -> event.key.toString() to event.value }.toMap())
                        }
                    }
                }
            }

            soundData.filter { it.categorySound == CategorySound.ENTITY }.forEach {
                entitySounds {
                    soundEventGroup(groupName) {
                        eventsData = (eventsData ?: mutableMapOf()).apply {
                            putAll(it.soundEvents.map { event -> event.key.toString() to event.value }.toMap())
                        }
                    }
                }
            }

            soundData.filter { it.categorySound == CategorySound.DEFAULT_ENTITY }.forEach {
                defaultEntitySounds {
                    eventsData = (eventsData ?: mutableMapOf()).apply {
                        putAll(it.soundEvents.map { event -> event.key.toString() to event.value }.toMap())
                    }
                }
            }

            // individual event sounds are keyed by the sound identifier instead of the event
            soundData.filter { it.categorySound == CategorySound.INDIVIDUAL }.forEach {
                it.soundEvents.values.forEach { settings ->
                    individualEventSound(it.identifier) { copyFrom(settings) }
                }
            }

            soundData.filter { it.categorySound == CategorySound.INTERACTIVE }.forEach {
                if (isEntity) {
                    interactiveEntitySounds(groupName) {
                        it.soundEvents.forEach { (soundEvent, settings) ->
                            event(soundEvent) { copyFrom(settings) }
                        }
                    }
                } else {
                    interactiveSounds {
                        soundEventGroup(groupName) {
                            eventsData = (eventsData ?: mutableMapOf()).apply {
                                putAll(it.soundEvents.map { event -> event.key.toString() to event.value }.toMap())
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(MonsteraBuildSetter::class)
private fun SoundEventSettings.copyFrom(other: SoundEventSettings) {
    sound = other.sound
    volumeData = other.volumeData
    pitchData = other.pitchData
}
