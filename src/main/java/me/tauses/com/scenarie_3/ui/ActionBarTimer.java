package me.tauses.com.scenarie_3.ui;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class ActionBarTimer extends BukkitRunnable {

    private final Player player;
    private final long start;

    public ActionBarTimer(Player player) {
        this.player = player;
        this.start = System.currentTimeMillis();
    }

    @Override
    public void run() {
        long elapsed = System.currentTimeMillis() - start;
        double sec = elapsed / 1000.0;

        player.sendActionBar("§bTid: §f" + String.format("%.2f", sec));
    }
}
