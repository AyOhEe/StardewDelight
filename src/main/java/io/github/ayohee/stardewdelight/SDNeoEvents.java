package io.github.ayohee.stardewdelight;

import io.github.ayohee.stardewdelight.register.SDBlocks;
import io.github.ayohee.stardewdelight.register.SDMobEffects;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

public class SDNeoEvents {
    @SubscribeEvent
    public static void onToolUse(BlockEvent.BlockToolModificationEvent event) {
        BlockState originalState = event.getState();
        ResourceLocation blockRL = BuiltInRegistries.BLOCK.getKeyOrNull(event.getState().getBlock());
        if (event.getItemAbility() == ItemAbilities.AXE_STRIP && SDBlocks.STRIPPABLES.containsKey(blockRL)) {
            BlockState stripped = SDBlocks.STRIPPABLES.get(blockRL).get().setValue(BlockStateProperties.AXIS, originalState.getValue(BlockStateProperties.AXIS));
            event.setFinalState(stripped);
        }
    }

    @SubscribeEvent
    public static void onMobEffectApplicable(MobEffectEvent.Applicable event) {
        if (event.getEntity().hasEffect(SDMobEffects.IMMUNITY_EFFECT)) {
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
        if (!(event.getEntity() instanceof Player) && event.getEffectInstance().is(SDMobEffects.MAGNETISM_EFFECT)) {
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
    }
}
