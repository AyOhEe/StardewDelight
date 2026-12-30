package io.github.ayohee.stardewdelight.register;

import io.github.ayohee.stardewdelight.content.effects.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.registries.DeferredHolder;

import static io.github.ayohee.stardewdelight.register.SDRegistries.MOB_EFFECTS;

public class SDMobEffects {
    public static final DeferredHolder<MobEffect, GarlicEffect> GARLIC_EFFECT = MOB_EFFECTS.register("garlic",
            () -> new GarlicEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, MonsterMuskEffect> MONSTER_MUSK_EFFECT = MOB_EFFECTS.register("monster_musk",
            () -> new MonsterMuskEffect(MobEffectCategory.HARMFUL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, MagnetismEffect> MAGNETISM_EFFECT = MOB_EFFECTS.register("magnetism",
            () -> new MagnetismEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, ImmunityEffect> IMMUNITY_EFFECT = MOB_EFFECTS.register("immunity",
            () -> new ImmunityEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF)
    );
    public static final DeferredHolder<MobEffect, TipsyEffect> TIPSY_EFFECT = MOB_EFFECTS.register("tipsy",
            () -> (TipsyEffect) new TipsyEffect(MobEffectCategory.NEUTRAL, 0xFFFFFF)
                    .addAttributeModifier(Attributes.ATTACK_DAMAGE, ResourceLocation.withDefaultNamespace("effect.strength"), 3.0, AttributeModifier.Operation.ADD_VALUE)
                    .addAttributeModifier(Attributes.MOVEMENT_SPEED, ResourceLocation.withDefaultNamespace("effect.slowness"), -0.15F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
    );

    public static void register() { }
}
