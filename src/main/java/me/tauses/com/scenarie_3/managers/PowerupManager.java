package me.tauses.com.scenarie_3.managers;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public class PowerupManager {

    private final JavaPlugin plugin;
    private final List<Item> activePowerups = new ArrayList<>();
    private final Map<UUID, Long> cooldowns = new HashMap<>(); // spiller cooldown

    public PowerupManager(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    /* -------------------- SPAWN -------------------- */
    public void spawnPowerup(Location location, Material type) {
        Item item = location.getWorld().dropItem(location, new ItemStack(type));
        item.setCustomName("§6Powerup");
        item.setCustomNameVisible(true);
        activePowerups.add(item);
    }

    public boolean isActive(Item item) {
        return activePowerups.contains(item);
    }


    /* -------------------- PICKUP -------------------- */
    public void handlePickup(Player player, Item item) {
        if (!activePowerups.contains(item)) return;

        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();
        if (cooldowns.getOrDefault(uuid, 0L) > now) {
            player.sendMessage("§cPowerup på cooldown!");
            return;
        }

        applyEffect(player, item.getItemStack().getType());
        item.remove();
        activePowerups.remove(item);

        cooldowns.put(uuid, now + 5000); // 5 sek cooldown
    }



    /* -------------------- EFFECTS -------------------- */
    private void applyEffect(Player player, Material type) {
        switch (type) {
            case FEATHER -> player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 1));
            case ICE -> player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 60, 1));
            case SHIELD -> player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 60, 1));
            default -> player.sendMessage("§cUkendt powerup type!");
        }
        player.sendMessage("§aPowerup aktiveret: " + type.name());
    }

    /* -------------------- STOP / RESET -------------------- */
    public void stop() {
        for (Item item : activePowerups) {
            if (item != null && !item.isDead()) item.remove();
        }
        activePowerups.clear();
        cooldowns.clear();
    }
}

