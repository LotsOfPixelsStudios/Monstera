package com.lop.devtools.monstera.files.res.sounds

import com.google.gson.annotations.SerializedName

enum class SoundEvent(val s: String) {
    @SerializedName("default")
    DEFAULT("default"),

    @SerializedName("hit")
    HIT("hit"),

    @SerializedName("item.use.on")
    ITEM_USE_ON("item.use.on"),

    @SerializedName("place")
    PLACE("place"),

    @SerializedName("power.on")
    POWER_ON("power.on"),

    @SerializedName("power.off")
    POWER_OFF("power.off"),

    @SerializedName("attack")
    ATTACK("attack"),

    @SerializedName("ambient")
    AMBIENT("ambient"),

    @SerializedName("ambient.in.water")
    AMBIENT_IN_WATER("ambient.in.water"),

    @SerializedName("ambient.aggressive")
    AMBIENT_AGGRESSIVE("ambient.aggressive"),

    @SerializedName("ambient.baby")
    AMBIENT_BABY("ambient.baby"),

    @SerializedName("ambient.worried")
    AMBIENT_WORRIED("ambient.worried"),

    @SerializedName("cant_breed")
    CAN_BREED("cant_breed"),

    @SerializedName("death")
    DEATH("death"),

    @SerializedName("hurt")
    HURT("hurt"),

    @SerializedName("presneeze")
    PRESNEEZE("presneeze"),

    @SerializedName("sneeze")
    SNEEZE("sneeze"),

    @SerializedName("step")
    STEP("step"),

    @SerializedName("fall.big")
    FALL_BIG("fall.big"),

    @SerializedName("fall.small")
    FALL_SMALL("fall.small"),

    @SerializedName("splash")
    SPLASH("splash"),

    @SerializedName("shoot")
    SHOOT("shoot"),

    @SerializedName("breathe")
    BREATHE("breathe"),

    @SerializedName("swim")
    SWIM("swim"),

    @SerializedName("death.in.water")
    DEATH_IN_WATER("death.in.water"),

    @SerializedName("jump")
    JUMP("jump"),

    @SerializedName("eat")
    EAT("eat"),

    @SerializedName("hurt.in.water")
    HURT_IN_WATER("hurt.in.water"),

    @SerializedName("mad")
    MAD("mad"),

    @SerializedName("stare")
    STARE("stare"),

    @SerializedName("sniff")
    SNIFF("sniff"),

    @SerializedName("sleep")
    SLEEP("sleep"),

    @SerializedName("spit")
    SPIT("spit"),

    @SerializedName("warn")
    WARN("warn"),

    @SerializedName("scream")
    SCREAM("scream"),

    @SerializedName("absorb_block")
    ABSORB_BLOCK("absorb_block"),

    @SerializedName("activate")
    ACTIVATE("activate"),

    @SerializedName("add.chest")
    ADD_CHEST("add.chest"),

    @SerializedName("admire")
    ADMIRE("admire"),

    @SerializedName("agitated")
    AGITATED("agitated"),

    @SerializedName("ambient.in.air")
    AMBIENT_IN_AIR("ambient.in.air"),

    @SerializedName("ambient.in.raid")
    AMBIENT_IN_RAID("ambient.in.raid"),

    @SerializedName("ambient.pollinate")
    AMBIENT_POLLINATE("ambient.pollinate"),

    @SerializedName("ambient.screamer")
    AMBIENT_SCREAMER("ambient.screamer"),

    @SerializedName("ambient.tame")
    AMBIENT_TAME("ambient.tame"),

    @SerializedName("angry")
    ANGRY("angry"),

    @SerializedName("armor")
    ARMOR("armor"),

    @SerializedName("armor.equip_generic")
    ARMOR_EQUIP_GENERIC("armor.equip_generic"),

    @SerializedName("armor.unequip_generic")
    ARMOR_UNEQUIP_GENERIC("armor.unequip_generic"),

    @SerializedName("attach")
    ATTACH("attach"),

    @SerializedName("attack.critical")
    ATTACK_CRITICAL("attack.critical"),

    @SerializedName("attack.nodamage")
    ATTACK_NODAMAGE("attack.nodamage"),

    @SerializedName("attack.strong")
    ATTACK_STRONG("attack.strong"),

    @SerializedName("block.click")
    BLOCK_CLICK("block.click"),

    @SerializedName("block.click.fail")
    BLOCK_CLICK_FAIL("block.click.fail"),

    @SerializedName("block.turtle_egg.attack")
    BLOCK_TURTLE_EGG_ATTACK("block.turtle_egg.attack"),

    @SerializedName("boost")
    BOOST("boost"),

    @SerializedName("born")
    BORN("born"),

