package me.tauses.com.scenarie_3.managers;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ObstacleManager {

    private final JavaPlugin plugin;
    private final List<Entity> spawnedEntities = new ArrayList<>();
    private final List<Block> spawnedBlocks = new ArrayList<>();
    private BukkitRunnable task; // <-- til automatisk spawn
    private final Random random = new Random();

    public ObstacleManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    // Spawn via command
    public void spawnObstacle(String type, Location location) {
        World world = location.getWorld();
        if (world == null) return;

        switch (type.toLowerCase()) {
            case "zombie" -> {
                Entity entity = world.spawnEntity(location, EntityType.ZOMBIE);
                spawnedEntities.add(entity);
            }
            case "iceberg" -> spawnIceberg(location);
            default -> plugin.getLogger().info("Unknown obstacle type: " + type);
        }
    }

    // Iceberg = en lille pyramide af isblokke
    private void spawnIceberg(Location loc) {
        World world = loc.getWorld();
        if (world == null) return;

        int height = 3; // højde på pyramiden
        for (int y = 0; y < height; y++) {
            int size = height - y;
            for (int x = -size; x <= size; x++) {
                for (int z = -size; z <= size; z++) {
                    Block block = world.getBlockAt(loc.clone().add(x, y, z));
                    block.setType(Material.ICE);
                    spawnedBlocks.add(block);
                }
            }
        }
    }

    // ---------------------------------------------------
    // Ny: start automatisk spawn
    // ---------------------------------------------------
    public void start() {
        if (task != null) return; // allerede startet

        task = new BukkitRunnable() {
            @Override
            public void run() {
                // Her kan vi vælge random type og location
                // Eksempel: spawner zombie et tilfældigt sted omkring verdenens spawn
                World world = plugin.getServer().getWorlds().get(0); // første verden
                if (world == null) return;

                int x = random.nextInt(100) - 50;
                int z = random.nextInt(100) - 50;
                int y = world.getHighestBlockYAt(x, z) + 1;

                Location loc = new Location(world, x, y, z);

                // Alternativ: skift mellem zombie og iceberg
                if (random.nextBoolean()) {
                    spawnObstacle("zombie", loc);
                } else {
                    spawnObstacle("iceberg", loc);
                }
            }
        };

        task.runTaskTimer(plugin, 0L, 100L); // hver 5 sekunder
    }

    // ---------------------------------------------------
    // Ny: stop automatisk spawn og ryd op
    // ---------------------------------------------------
    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
        removeAll();
    }

    // Ryd op
    public void removeAll() {
        for (Entity entity : spawnedEntities) {
            entity.remove();
        }
        spawnedEntities.clear();

        for (Block block : spawnedBlocks) {
            block.setType(Material.AIR);
        }
        spawnedBlocks.clear();
    }
}
