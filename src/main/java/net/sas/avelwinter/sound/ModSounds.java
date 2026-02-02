package net.sas.avelwinter.sound;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;

public class ModSounds {
    public static final SoundEvent CHAOS_CONTROL = registerSoundEvent("chaos_control_cooldown");
    public static final SoundEvent BLUEWOLF_ATACK = registerSoundEvent("bluewolf_atack");
    public static final SoundEvent BLUEWOLF_CLOSE = registerSoundEvent("bluewolf_close");
    public static final SoundEvent BLUEWOLF_GET_DAMAGE = registerSoundEvent("bluewolf_get_damage");
    public static final SoundEvent BLUEWOLF_WALK = registerSoundEvent("bluewolf_walk");
    public static final SoundEvent WALKING_CACTUS_DEATH = registerSoundEvent("walking_cactus_death");
    public static final SoundEvent PIVO_DAVIDA = registerSoundEvent("pivo_davida");




    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = new Identifier(AvelWinter.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        AvelWinter.LOGGER.info("Registering Sounds for " + AvelWinter.MOD_ID);
    }
}
