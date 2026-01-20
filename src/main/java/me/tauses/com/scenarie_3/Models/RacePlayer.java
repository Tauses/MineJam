package me.tauses.com.scenarie_3.Models;

import org.bukkit.entity.Player;

public class RacePlayer {

    private final Player player;
    private int checkpointIndex = 0;
    private boolean finished = false;

    public RacePlayer(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public int getCheckpointIndex() {
        return checkpointIndex;
    }

    public void advanceCheckpoint() {
        checkpointIndex++;
    }

    public boolean hasFinished() {
        return finished;
    }

    public void finish() {
        this.finished = true;
    }
}

