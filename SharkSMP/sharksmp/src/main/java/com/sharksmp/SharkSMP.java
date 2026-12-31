package com.sharksmp;

import com.sharksmp.database.Database;
import com.sharksmp.rank.RankManager;
import com.sharksmp.scoreboard.ScoreboardManager;
import com.sharksmp.listener.JoinLeaveListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class SharkSMP extends JavaPlugin {

    private static SharkSMP instance;
    private Database database;
    private RankManager rankManager;
    private ScoreboardManager scoreboardManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        saveResource("messages.yml", false);

        this.database = new Database(this);
        this.database.init();

        this.rankManager = new RankManager(this);
        this.rankManager.init();

        this.scoreboardManager = new ScoreboardManager(this);
        this.scoreboardManager.init();

        getServer().getPluginManager().registerEvents(new JoinLeaveListener(this), this);

        getLogger().info("SharkSMP enabled. IP: " + getConfig().getString("server.ip"));
    }

    @Override
    public void onDisable() {
        if (database != null) database.close();
    }

    public static SharkSMP getInstance() {
        return instance;
    }

    public Database getDatabase() {
        return database;
    }

    public RankManager getRankManager() {
        return rankManager;
    }

    public ScoreboardManager getScoreboardManager() {
        return scoreboardManager;
    }
}
