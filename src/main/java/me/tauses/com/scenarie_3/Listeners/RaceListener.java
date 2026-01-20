package me.tauses.com.scenarie_3.Listeners;

import me.tauses.com.scenarie_3.Models.Checkpoint;
import me.tauses.com.scenarie_3.Models.RacePlayer;
import me.tauses.com.scenarie_3.managers.CheckpointManager;
import me.tauses.com.scenarie_3.managers.RaceManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class RaceListener implements Listener {

    private final RaceManager raceManager;
    private final CheckpointManager checkpointManager;
    private final double checkpointRadius = 3.0; // radius for at “ramme” checkpoint

    public RaceListener(RaceManager raceManager, CheckpointManager checkpointManager) {
        this.raceManager = raceManager;
        this.checkpointManager = checkpointManager;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();

        // Tjek kun hvis race kører
        if (!raceManager.isRunning()) return;

        RacePlayer racePlayer = raceManager.getRacePlayer(player);
        if (racePlayer == null) return;

        // Tjek næste checkpoint
        int index = racePlayer.getCheckpointIndex();
        if (index < checkpointManager.getCheckpoints().size()) {
            Checkpoint checkpoint = checkpointManager.getCheckpoints().get(index);
            if (player.getLocation().distance(checkpoint.getLocation()) <= checkpointRadius) {
                raceManager.handleCheckpoint(player);
            }
        }

        // Tjek goal
        Checkpoint goal = checkpointManager.getGoal();
        if (goal != null &&
                !racePlayer.hasFinished() &&
                player.getLocation().distance(goal.getLocation()) <= checkpointRadius) {
            raceManager.handleGoal(player);
        }
    }

}

