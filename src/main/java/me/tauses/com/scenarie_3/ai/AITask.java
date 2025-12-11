package me.tauses.com.scenarie_3.ai;

import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class AITask extends BukkitRunnable {

    private final List<AIRacer> racers;

    public AITask(List<AIRacer> racers) {
        this.racers = racers;
    }

    @Override
    public void run() {
        racers.forEach(AIRacer::tick);
    }
}