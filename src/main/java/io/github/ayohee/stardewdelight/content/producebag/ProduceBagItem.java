package io.github.ayohee.stardewdelight.content.producebag;

import io.github.ayohee.stardewdelight.register.SDDataComponents;
import io.github.ayohee.stardewdelight.register.SDItems;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.items.ComponentItemHandler;

public class ProduceBagItem extends Item {
    public static final int PRODUCE_BAG_SLOTS = 18;

    public ProduceBagItem(Properties properties) {
        super(properties);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerItem(
                Capabilities.ItemHandler.ITEM,
                (itemStack, context) -> new ComponentItemHandler(itemStack, SDDataComponents.PRODUCE_BAG_CONTENTS, PRODUCE_BAG_SLOTS),
                SDItems.PRODUCE_BAG
        );
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack held = player.getItemInHand(usedHand);
        if (usedHand == InteractionHand.OFF_HAND) {
            return InteractionResultHolder.pass(held);
        }

        if (!level.isClientSide() && player instanceof ServerPlayer sPlayer) {
            sPlayer.openMenu(new SimpleMenuProvider(
                    (containerID, playerInventory, p) -> new ProduceBagMenu(containerID, playerInventory, held.getCapability(Capabilities.ItemHandler.ITEM)),
                    held.getHoverName()
            ));
        }
        return InteractionResultHolder.sidedSuccess(held, level.isClientSide());
    }
}
