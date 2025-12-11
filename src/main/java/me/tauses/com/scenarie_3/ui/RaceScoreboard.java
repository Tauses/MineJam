package me.tauses.com.scenarie_3.ui;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

public class RaceScoreboard {

    private final Scoreboard board;
    private final Objective obj;

    public RaceScoreboard(Player p) {
        ScoreboardManager m = Bukkit.getScoreboardManager();
        board = m.getNewScoreboard();

        obj = board.registerNewObjective("racehud", "dummy", "§bIceBoat Race");
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);

        p.setScoreboard(board);
    }

    public void update(String key, int value) {
        Score s = obj.getScore(key);
        s.setScore(value);
    }
}
