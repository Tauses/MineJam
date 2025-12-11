package me.tauses.com.scenarie_2;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

import java.util.*;

public class RaceManager {

    private final IceBoatRace plugin;
    private final Map<UUID, RaceData> activeRaces = new HashMap<>();
    private final List<Location> checkpoints = new ArrayList<>();

    public RaceManager(IceBoatRace plugin) {
        this.plugin = plugin;
        loadCheckpoints();
    }

    /**
     * Loader alle checkpoints fra config.yml
     */
    private void loadCheckpoints() {
        checkpoints.clear();

        var list = plugin.getConfig().getMapList("checkpoints");

        if (list.isEmpty()) {
            Bukkit.getLogger().warning("[IceBoatRace] Ingen checkpoints fundet i config.yml!");
            return;
        }

        for (Map<?, ?> map : list) {

            String worldName = (String) map.get("world");
            World world = Bukkit.getWorld(worldName);

            if (world == null) {
                Bukkit.getLogger().warning("[IceBoatRace] World '" + worldName + "' findes ikke!");
                continue;
            }

            double x = toDouble(map.get("x"));
            double y = toDouble(map.get("y"));
            double z = toDouble(map.get("z"));

            checkpoints.add(new Location(world, x, y, z));
        }

        Bukkit.getLogger().info("[IceBoatRace] Loaded " + checkpoints.size() + " checkpoints.");
    }

    private double toDouble(Object o) {
        if (o instanceof Integer i) return i;
        if (o instanceof Double d) return d;
        return 0;
    }

    public void startRace(Player player) {
        activeRaces.put(player.getUniqueId(), new RaceData(System.currentTimeMillis()));
        player.sendMessage("§aRacet er startet! Kør mod første checkpoint!");
    }

    public boolean isInRace(Player p) {
        return activeRaces.containsKey(p.getUniqueId());
    }

    public RaceData getRace(Player p) {
        return activeRaces.get(p.getUniqueId());
    }

    public void checkpointReached(Player p, int checkpointIndex) {
        RaceData data = activeRaces.get(p.getUniqueId());

        if (data == null) return;

        if (checkpointIndex != data.getCurrentCheckpoint()) {
            p.sendMessage("§cDet var ikke næste checkpoint!");
            return;
        }

        data.incrementCheckpoint();

        if (data.getCurrentCheckpoint() >= checkpoints.size()) {
            finishRace(p);
        } else {
            p.sendMessage("§eCheckpoint " + checkpointIndex + " taget!");
        }
    }

    private void finishRace(Player p) {
        RaceData data = activeRaces.remove(p.getUniqueId());

        long totalTime = System.currentTimeMillis() - data.getStartTime();
        double sec = totalTime / 1000.0;

        p.sendMessage("§aDu gennemførte racet på §b" + sec + " sekunder!");

        saveBestTime(p, sec);
    }

    private void saveBestTime(Player p, double sec) {
        String path = "bestTimes." + p.getUniqueId();
        double prev = plugin.getConfig().getDouble(path, Double.MAX_VALUE);

        if (sec < prev) {
            plugin.getConfig().set(path, sec);
            plugin.saveConfig();
            p.sendMessage("§6Ny personlig rekord!");
        }
    }

    public List<Location> getCheckpoints() {
        return checkpoints;
    }
}
