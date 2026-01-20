package me.tauses.com.scenarie_3;

import me.tauses.com.scenarie_3.Commands.RaceCommand;
import me.tauses.com.scenarie_3.Enum.RaceState;
import me.tauses.com.scenarie_3.Listeners.PowerupListener;
import me.tauses.com.scenarie_3.Listeners.RaceListener;
import me.tauses.com.scenarie_3.Particles.CheckpointParticles;
import me.tauses.com.scenarie_3.managers.*;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private CheckpointManager checkpointManager;
    private ObstacleManager obstacleManager;
    private MessageManager messageManager;
    private CheckpointParticles checkpointParticles;
    private RaceManager raceManager;
    private ScoreboardManager scoreboardManager;
    private PowerupManager powerupManager;



    @Override
    public void onEnable() {
        // Managers
        checkpointManager = new CheckpointManager();
        messageManager = new MessageManager();
        checkpointParticles = new CheckpointParticles(this, checkpointManager);
        powerupManager = new PowerupManager(this);
        obstacleManager = new ObstacleManager(this);
        // 2. ScoreboardManager skal kende RaceManager og plugin
        // Vi opretter RaceManager først med null for scoreboard midlertidigt
        raceManager = new RaceManager(checkpointManager, obstacleManager, messageManager, checkpointParticles, powerupManager, null);

        // 3. ScoreboardManager
        scoreboardManager = new ScoreboardManager(raceManager, this);

        // 4. Opdater RaceManager med scoreboardManager reference
        raceManager.setScoreboardManager(scoreboardManager);

        // Commands
        getCommand("race").setExecutor(new RaceCommand(raceManager, checkpointManager, messageManager, obstacleManager));

        // Events
        getServer().getPluginManager().registerEvents(new RaceListener(raceManager, checkpointManager), this);
        getServer().getPluginManager().registerEvents(new PowerupListener(powerupManager), this);

        getLogger().info("RacePlugin enabled!");
    }

    @Override
    public void onDisable() {
        // Stop alle løbende tasks
        raceManager.stopRace();
        scoreboardManager.stop();
        checkpointParticles.stop();

        getLogger().info("RacePlugin disabled!");
    }

    // Getter hvis andre klasser har brug for managers
    public ScoreboardManager getScoreboardManager() { return scoreboardManager; }
    public RaceManager getRaceManager() { return raceManager; }
    public CheckpointManager getCheckpointManager() { return checkpointManager; }
    public ObstacleManager getObstacleManager() { return obstacleManager; }
    public MessageManager getMessageManager() { return messageManager; }
    public CheckpointParticles getCheckpointParticles() { return checkpointParticles; }
}
