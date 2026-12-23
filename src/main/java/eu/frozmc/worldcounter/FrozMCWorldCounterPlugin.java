package eu.frozmc.worldcounter;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FrozMCWorldCounterPlugin extends JavaPlugin {

    private WorldExpansion expansion;

    @Override
    public void onEnable() {
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") == null) {
            getLogger().warning("Brak PlaceholderAPI - wylaczam FrozMCWorldCounter.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        this.expansion = new WorldExpansion(this);
        this.expansion.register();
    }

    @Override
    public void onDisable() {
        if (this.expansion != null) {
            this.expansion.unregister();
        }
    }

    private static final class WorldExpansion extends PlaceholderExpansion {

        private final FrozMCWorldCounterPlugin plugin;

        private WorldExpansion(FrozMCWorldCounterPlugin plugin) {
            this.plugin = plugin;
        }

        @Override
        public @NotNull String getIdentifier() {
            return "frozmc";
        }

        @Override
        public @NotNull String getAuthor() {
            return "FrozMC";
        }

        @Override
        public @NotNull String getVersion() {
            return plugin.getPluginMeta().getVersion();
        }

        @Override
        public boolean persist() {
            return true;
        }

        @Override
        public @Nullable String onPlaceholderRequest(org.bukkit.entity.Player player, @NotNull String params) {
            String worldName = switch (params.toLowerCase()) {
                case "world_pvp", "pvp" -> "pvp";
                case "world_anarchiaffa", "anarchiaffa" -> "anarchiaffa";
                default -> null;
            };

            if (worldName == null) {
                return null;
            }

            World world = Bukkit.getWorld(worldName);
            if (world == null) {
                return "0";
            }
            return String.valueOf(world.getPlayers().size());
        }
    }
}
