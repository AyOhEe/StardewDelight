package io.github.ayohee.stardewdelight;

import io.github.ayohee.stardewdelight.content.producebag.ProduceBagItem;
import io.github.ayohee.stardewdelight.content.producebag.ProduceBagScreen;
import io.github.ayohee.stardewdelight.register.SDItems;
import io.github.ayohee.stardewdelight.register.SDMenus;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.event.village.WandererTradesEvent;

@EventBusSubscriber(modid = StardewDelight.MODID)
public class SDModEvents {
    @SubscribeEvent
    public static void commonSetup(FMLCommonSetupEvent event) {
        // Yet empty.
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        event.getRareTrades().add(new VillagerTrades.ItemsForEmeralds(SDItems.RARE_SEED.asItem(), 5, 1, 1, 1));
        event.getRareTrades().add(new VillagerTrades.ItemsForEmeralds(SDItems.QI_BEAN.asItem(), 5, 1, 1, 1));
    }

    @SubscribeEvent
    public static void onVillagerTrades(VillagerTradesEvent event) {
        if (event.getType() == VillagerProfession.FARMER) {
            event.getTrades().get(1).add(new VillagerTrades.ItemsForEmeralds(SDItems.SEED_PACKET.asItem(), 2, 1, 3, 1));
        }
    }

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        ProduceBagItem.registerCapabilities(event);
    }
}