    @SerializedName("bounce")
    BOUNCE("bounce"),

    @SerializedName("break")
    BREAK("break"),

    @SerializedName("break.block")
    BREAK_BLOCK("break.block"),

    @SerializedName("break_pot")
    BREAK_POT("break_pot"),

    @SerializedName("brush")
    BRUSH("brush"),

    @SerializedName("brush_completed")
    BRUSH_COMPLETED("brush_completed"),

    @SerializedName("button.click_off")
    BUTTON_CLICK_OFF("button.click_off"),

    @SerializedName("button.click_on")
    BUTTON_CLICK_ON("button.click_on"),

    @SerializedName("cast.spell")
    CAST_SPELL("cast.spell"),

    @SerializedName("celebrate")
    CELEBRATE("celebrate"),

    @SerializedName("charge")
    CHARGE("charge"),

    @SerializedName("chest.closed")
    CHEST_CLOSED("chest.closed"),

    @SerializedName("chest.open")
    CHEST_OPEN("chest.open"),

    @SerializedName("close")
    CLOSE("close"),

    @SerializedName("close_long")
    CLOSE_LONG("close_long"),

    @SerializedName("convert_to_zombie")
    CONVERT_TO_ZOMBIE("convert_to_zombie"),

    @SerializedName("crack")
    CRACK("crack"),

    @SerializedName("creaking_heart_spawn")
    CREAKING_HEART_SPAWN("creaking_heart_spawn"),

    @SerializedName("dash_ready")
    DASH_READY("dash_ready"),

    @SerializedName("deactivate")
    DEACTIVATE("deactivate"),

    @SerializedName("death.baby")
    DEATH_BABY("death.baby"),

    @SerializedName("death.mid.volume")
    DEATH_MID_VOLUME("death.mid.volume"),

    @SerializedName("death.min.volume")
    DEATH_MIN_VOLUME("death.min.volume"),

    @SerializedName("death.screamer")
    DEATH_SCREAMER("death.screamer"),

    @SerializedName("death.to.zombie")
    DEATH_TO_ZOMBIE("death.to.zombie"),

    @SerializedName("detach")
    DETACH("detach"),

    @SerializedName("disappeared")
    DISAPPEARED("disappeared"),

    @SerializedName("dismount")
    DISMOUNT("dismount"),

    @SerializedName("door.close")
    DOOR_CLOSE("door.close"),

    @SerializedName("door.open")
    DOOR_OPEN("door.open"),

    @SerializedName("drink")
    DRINK("drink"),

    @SerializedName("drink.honey")
    DRINK_HONEY("drink.honey"),

    @SerializedName("drink.milk")
    DRINK_MILK("drink.milk"),

    @SerializedName("eject_block")
    EJECT_BLOCK("eject_block"),

    @SerializedName("elderguardian.curse")
    ELDERGUARDIAN_CURSE("elderguardian.curse"),

    @SerializedName("explode")
    EXPLODE("explode"),

    @SerializedName("fall")
    FALL("fall"),

    @SerializedName("fang")
    FANG("fang"),

    @SerializedName("fence_gate.close")
    FENCE_GATE_CLOSE("fence_gate.close"),

    @SerializedName("fence_gate.open")
    FENCE_GATE_OPEN("fence_gate.open"),

    @SerializedName("fizz")
    FIZZ("fizz"),

    @SerializedName("flap")
    FLAP("flap"),

    @SerializedName("flop")
    FLOP("flop"),

    @SerializedName("fly")
    FLY("fly"),

    @SerializedName("freeze")
    FREEZE("freeze"),

    @SerializedName("fuse")
    FUSE("fuse"),

    @SerializedName("gallop")
    GALLOP("gallop"),

    @SerializedName("growl")
    GROWL("growl"),

    @SerializedName("haggle")
    HAGGLE("haggle"),

    @SerializedName("haggle.no")
    HAGGLE_NO("haggle.no"),

    @SerializedName("haggle.yes")
    HAGGLE_YES("haggle.yes"),

    @SerializedName("heartbeat")
    HEARTBEAT("heartbeat"),

    @SerializedName("heavy.step")
    HEAVY_STEP("heavy.step"),

    @SerializedName("hurt.baby")
    HURT_BABY("hurt.baby"),

    @SerializedName("hurt.reduced")
    HURT_REDUCED("hurt.reduced"),

    @SerializedName("hurt.screamer")
    HURT_SCREAMER("hurt.screamer"),

    @SerializedName("imitate.blaze")
    IMITATE_BLAZE("imitate.blaze"),

    @SerializedName("imitate.bogged")
    IMITATE_BOGGED("imitate.bogged"),

    @SerializedName("imitate.breeze")
    IMITATE_BREEZE("imitate.breeze"),

