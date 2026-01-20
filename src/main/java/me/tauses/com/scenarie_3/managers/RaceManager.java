package me.tauses.com.scenarie_3.managers;

import me.tauses.com.scenarie_3.Enum.RaceState;
import me.tauses.com.scenarie_3.Models.Checkpoint;
import me.tauses.com.scenarie_3.Models.RacePlayer;
import me.tauses.com.scenarie_3.Particles.CheckpointParticles;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RaceManager {

    private RaceState state = RaceState.WAITING;
    private final Map<UUID, RacePlayer> players = new HashMap<>();
    private long raceStartTime;


    private final CheckpointManager checkpointManager;
    private final ObstacleManager obstacleManager;
    private final MessageManager messageManager;
    private final CheckpointParticles checkpointParticles;
    private final PowerupManager powerupManager;
    private ScoreboardManager scoreboardManager;

    public RaceManager(
            CheckpointManager checkpointManager,
            ObstacleManager obstacleManager,
            MessageManager messageManager,
            CheckpointParticles checkpointParticles,
            PowerupManager powerupManager,
            ScoreboardManager scoreboardManager
    ) {
        this.checkpointManager = checkpointManager;
        this.obstacleManager = obstacleManager;
        this.messageManager = messageManager;
        this.checkpointParticles = checkpointParticles;
        this.powerupManager = powerupManager;
        this.scoreboardManager = scoreboardManager;
    }

    /* -------------------- STATE -------------------- */
    public RaceState getState() { return state; }
    public boolean isRunning() { return state == RaceState.RUNNING; }
    public long getRaceStartTime() { return raceStartTime; }
    public CheckpointManager getCheckpointManager() { return checkpointManager; }

    /* -------------------- PLAYER -------------------- */
    public boolean join(Player player) {
        if (state != RaceState.WAITING) return false;
        players.put(player.getUniqueId(), new RacePlayer(player));
        return true;
    }

    public void leave(Player player) {
        players.remove(player.getUniqueId());
    }

    public Collection<Player> getPlayers() {
        return players.values().stream().map(RacePlayer::getPlayer).toList();
    }

    /* -------------------- RACE CONTROL -------------------- */
    public boolean startRace() {
        if (state != RaceState.WAITING) return false;
        if (checkpointManager.getCheckpoints().isEmpty()) return false;
        if (!checkpointManager.hasGoal()) return false;

        state = RaceState.RUNNING;
        raceStartTime = System.currentTimeMillis();

        // Start obstacles, partikler, beskeder
        obstacleManager.start();
        checkpointParticles.start();
        messageManager.raceStarted(getPlayers());

        // Start ScoreboardManager (plugin-reference er allerede gemt i ScoreboardManager)
        scoreboardManager.start();

        return true;
    }

    public void stopRace() {
        obstacleManager.stop();
        checkpointParticles.stop();
        scoreboardManager.stop();
        players.clear();
        state = RaceState.WAITING;
        powerupManager.stop();
    }

    /* -------------------- CHECKPOINT LOGIC -------------------- */
    public void handleCheckpoint(Player player) {
        RacePlayer racePlayer = players.get(player.getUniqueId());
        if (racePlayer == null || racePlayer.hasFinished()) return;

        int current = racePlayer.getCheckpointIndex();
        int total = checkpointManager.getCheckpoints().size();

        // Advance checkpoint
        racePlayer.advanceCheckpoint();
        messageManager.checkpointReached(player, current + 1, total);

        // ---------- SPAWN POWERUP ---------- //
        Checkpoint cp = checkpointManager.getCheckpoints().get(current);
        Location spawnLoc = cp.getLocation().clone().add(0, 1, 0); // lidt over checkpoint
        powerupManager.spawnPowerup(spawnLoc, Material.FEATHER);
    }

    public void handleGoal(Player player) {
        RacePlayer racePlayer = players.get(player.getUniqueId());
        if (racePlayer == null || racePlayer.hasFinished()) return;

        racePlayer.finish();
        state = RaceState.FINISHED;

        long finishTime = System.currentTimeMillis() - raceStartTime;
        messageManager.raceWon(player, finishTime);

        stopRace();
    }

    public void setScoreboardManager(ScoreboardManager scoreboardManager) {
        this.scoreboardManager = scoreboardManager;
    }

    public RacePlayer getRacePlayer(Player player) {
        return players.get(player.getUniqueId());
    }

    public Collection<RacePlayer> getRacePlayers() {
        return players.values();
    }


}
