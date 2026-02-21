package net.sas.avelwinter.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;

public class ModEffects {

    public static final RegistryEntry<StatusEffect> SHADOWGLOWING = registerStatusEffect("shadowglowing",
            new ShadowGlowingEffect(StatusEffectCategory.NEUTRAL, 0x202020));



    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(AvelWinter.MOD_ID, name), statusEffect);
    }

    public static void registerEffects(){
        AvelWinter.LOGGER.info("Registering Mod Effects for " + AvelWinter.MOD_ID);
    }
}
