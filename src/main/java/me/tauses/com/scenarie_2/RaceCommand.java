package me.tauses.com.scenarie_2;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RaceCommand implements CommandExecutor {
    private final RaceManager raceManager;

    public RaceCommand(RaceManager raceManager) {
        this.raceManager = raceManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player p)) {
            sender.sendMessage("Kun spillere kan bruge denne kommando.");
            return true;
        }

        if (args.length == 0 || args[0].equalsIgnoreCase("start")) {
            raceManager.startRace(p);
            return true;
        }

        p.sendMessage("§cUkendt kommando. Brug: /race start");
        return true;
    }

}
