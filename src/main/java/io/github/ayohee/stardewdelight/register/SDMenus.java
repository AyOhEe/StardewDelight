package io.github.ayohee.stardewdelight.register;

import io.github.ayohee.stardewdelight.content.producebag.ProduceBagMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

import java.util.function.Supplier;

import static io.github.ayohee.stardewdelight.register.SDRegistries.MENU_TYPES;

public class SDMenus {
    public static final Supplier<MenuType<ProduceBagMenu>> PRODUCE_BAG_MENU = MENU_TYPES.register(
            "produce_bag_menu",
            () -> new MenuType<>(ProduceBagMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );

    /*----- STATIC INITIALIZER -----*/
    public static void register() { }
}
