package me.tauses.com.scenarie_2;

import org.bukkit.plugin.java.JavaPlugin;

public final class IceBoatRace extends JavaPlugin {

    private RaceManager raceManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        raceManager = new RaceManager(this);

        getCommand("race").setExecutor(new RaceCommand(raceManager));
        getServer().getPluginManager().registerEvents(
                new CheckpointListener(raceManager), this
        );

        getLogger().info("IceBoatRace enabled!");
    }

    public RaceManager getRaceManager() {
        return raceManager;
    }
}
