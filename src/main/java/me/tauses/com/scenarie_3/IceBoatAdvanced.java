package me.tauses.com.scenarie_3;

import org.bukkit.plugin.java.JavaPlugin;
import me.tauses.com.scenarie_3.ai.AITask;
import me.tauses.com.scenarie_3.physics.BoatPhysicsManager;
import me.tauses.com.scenarie_3.powerups.PowerupManager;
import me.tauses.com.scenarie_3.track.DynamicIceGenerator;


public class IceBoatAdvanced extends JavaPlugin {

    @Override
    public void onEnable() {

        getLogger().info("IceBoatAdvanced enabled!");

        getServer().getPluginManager().registerEvents(new BoatPhysicsManager(), this);
        getServer().getPluginManager().registerEvents(new PowerupManager(), this);
        getServer().getPluginManager().registerEvents(new DynamicIceGenerator(), this);

        // AI example — empty for now
        // new AITask(racers).runTaskTimer(this, 1, 1);
    }
}
