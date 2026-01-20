package me.tauses.com.scenarie_3.Listeners;

import me.tauses.com.scenarie_3.managers.PowerupManager;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPickupItemEvent; // for <1.12
import org.bukkit.event.entity.EntityPickupItemEvent; // for 1.12+


public class PowerupListener implements Listener {

    private final PowerupManager powerupManager;

    public PowerupListener(PowerupManager powerupManager) {
        this.powerupManager = powerupManager;
    }

    @EventHandler
    public void onPickup(EntityPickupItemEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!(event.getItem() instanceof Item item)) return;

        // Tjek at item er en aktiv powerup
        if (!powerupManager.isActive(item)) return;

        // Annuller normal pickup
        event.setCancelled(true);

        // Giv effekten via PowerupManager
        powerupManager.handlePickup(player, item);
    }
}
