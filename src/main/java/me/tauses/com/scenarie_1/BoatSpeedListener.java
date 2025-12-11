package me.tauses.com.scenarie_1;

import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.entity.Boat;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public class BoatSpeedListener implements Listener {

    private final JavaPlugin plugin;
    private static final double SPEED_MULTIPLIER = 10.0; // hvor hurtigt båden går
    private static final double KICK_FORCE = 0.2;       // startkraft hvis båden står stille

    public BoatSpeedListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBoatMove(VehicleMoveEvent event) {
        if (!(event.getVehicle() instanceof Boat boat)) return;

        Vector vel = boat.getVelocity();

        // Hvis båden står stille, giv den et lille kick
        if (vel.length() < 0.05) {
            Vector direction = boat.getLocation().getDirection();
            direction.setY(0);
            if (direction.lengthSquared() == 0) direction = new Vector(0, 0, 1);
            direction.normalize();
            vel = direction.multiply(KICK_FORCE);
        }

        Vector boosted = vel.multiply(SPEED_MULTIPLIER);

        // Sæt velocity 1 tick senere for at ignorere vanilla clamp
        Bukkit.getScheduler().runTask(plugin, () -> {
            if (boat.isValid()) {
                boat.setVelocity(boosted);
            }
        });
    }
}