    @SerializedName("imitate.camel_husk")
    IMITATE_CAMEL_HUSK("imitate.camel_husk"),

    @SerializedName("imitate.cave_spider")
    IMITATE_CAVE_SPIDER("imitate.cave_spider"),

    @SerializedName("imitate.creaking")
    IMITATE_CREAKING("imitate.creaking"),

    @SerializedName("imitate.creeper")
    IMITATE_CREEPER("imitate.creeper"),

    @SerializedName("imitate.drowned")
    IMITATE_DROWNED("imitate.drowned"),

    @SerializedName("imitate.elder_guardian")
    IMITATE_ELDER_GUARDIAN("imitate.elder_guardian"),

    @SerializedName("imitate.ender_dragon")
    IMITATE_ENDER_DRAGON("imitate.ender_dragon"),

    @SerializedName("imitate.enderman")
    IMITATE_ENDERMAN("imitate.enderman"),

    @SerializedName("imitate.endermite")
    IMITATE_ENDERMITE("imitate.endermite"),

    @SerializedName("imitate.evocation_illager")
    IMITATE_EVOCATION_ILLAGER("imitate.evocation_illager"),

    @SerializedName("imitate.frostbite")
    IMITATE_FROSTBITE("imitate.frostbite"),

    @SerializedName("imitate.ghast")
    IMITATE_GHAST("imitate.ghast"),

    @SerializedName("imitate.guardian")
    IMITATE_GUARDIAN("imitate.guardian"),

    @SerializedName("imitate.happy_ghast")
    IMITATE_HAPPY_GHAST("imitate.happy_ghast"),

    @SerializedName("imitate.husk")
    IMITATE_HUSK("imitate.husk"),

    @SerializedName("imitate.magma_cube")
    IMITATE_MAGMA_CUBE("imitate.magma_cube"),

    @SerializedName("imitate.parched")
    IMITATE_PARCHED("imitate.parched"),

    @SerializedName("imitate.phantom")
    IMITATE_PHANTOM("imitate.phantom"),

    @SerializedName("imitate.pillager")
    IMITATE_PILLAGER("imitate.pillager"),

    @SerializedName("imitate.polar_bear")
    IMITATE_POLAR_BEAR("imitate.polar_bear"),

    @SerializedName("imitate.ravager")
    IMITATE_RAVAGER("imitate.ravager"),

    @SerializedName("imitate.shulker")
    IMITATE_SHULKER("imitate.shulker"),

    @SerializedName("imitate.silverfish")
    IMITATE_SILVERFISH("imitate.silverfish"),

    @SerializedName("imitate.skeleton")
    IMITATE_SKELETON("imitate.skeleton"),

    @SerializedName("imitate.slime")
    IMITATE_SLIME("imitate.slime"),

    @SerializedName("imitate.spider")
    IMITATE_SPIDER("imitate.spider"),

    @SerializedName("imitate.stray")
    IMITATE_STRAY("imitate.stray"),

    @SerializedName("imitate.vex")
    IMITATE_VEX("imitate.vex"),

    @SerializedName("imitate.vindication_illager")
    IMITATE_VINDICATION_ILLAGER("imitate.vindication_illager"),

    @SerializedName("imitate.warden")
    IMITATE_WARDEN("imitate.warden"),

    @SerializedName("imitate.witch")
    IMITATE_WITCH("imitate.witch"),

    @SerializedName("imitate.wither")
    IMITATE_WITHER("imitate.wither"),

    @SerializedName("imitate.wither_skeleton")
    IMITATE_WITHER_SKELETON("imitate.wither_skeleton"),

    @SerializedName("imitate.wolf")
    IMITATE_WOLF("imitate.wolf"),

    @SerializedName("imitate.zoglin")
    IMITATE_ZOGLIN("imitate.zoglin"),

    @SerializedName("imitate.zombie")
    IMITATE_ZOMBIE("imitate.zombie"),

    @SerializedName("imitate.zombie_pigman")
    IMITATE_ZOMBIE_PIGMAN("imitate.zombie_pigman"),

    @SerializedName("imitate.zombie_villager")
    IMITATE_ZOMBIE_VILLAGER("imitate.zombie_villager"),

    @SerializedName("insert")
    INSERT("insert"),

    @SerializedName("insert_enchanted")
    INSERT_ENCHANTED("insert_enchanted"),

    @SerializedName("irongolem.crack")
    IRONGOLEM_CRACK("irongolem.crack"),

    @SerializedName("irongolem.repair")
    IRONGOLEM_REPAIR("irongolem.repair"),

    @SerializedName("jump_to_block")
    JUMP_TO_BLOCK("jump_to_block"),

