package me.tauses.com.scenarie_3.track;

import org.bukkit.Material;
import org.bukkit.entity.Boat;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.util.Vector;

public class DynamicIceGenerator implements Listener {

    @EventHandler
    public void onMove(VehicleMoveEvent event) {
        if (!(event.getVehicle() instanceof Boat boat)) return;
        if (boat.getPassengers().isEmpty()) return;

        Vector dir = boat.getLocation().getDirection().normalize();
        var loc = boat.getLocation().add(dir.multiply(2)).clone();
        loc.setY(loc.getY() - 1);

        if (loc.getBlock().getType() == Material.AIR ||
                loc.getBlock().isPassable()) {

            loc.getBlock().setType(Material.BLUE_ICE);
        }
    }
}
