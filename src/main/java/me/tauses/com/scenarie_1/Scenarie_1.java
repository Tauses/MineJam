package me.tauses.com.scenarie_1;

import org.bukkit.plugin.java.JavaPlugin;

public final class Scenarie_1 extends JavaPlugin {
    private static Scenarie_1 instance;

    public static Scenarie_1 getInstance() {
        return instance;
    }
    @Override
    public void onEnable() {
        getLogger().info("IceBoatBasics loaded!");
        instance = this;
        // Register listeners
        getServer().getPluginManager().registerEvents(new BoatSpeedListener(this), this);
        getServer().getPluginManager().registerEvents(new RideCowListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("IceBoatBasics unloaded.");
    }
}
