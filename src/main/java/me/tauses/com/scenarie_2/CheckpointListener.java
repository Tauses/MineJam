package me.tauses.com.scenarie_2;

import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class CheckpointListener implements Listener {

    private final RaceManager raceManager;

    public CheckpointListener(RaceManager raceManager) {
        this.raceManager = raceManager;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        var p = event.getPlayer();

        if (!raceManager.isInRace(p)) return;

        var data = raceManager.getRace(p);

        int checkpointIndex = data.getCurrentCheckpoint();
        Location target = raceManager.getCheckpoints().get(checkpointIndex);

        if (p.getLocation().distance(target) < 2) {
            raceManager.checkpointReached(p, checkpointIndex);
        }
    }
}
