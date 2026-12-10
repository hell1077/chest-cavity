package fr.chestcavityopener;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public class ChestCavityOpenerMod implements ModInitializer {
    public static final String MOD_ID = "chest_cavity_opener";

    @Override
    public void onInitialize() {
        ModConfig.load();
        ModComponents.init();
        ModItems.init();
        ModAttachments.init();
        ModCreativeTab.init();

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 40 != 0) return;
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                ModPowers.apply(player);
            }
        });
    }
}
