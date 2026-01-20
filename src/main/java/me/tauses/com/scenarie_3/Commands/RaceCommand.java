package me.tauses.com.scenarie_3.Commands;

import me.tauses.com.scenarie_3.Models.Checkpoint;
import me.tauses.com.scenarie_3.managers.CheckpointManager;
import me.tauses.com.scenarie_3.managers.MessageManager;
import me.tauses.com.scenarie_3.managers.ObstacleManager;
import me.tauses.com.scenarie_3.managers.RaceManager;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

public class RaceCommand implements CommandExecutor {

    private final RaceManager raceManager;
    private final CheckpointManager checkpointManager;
    private final MessageManager messageManager;
    private final ObstacleManager obstacleManager;

    public RaceCommand(RaceManager raceManager,
                       CheckpointManager checkpointManager,
                       MessageManager messageManager,
                       ObstacleManager obstacleManager) {
        this.raceManager = raceManager;
        this.checkpointManager = checkpointManager;
        this.messageManager = messageManager;
        this.obstacleManager = obstacleManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 0) {
            sender.sendMessage("§6Usage: /race <join|leave|start|stop|addcheckpoint|setgoal|addobstacle|...>");
            return true;
        }

        String sub = args[0].toLowerCase();

        switch (sub) {
            case "join" -> handleJoin(sender);
            case "leave" -> handleLeave(sender);
            case "start" -> handleStart(sender);
            case "stop" -> handleStop(sender);
            case "addcheckpoint" -> handleAddCheckpoint(sender);
            case "setgoal" -> handleSetGoal(sender);
            case "removelastcheckpoint" -> handleRemoveLastCheckpoint(sender);
            case "checkpoints" -> handleListCheckpoints(sender);
            case "clearcheckpoints" -> handleClearCheckpoints(sender);
            case "cleargoal" -> handleClearGoal(sender);
            case "addobstacle" -> handleAddObstacle(sender, args);
            default -> sender.sendMessage("§cUkendt subcommand");
        }


        return true;
    }

    // ---------------------------------------------------
    // Metoder til hver subcommand
    // ---------------------------------------------------

    private void handleJoin(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Kun spillere kan join race!");
            return;
        }
        if (raceManager.join(player)) {
            messageManager.send(player, "Du er nu med i racet!");
        } else {
            messageManager.send(player, "Du kan ikke join lige nu.");
        }
    }

    private void handleLeave(CommandSender sender) {
        if (!(sender instanceof Player player)) return;
        raceManager.leave(player);
        messageManager.send(player, "Du har forladt racet.");
    }

    private void handleStart(CommandSender sender) {
        if (!sender.hasPermission("race.admin")) {
            sender.sendMessage("§cDu har ikke tilladelse til dette.");
            return;
        }
        if (raceManager.startRace()) {
            sender.sendMessage("§aRacet er startet!");
        } else {
            sender.sendMessage("§cKunne ikke starte racet. Tjek checkpoints og goal.");
        }
    }

    private void handleStop(CommandSender sender) {
        if (!sender.hasPermission("race.admin")) {
            sender.sendMessage("§cDu har ikke tilladelse til dette.");
            return;
        }
        raceManager.stopRace();
        obstacleManager.removeAll();

        sender.sendMessage("§aRacet er stoppet og alle obstacles er fjernet.");
    }

    private void handleAddCheckpoint(CommandSender sender) {
        if (!(sender instanceof Player player)) return;
        if (!sender.hasPermission("race.admin")) return;

        checkpointManager.addCheckpoint(player.getLocation());
        sender.sendMessage("§aCheckpoint tilføjet!");
    }

    private void handleSetGoal(CommandSender sender) {
        if (!(sender instanceof Player player)) return;
        if (!sender.hasPermission("race.admin")) return;

        checkpointManager.setGoal(player.getLocation());
        sender.sendMessage("§aGoal checkpoint sat!");
    }

    private void handleRemoveLastCheckpoint(CommandSender sender) {
        if (!sender.hasPermission("race.admin")) return;
        List<Checkpoint> list = checkpointManager.getCheckpoints();
        if (!list.isEmpty()) {
            list.remove(list.size() - 1);
            sender.sendMessage("§aSidste checkpoint fjernet!");
        } else {
            sender.sendMessage("§cIngen checkpoints at fjerne.");
        }
    }

    private void handleListCheckpoints(CommandSender sender) {
        List<Checkpoint> list = checkpointManager.getCheckpoints();
        sender.sendMessage("§6Checkpoints:");
        for (int i = 0; i < list.size(); i++) {
            Location loc = list.get(i).getLocation();
            sender.sendMessage("§e" + (i + 1) + ": " + formatLocation(loc));
        }
        Checkpoint goal = checkpointManager.getGoal();
        if (goal != null) {
            sender.sendMessage("§6Goal: " + formatLocation(goal.getLocation()));
        }
    }

    private String formatLocation(Location loc) {
        return String.format("World: %s X: %.0f Y: %.0f Z: %.0f",
                loc.getWorld().getName(),
                loc.getX(), loc.getY(), loc.getZ());
    }

    private void handleClearCheckpoints(CommandSender sender) {
        if (!sender.hasPermission("race.admin")) {
            sender.sendMessage("§cDu har ikke tilladelse til dette.");
            return;
        }

        checkpointManager.getCheckpoints().clear();  // fjern alle checkpoints
        sender.sendMessage("§aAlle checkpoints er fjernet!");
    }

    private void handleClearGoal(CommandSender sender) {
        if (!sender.hasPermission("race.admin")) {
            sender.sendMessage("§cDu har ikke tilladelse til dette.");
            return;
        }

        checkpointManager.setGoal(null); // fjern goal
        sender.sendMessage("§aGoal er fjernet!");
    }

    private void handleAddObstacle(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Kun spillere kan tilføje obstacles.");
            return;
        }

        if (!player.hasPermission("race.admin")) {
            player.sendMessage("§cDu har ikke tilladelse til dette.");
            return;
        }

        if (args.length < 2) {
            player.sendMessage("§6Brug: /race addobstacle <type>");
            player.sendMessage("§6Tilgængelige typer: zombie, iceberg");
            return;
        }

        String type = args[1].toLowerCase();
        obstacleManager.spawnObstacle(type, player.getLocation());
        player.sendMessage("§aObstacle af typen " + type + " spawnet!");
    }

}

