package fr.chestcavityopener;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModCreativeTab {
    public static final ResourceKey<CreativeModeTab> KEY = ResourceKey.create(Registries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ChestCavityOpenerMod.MOD_ID, "main"));

    public static void init() {
        CreativeModeTab tab = FabricItemGroup.builder()
                .title(Component.translatable("itemGroup.chest_cavity_opener"))
                .icon(() -> new ItemStack(ModItems.CHEST_CAVITY_OPENER))
                .displayItems((params, output) -> {
                    output.accept(ModItems.CHEST_CAVITY_OPENER);
                    output.accept(ModItems.HEART);
                    output.accept(ModItems.LUNG);
                    output.accept(ModItems.LIVER);
                    output.accept(ModItems.KIDNEY);
                    output.accept(ModItems.STOMACH);
                    output.accept(ModItems.INTESTINE);
                    output.accept(ModItems.SPLEEN);
                })
                .build();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, KEY, tab);
    }

    private ModCreativeTab() {}
}