    @SerializedName("land")
    LAND("land"),

    @SerializedName("listening")
    LISTENING("listening"),

    @SerializedName("listening_angry")
    LISTENING_ANGRY("listening_angry"),

    @SerializedName("mob.warning")
    MOB_WARNING("mob.warning"),

    @SerializedName("mount")
    MOUNT("mount"),

    @SerializedName("multi_swap")
    MULTI_SWAP("multi_swap"),

    @SerializedName("nearby_close")
    NEARBY_CLOSE("nearby_close"),

    @SerializedName("nearby_closer")
    NEARBY_CLOSER("nearby_closer"),

    @SerializedName("nearby_closest")
    NEARBY_CLOSEST("nearby_closest"),

    @SerializedName("open")
    OPEN("open"),

    @SerializedName("open_long")
    OPEN_LONG("open_long"),

    @SerializedName("panic")
    PANIC("panic"),

    @SerializedName("pant")
    PANT("pant"),

    @SerializedName("pickup")
    PICKUP("pickup"),

    @SerializedName("pickup_enchanted")
    PICKUP_ENCHANTED("pickup_enchanted"),

    @SerializedName("place_in_water")
    PLACE_IN_WATER("place_in_water"),

    @SerializedName("place_item")
    PLACE_ITEM("place_item"),

    @SerializedName("plop")
    PLOP("plop"),

    @SerializedName("prepare.attack")
    PREPARE_ATTACK("prepare.attack"),

    @SerializedName("prepare.summon")
    PREPARE_SUMMON("prepare.summon"),

    @SerializedName("prepare.wololo")
    PREPARE_WOLOLO("prepare.wololo"),

    @SerializedName("pressure_plate.click_off")
    PRESSURE_PLATE_CLICK_OFF("pressure_plate.click_off"),

    @SerializedName("pressure_plate.click_on")
    PRESSURE_PLATE_CLICK_ON("pressure_plate.click_on"),

    @SerializedName("purr")
    PURR("purr"),

    @SerializedName("purreow")
    PURREOW("purreow"),

    @SerializedName("pushed_by_player")
    PUSHED_BY_PLAYER("pushed_by_player"),

    @SerializedName("reappeared")
    REAPPEARED("reappeared"),

    @SerializedName("reflect")
    REFLECT("reflect"),

    @SerializedName("retreat")
    RETREAT("retreat"),

    @SerializedName("roar")
    ROAR("roar"),

    @SerializedName("saddle")
    SADDLE("saddle"),

    @SerializedName("saddle_in_water")
    SADDLE_IN_WATER("saddle_in_water"),

    @SerializedName("screech")
    SCREECH("screech"),

    @SerializedName("shake")
    SHAKE("shake"),

    @SerializedName("shatter_pot")
    SHATTER_POT("shatter_pot"),

    @SerializedName("shulker.close")
    SHULKER_CLOSE("shulker.close"),

    @SerializedName("shulker.open")
    SHULKER_OPEN("shulker.open"),

    @SerializedName("single_swap")
    SINGLE_SWAP("single_swap"),

    @SerializedName("slime_landing")
    SLIME_LANDING("slime_landing"),

    @SerializedName("spawn")
    SPAWN("spawn"),

    @SerializedName("squish.big")
    SQUISH_BIG("squish.big"),

    @SerializedName("squish.small")
    SQUISH_SMALL("squish.small"),

    @SerializedName("state_change")
    STATE_CHANGE("state_change"),

    @SerializedName("step.baby")
    STEP_BABY("step.baby"),

    @SerializedName("step_lava")
    STEP_LAVA("step_lava"),

    @SerializedName("step_sand")
    STEP_SAND("step_sand"),

    @SerializedName("straw_bed.break_leave")
    STRAW_BED_BREAK_LEAVE("straw_bed.break_leave"),

    @SerializedName("stun")
    STUN("stun"),

    @SerializedName("swoop")
    SWOOP("swoop"),

    @SerializedName("takeoff")
    TAKEOFF("takeoff"),

    @SerializedName("teleport")
    TELEPORT("teleport"),

    @SerializedName("tempt")
    TEMPT("tempt"),

    @SerializedName("throw")
    THROW("throw"),

    @SerializedName("thunder")
    THUNDER("thunder"),

    @SerializedName("trapdoor.close")
    TRAPDOOR_CLOSE("trapdoor.close"),

    @SerializedName("trapdoor.open")
    TRAPDOOR_OPEN("trapdoor.open"),

    @SerializedName("unfreeze")
    UNFREEZE("unfreeze"),

    @SerializedName("unsaddle")
    UNSADDLE("unsaddle"),

    @SerializedName("whine")
    WHINE("whine");

    override fun toString() = s
}