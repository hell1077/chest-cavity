package fr.chestcavityopener;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Pouvoirs donnés par les organes des autres mobs placés dans la cage thoracique du joueur. */
public final class ModPowers {
    private static final Map<String, Holder<MobEffect>> POWERS = Map.ofEntries(
            Map.entry("minecraft:spider", MobEffects.JUMP_BOOST),
            Map.entry("minecraft:rabbit", MobEffects.JUMP_BOOST),
            Map.entry("minecraft:skeleton", MobEffects.SPEED),
            Map.entry("minecraft:horse", MobEffects.SPEED),
            Map.entry("minecraft:zombie", MobEffects.STRENGTH),
            Map.entry("minecraft:wolf", MobEffects.STRENGTH),
            Map.entry("minecraft:creeper", MobEffects.RESISTANCE),
            Map.entry("minecraft:iron_golem", MobEffects.RESISTANCE),
            Map.entry("minecraft:enderman", MobEffects.SLOW_FALLING),
            Map.entry("minecraft:chicken", MobEffects.SLOW_FALLING),
            Map.entry("minecraft:blaze", MobEffects.FIRE_RESISTANCE),
            Map.entry("minecraft:dolphin", MobEffects.DOLPHINS_GRACE),
            Map.entry("minecraft:squid", MobEffects.WATER_BREATHING),
            Map.entry("minecraft:cod", MobEffects.WATER_BREATHING),
            Map.entry("minecraft:salmon", MobEffects.WATER_BREATHING),
            Map.entry("minecraft:bat", MobEffects.NIGHT_VISION),
            Map.entry("minecraft:cat", MobEffects.NIGHT_VISION),
            Map.entry("minecraft:cow", MobEffects.REGENERATION),
            Map.entry("minecraft:pig", MobEffects.ABSORPTION),
            Map.entry("minecraft:sheep", MobEffects.HEALTH_BOOST));

    /** À appeler toutes les 40 ticks. 5 organes ou plus de la même origine = niveau II. */
    public static void apply(ServerPlayer player) {
        List<ItemStack> organs = player.getAttached(ModAttachments.ORGANS);
        if (organs == null) return;

        Map<String, Integer> counts = new HashMap<>();
        for (ItemStack s : organs) {
            if (s.isEmpty()) continue;
            Identifier origin = s.get(ModComponents.ORIGIN);
            if (origin == null) continue;
            counts.merge(origin.toString(), s.getCount(), Integer::sum);
        }
        counts.forEach((origin, count) -> {
            Holder<MobEffect> effect = POWERS.get(origin);
            if (effect == null) return;
            int amplifier = count >= 5 ? 1 : 0;
            player.addEffect(new MobEffectInstance(effect, 100, amplifier, true, false, true));
        });
    }

    private ModPowers() {}
}
