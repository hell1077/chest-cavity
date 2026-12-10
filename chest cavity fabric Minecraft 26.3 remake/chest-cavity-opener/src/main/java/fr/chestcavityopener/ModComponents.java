package fr.chestcavityopener;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModComponents {
    /** Type d'entité d'où vient l'organe (ex. minecraft:spider). */
    public static final DataComponentType<Identifier> ORIGIN = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(ChestCavityOpenerMod.MOD_ID, "origin"),
            DataComponentType.<Identifier>builder()
                    .persistent(Identifier.CODEC)
                    .networkSynchronized(Identifier.STREAM_CODEC)
                    .build());

    public static void init() {}

    private ModComponents() {}
}
