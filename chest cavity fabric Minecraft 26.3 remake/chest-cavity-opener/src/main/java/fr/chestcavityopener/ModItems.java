package fr.chestcavityopener;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public final class ModItems {
    // Outil à durabilité infinie (aucune propriété durability, jamais de hurtAndBreak)
    public static final Item CHEST_CAVITY_OPENER = register("chest_cavity_opener",
            ChestCavityOpenerItem::new, new Item.Properties().stacksTo(1));

    public static final Item HEART = organ("heart");
    public static final Item LUNG = organ("lung");
    public static final Item LIVER = organ("liver");
    public static final Item KIDNEY = organ("kidney");
    public static final Item STOMACH = organ("stomach");
    public static final Item INTESTINE = organ("intestine");
    public static final Item SPLEEN = organ("spleen");

    private static Item organ(String name) {
        return register(name, Item::new, new Item.Properties().stacksTo(16));
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
        Identifier id = Identifier.fromNamespaceAndPath(ChestCavityOpenerMod.MOD_ID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
    }

    public static void init() {}

    private ModItems() {}
}
