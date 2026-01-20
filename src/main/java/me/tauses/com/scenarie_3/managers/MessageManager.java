package me.tauses.com.scenarie_3.managers;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Collection;

public class MessageManager {

    private final String prefix = "§6🏁 §f";

    public void send(Player player, String message) {
        player.sendMessage(prefix + message);
    }

    public void broadcast(Collection<Player> players, String message) {
        for (Player player : players) {
            send(player, message);
        }
    }

    public void raceStarted(Collection<Player> players) {
        broadcast(players, "Racet er startet!");
    }

    public void checkpointReached(Player player, int current, int total) {
        send(player, "Checkpoint " + current + "/" + total);
    }

    public void raceWon(Player winner, long timeMillis) {
        Bukkit.broadcastMessage(prefix +
                winner.getName() + " har vundet ræset på " + formatTime(timeMillis));
    }

    private String formatTime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}

