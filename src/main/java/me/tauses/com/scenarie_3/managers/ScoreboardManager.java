package me.tauses.com.scenarie_3.managers;

import me.tauses.com.scenarie_3.Models.RacePlayer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ScoreboardManager {

    private final RaceManager raceManager;
    private final Map<UUID, Scoreboard> playerBoards = new HashMap<>();
    private BukkitRunnable updateTask;
    private final JavaPlugin plugin;

    public ScoreboardManager(RaceManager raceManager, JavaPlugin plugin) {
        this.raceManager = raceManager;
        this.plugin = plugin;
    }

    /* -------------------- START -------------------- */
    public void start() {
        stop(); // stop evt. gammel task

        updateTask = new BukkitRunnable() {
            @Override
            public void run() {
                updateAll();
            }
        };
        updateTask.runTaskTimer(plugin, 0L, 20L); // opdater hver sekund
    }

    /* -------------------- STOP -------------------- */
    public void stop() {
        if (updateTask != null) {
            updateTask.cancel();
            updateTask = null;
        }
        for (UUID uuid : playerBoards.keySet()) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                player.setScoreboard(Bukkit.getScoreboardManager().getMainScoreboard());
            }
        }
        playerBoards.clear();
    }

    /* -------------------- UPDATE -------------------- */
    private void updateAll() {
        for (RacePlayer rp : raceManager.getRacePlayers()) {
            Player player = rp.getPlayer();
            Scoreboard board = playerBoards.computeIfAbsent(player.getUniqueId(), k -> Bukkit.getScoreboardManager().getNewScoreboard());

            Objective obj = board.getObjective("raceScore");
            if (obj == null) {
                obj = board.registerNewObjective("raceScore", "dummy", "§6🏁 Race");
                obj.setDisplaySlot(DisplaySlot.SIDEBAR);
            }

            obj.getScore("Tid:").setScore((int) ((System.currentTimeMillis() - raceManager.getRaceStartTime()) / 1000));
            obj.getScore("Checkpoint:").setScore(rp.getCheckpointIndex());
            obj.getScore("Total Checkpoints:").setScore(raceManager.getCheckpointManager().getCheckpoints().size());
            obj.getScore("Wins:").setScore(0);

            player.setScoreboard(board);
        }
    }

}
