package me.tauses.com.scenarie_3.ai;

import org.bukkit.Location;
import org.bukkit.entity.Boat;
import org.bukkit.util.Vector;

import java.util.List;

public class AIRacer {

    private final Boat boat;
    private final List<Location> path;
    private int index = 0;

    public AIRacer(Boat boat, List<Location> path) {
        this.boat = boat;
        this.path = path;
    }

    public void tick() {
        if (index >= path.size()) return;

        Location target = path.get(index);
        Vector direction = target.toVector().subtract(boat.getLocation().toVector()).normalize();

        boat.setVelocity(direction.multiply(2));

        // Reached waypoint?
        if (boat.getLocation().distance(target) < 2) {
            index++;
        }
    }
}