package me.tauses.com.scenarie_1;


import org.bukkit.entity.Cow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public class RideCowListener implements Listener {

    @EventHandler
    public void onRideCow(PlayerInteractEntityEvent event) {

        if (!(event.getRightClicked() instanceof Cow cow)) return;

        Player player = event.getPlayer();

        // Sæt spilleren ovenpå koen
        cow.addPassenger(player);

        player.sendMessage("§aDu rider nu på en ko! MoOoOo!");
    }
}