package fr.chestcavityopener;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

/**
 * - Clic droit sur un mob ou un joueur : ouvre sa cage thoracique (coffre 3 lignes).
 *   Les joueurs ne peuvent être ouverts que si allowOpenOtherPlayers = true dans la config.
 * - Clic droit dans le vide : ouvre sa propre cage thoracique.
 * - Retirer le coeur tue le propriétaire. Durabilité infinie.
 * - Les organes d'un autre mob placés dans sa cage donnent le pouvoir de ce mob.
 */
public class ChestCavityOpenerItem extends Item {
    private static final int SIZE = 27;

    public ChestCavityOpenerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel server) {
            openCavity(server, player, player);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (!target.isAlive()) {
            return InteractionResult.PASS;
        }
        if (!(player.level() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        if (target instanceof Player && !ModConfig.allowOpenOtherPlayers) {
            player.displayClientMessage(Component.translatable("message.chest_cavity_opener.players_disabled"), true);
            return InteractionResult.FAIL;
        }
        openCavity(level, player, target);
        return InteractionResult.SUCCESS;
    }

    private static void openCavity(ServerLevel level, Player opener, LivingEntity target) {
        List<ItemStack> saved = target.getAttached(ModAttachments.ORGANS);
        if (saved == null || saved.size() != SIZE) {
            saved = generateOrgans(target);
            target.setAttached(ModAttachments.ORGANS, saved);
        }

        SimpleContainer container = new SimpleContainer(SIZE);
        for (int i = 0; i < SIZE; i++) {
            container.setItem(i, saved.get(i).copy());
        }
        // Listener ajouté après le remplissage pour ne pas se déclencher à l'ouverture
        container.addListener(c -> {
            List<ItemStack> now = new ArrayList<>(SIZE);
            boolean hasHeart = false;
            for (int i = 0; i < SIZE; i++) {
                ItemStack s = c.getItem(i);
                now.add(s.copy());
                if (s.is(ModItems.HEART)) hasHeart = true;
            }
            target.setAttached(ModAttachments.ORGANS, now);
            if (!hasHeart && target.isAlive()) {
                target.kill(level);
            }
        });

        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                SoundEvents.CHEST_OPEN, SoundSource.PLAYERS, 0.8F, 0.7F);

        Component title = target == opener
                ? Component.translatable("container.chest_cavity_opener.own_cavity")
                : Component.translatable("container.chest_cavity_opener.cavity", target.getDisplayName());
        opener.openMenu(new SimpleMenuProvider(
                (id, inv, p) -> ChestMenu.threeRows(id, inv, container), title));
    }

    private static List<ItemStack> generateOrgans(LivingEntity target) {
        Identifier origin = BuiltInRegistries.ENTITY_TYPE.getKey(target.getType());
        List<ItemStack> list = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE; i++) list.add(ItemStack.EMPTY);
        list.set(11, organ(ModItems.LIVER, target, origin));
        list.set(12, organ(ModItems.LUNG, target, origin));
        list.set(13, organ(ModItems.HEART, target, origin));
        list.set(14, organ(ModItems.LUNG, target, origin));
        list.set(15, organ(ModItems.SPLEEN, target, origin));
        list.set(19, organ(ModItems.KIDNEY, target, origin));
        list.set(21, organ(ModItems.STOMACH, target, origin));
        list.set(22, organ(ModItems.INTESTINE, target, origin));
        list.set(23, organ(ModItems.KIDNEY, target, origin));
        return list;
    }

    private static ItemStack organ(Item item, LivingEntity owner, Identifier origin) {
        ItemStack stack = new ItemStack(item);
        stack.set(ModComponents.ORIGIN, origin);
        stack.set(DataComponents.ITEM_NAME, Component.translatable(
                "item.chest_cavity_opener.organ_of",
                Component.translatable(item.getDescriptionId()),
                owner.getType().getDescription()));
        return stack;
    }
}
