package io.github.ayohee.stardewdelight.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import io.github.ayohee.stardewdelight.register.SDMobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class PlayerMixin {
    @Inject(method="aiStep", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;)Ljava/util/List;", shift = At.Shift.BEFORE))
    private void stardewdelight$aiStep(CallbackInfo ci, @Local LocalRef<AABB> aabb) {
        Player player = (Player)(Object)(this);
        if (player.hasEffect(SDMobEffects.MAGNETISM_EFFECT)) {
            aabb.set(aabb.get().inflate(1, 0.5, 1));
        }
    }
}
