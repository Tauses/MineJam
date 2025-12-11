package me.tauses.com.scenarie_3.race;

import me.tauses.com.scenarie_3.ui.ActionBarTimer;
import me.tauses.com.scenarie_3.ui.RaceScoreboard;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

public class AdvancedRaceManager {

    public void startRace(Player p) {

        p.sendMessage("§aAvanceret race startet!");

        RaceScoreboard board = new RaceScoreboard(p);
        board.update("Checkpoint", 0);

        BukkitTask timer = new ActionBarTimer(p).runTaskTimer(
                p.getServer().getPluginManager().getPlugin("IceBoatAdvanced"),
                1L, 1L);

        // Save to race data
        // Start AI task here
    }
}
