package me.tauses.com.scenarie_3.Particles;

import me.tauses.com.scenarie_3.Models.Checkpoint;
import me.tauses.com.scenarie_3.managers.CheckpointManager;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class CheckpointParticles {

    private final JavaPlugin plugin;
    private final CheckpointManager checkpointManager;
    private BukkitRunnable task;

    public CheckpointParticles(JavaPlugin plugin, CheckpointManager checkpointManager) {
        this.plugin = plugin;
        this.checkpointManager = checkpointManager;
    }

    public void start() {
        if (task != null) return; // allerede kørende

        task = new BukkitRunnable() {
            @Override
            public void run() {
                for (Checkpoint checkpoint : checkpointManager.getCheckpoints()) {
                    spawnVerticalCircle(checkpoint.getLocation(), Color.GREEN);
                }

                if (checkpointManager.getGoal() != null) {
                    spawnVerticalCircle(checkpointManager.getGoal().getLocation(), Color.GREEN);
                }
            }
        };

        task.runTaskTimer(plugin, 0L, 5L); // hver 5 ticks (~0.25s)
    }

    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }

    private void spawnVerticalCircle(Location center, Color color) {
        double radius = 1.5;
        int steps = 16;
        int heightSteps = 4; // antal cirkler lodret
        double yStep = 0.5; // lodret afstand mellem cirkler

        for (int h = 0; h < heightSteps; h++) {
            double y = h * yStep;
            Location base = center.clone().add(0, y + 1, 0); // start 1 blok over jorden

            for (int i = 0; i < steps; i++) {
                double angle = (2 * Math.PI / steps) * i;
                double x = Math.cos(angle) * radius;
                double z = Math.sin(angle) * radius;

                Location loc = base.clone().add(x, 0, z);

                // spawn particle
                loc.getWorld().spawnParticle(
                        Particle.DUST,
                        loc,
                        1,
                        new Particle.DustOptions(color, 1.2f)
                );
            }
        }
    }
}
