package fr.chestcavityopener;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public final class ModAttachments {
    /** Contenu (27 slots) de la cage thoracique d'une entité, sauvegardé avec elle. */
    public static final AttachmentType<List<ItemStack>> ORGANS = AttachmentRegistry.createPersistent(
            Identifier.fromNamespaceAndPath(ChestCavityOpenerMod.MOD_ID, "organs"),
            ItemStack.OPTIONAL_CODEC.listOf());

    public static void init() {}

    private ModAttachments() {}
}
