package me.tauses.com.scenarie_3.Models;

import me.tauses.com.scenarie_3.Enum.CheckpointType;
import org.bukkit.Location;

public class Checkpoint {

    private final Location location;
    private final CheckpointType type;

    public Checkpoint(Location location, CheckpointType type) {
        this.location = location;
        this.type = type;
    }

    public Location getLocation() {
        return location;
    }

    public CheckpointType getType() {
        return type;
    }
}

