package io.github.ayohee.stardewdelight.register;

import io.github.ayohee.stardewdelight.content.effects.GarlicEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredHolder;

import static io.github.ayohee.stardewdelight.register.SDRegistries.MOB_EFFECTS;

public class SDMobEffects {
    public static final DeferredHolder<MobEffect, GarlicEffect> GARLIC_EFFECT = MOB_EFFECTS.register("garlic",
            () -> new GarlicEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, GarlicEffect> MONSTER_MUSK_EFFECT = MOB_EFFECTS.register("monster_musk",
            () -> new GarlicEffect(MobEffectCategory.HARMFUL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, GarlicEffect> MAGNETISM_EFFECT = MOB_EFFECTS.register("magnetism",
            () -> new GarlicEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, GarlicEffect> IMMUNITY_EFFECT = MOB_EFFECTS.register("immunity",
            () -> new GarlicEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, GarlicEffect> TIPSY_EFFECT = MOB_EFFECTS.register("tipsy",
            () -> new GarlicEffect(MobEffectCategory.NEUTRAL, 0xFFFFFF)
    );

    public static void register() { }
}
