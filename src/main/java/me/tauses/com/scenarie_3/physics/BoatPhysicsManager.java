package me.tauses.com.scenarie_3.physics;

import org.bukkit.entity.Boat;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleMoveEvent;
import org.bukkit.util.Vector;

public class BoatPhysicsManager implements Listener {

    private static final double ACCELERATION = 1.25;
    private static final double DRAG = 0.98;
    private static final double MAX_SPEED = 3.5;

    @EventHandler
    public void onBoatMove(VehicleMoveEvent event) {
        if (!(event.getVehicle() instanceof Boat boat)) return;
        if (boat.getPassengers().isEmpty()) return;

        Vector v = boat.getVelocity();

        // Arcadey acceleration
        Vector accel = v.clone().normalize().multiply(ACCELERATION * 0.02);
        v.add(accel);

        // Drag to avoid infinite speed
        v.multiply(DRAG);

        // Cap top speed
        if (v.length() > MAX_SPEED) {
            v = v.normalize().multiply(MAX_SPEED);
        }

        boat.setVelocity(v);
    }
}
