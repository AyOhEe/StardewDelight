package io.github.ayohee.stardewdelight.register;

import net.minecraft.core.component.DataComponentType;

import java.util.function.UnaryOperator;

import static io.github.ayohee.stardewdelight.register.SDRegistries.DATA_COMPONENT_TYPES;

public class SDDataComponents {
    private static <T> DataComponentType<T> register(String name, UnaryOperator<DataComponentType.Builder<T>> builder) {
        DataComponentType<T> type = builder.apply(DataComponentType.builder()).build();
        DATA_COMPONENT_TYPES.register(name, () -> type);
        return type;
    }

    public static void register() { }
}
