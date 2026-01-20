package me.tauses.com.scenarie_3.managers;

import me.tauses.com.scenarie_3.Enum.CheckpointType;
import me.tauses.com.scenarie_3.Models.Checkpoint;
import org.bukkit.Location;

import java.util.ArrayList;
import java.util.List;

public class CheckpointManager {

    private final List<Checkpoint> checkpoints = new ArrayList<>();
    private Checkpoint goalCheckpoint;

    public void addCheckpoint(Location location) {
        checkpoints.add(new Checkpoint(location, CheckpointType.CHECKPOINT));
    }

    public void setGoal(Location location) {
        this.goalCheckpoint = new Checkpoint(location, CheckpointType.GOAL);
    }

    public List<Checkpoint> getCheckpoints() {
        return checkpoints;
    }

    public Checkpoint getGoal() {
        return goalCheckpoint;
    }

    public boolean hasGoal() {
        return goalCheckpoint != null;
    }

    public void clear() {
        checkpoints.clear();
        goalCheckpoint = null;
    }
}
