package com.lop.devtools.monstera.files

import com.google.gson.GsonBuilder
import com.lop.devtools.monstera.files.beh.entitiy.BehEntity
import com.lop.devtools.monstera.files.beh.entitiy.data.Subject
import org.skyscreamer.jsonassert.JSONAssert
import kotlin.test.Test

class ComponentTest {
    @Test
    fun basicEntityTest() {
        val entity = BehEntity()
        with(entity) {
            description {
                identifier = "test"
                isSpawnable = false
                isSummonable = false
                isExperimental = false
            }
            components {
                physics {
                    hasGravity = false
                }
            }
        }

        val target = mutableMapOf(
            "description" to mutableMapOf(
                "identifier" to "test",
                "is_spawnable" to false,
                "is_summonable" to false,
                "is_experimental" to false
            ),
            "components" to mutableMapOf(
                "minecraft:physics" to mutableMapOf(
                    "has_gravity" to false
                )
            )
        )

        val gson = GsonBuilder().setPrettyPrinting().create()
        JSONAssert.assertEquals(gson.toJson(target), gson.toJson(entity), false)
    }

    @Test
    fun newComponentsTest() {
        val entity = BehEntity()
        entity.components {
            freezingImmune()
            frictionModifier = 0.5
            canFly { }
            mobEffectImmunity {
                mobEffects("freezing")
            }
            offspring {
                offspringPairs = mutableMapOf("minecraft:horse" to "minecraft:horse")
            }
            onDeath {
                event = "minecraft:start_death"
                target = Subject.SELF
            }
            behTeleportToOwner {
                priority = 1
                filters {
                    hasComponent(value = "minecraft:is_baby")
                }
            }
            leashable {
                presets {
                    softDistance = 2
                    filter {
                        hasComponent(value = "minecraft:is_baby")
                    }
                }
            }
            behFloatTempt {
                items("minecraft:snowball")
                soundInterval {
                    min = 1
                    max = 2
                }
            }
        }

        val expected = """
            {
              "components": {
                "minecraft:freezing_immune": {},
                "minecraft:friction_modifier": { "value": 0.5 },
                "minecraft:can_fly": {},
                "minecraft:mob_effect_immunity": { "mob_effects": ["freezing"] },
                "minecraft:offspring": { "offspring_pairs": { "minecraft:horse": "minecraft:horse" } },
                "minecraft:on_death": { "event": "minecraft:start_death", "target": "self" },
                "minecraft:behavior.teleport_to_owner": { "priority": 1, "filters": { "test": "has_component", "value": "minecraft:is_baby" } },
                "minecraft:leashable": { "presets": [ { "soft_distance": 2, "filter": { "test": "has_component" } } ] },
                "minecraft:behavior.float_tempt": {
                  "items": ["minecraft:snowball"],
                  "sound_interval": { "min": 1, "max": 2 }
                }
              }
            }
        """.trimIndent()

        val gson = GsonBuilder().excludeFieldsWithoutExposeAnnotation().create()
        JSONAssert.assertEquals(expected, gson.toJson(entity), false)
    }

    @Test
    fun timerTimeIsWrittenAsRange() {
        val gson = GsonBuilder().excludeFieldsWithoutExposeAnnotation().create()

        val fixed = BehEntity()
        fixed.components {
            timer {
                looping = false
                time = 0
                timeDownEvent { event = "done" }
            }
        }
        JSONAssert.assertEquals(
            """{"components":{"minecraft:timer":{"looping":false,"time":{"min":0,"max":0},"time_down_event":{"event":"done"}}}}""",
            gson.toJson(fixed), false
        )

        val range = BehEntity()
        range.components {
            timer {
                time {
                    min = 1
                    max = 3
                }
            }
        }
        JSONAssert.assertEquals(
            """{"components":{"minecraft:timer":{"time":{"min":1,"max":3}}}}""",
            gson.toJson(range), false
        )

        val legacy = BehEntity()
        legacy.components {
            timer { additionalKeys = mapOf("time" to 3) }
        }
        JSONAssert.assertEquals(
            """{"components":{"minecraft:timer":{"time":3}}}""",
            gson.toJson(legacy), false
        )
    }

    @Test
    fun canHaveEquipmentIsWrittenAsNestedComponent() {
        val entity = BehEntity()
        entity.components {
            canHaveEquipment {
                equipment {
                    table = "loot_tables/entities/zombie_equipment.json"
                }
            }
        }

        val gson = GsonBuilder().excludeFieldsWithoutExposeAnnotation().create()
        JSONAssert.assertEquals(
            """{"components":{"minecraft:can_have_equipment":{"minecraft:equipment":{"table":"loot_tables/entities/zombie_equipment.json"}}}}""",
            gson.toJson(entity),
            false
        )
    }
}
