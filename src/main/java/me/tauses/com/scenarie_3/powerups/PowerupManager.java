package me.tauses.com.scenarie_3.powerups;

import org.bukkit.Material;
import org.bukkit.entity.Boat;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.util.Vector;

public class PowerupManager implements Listener {

    @EventHandler
    public void onMove(VehicleMoveEvent event) {
        if (!(event.getVehicle() instanceof Boat boat)) return;
        var below = boat.getLocation().subtract(0, 1, 0).getBlock().getType();

        switch (below) {
            case EMERALD_BLOCK -> applyBoost(boat);
            case REDSTONE_BLOCK -> applySlow(boat);
            case SLIME_BLOCK -> applyJump(boat);
        }
    }

    private void applyBoost(Boat boat) {
        boat.setVelocity(boat.getVelocity().multiply(1.7));
    }

    private void applySlow(Boat boat) {
        boat.setVelocity(boat.getVelocity().multiply(0.6));
    }

    private void applyJump(Boat boat) {
        boat.setVelocity(boat.getVelocity().setY(1.2));
    }
}
