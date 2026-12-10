package fr.chestcavityopener;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * config/chest_cavity_opener.properties
 * allowOpenOtherPlayers : par défaut true en solo/LAN, false sur serveur dédié.
 */
public final class ModConfig {
    public static boolean allowOpenOtherPlayers = true;

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("chest_cavity_opener.properties");
        boolean def = FabricLoader.getInstance().getEnvironmentType() != EnvType.SERVER;
        Properties props = new Properties();
        try {
            if (Files.exists(path)) {
                try (var in = Files.newInputStream(path)) {
                    props.load(in);
                }
            } else {
                props.setProperty("allowOpenOtherPlayers", String.valueOf(def));
                try (var out = Files.newOutputStream(path)) {
                    props.store(out, "Chest Cavity Opener - allowOpenOtherPlayers: autoriser l'ouverture des autres joueurs");
                }
            }
        } catch (IOException ignored) {
        }
        allowOpenOtherPlayers = Boolean.parseBoolean(props.getProperty("allowOpenOtherPlayers", String.valueOf(def)));
    }

    private ModConfig() {}
}
