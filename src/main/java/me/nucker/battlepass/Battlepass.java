package me.nucker.battlepass;

import me.nucker.battlepass.commands.BattlepassCommand;
import me.nucker.battlepass.commands.DebugCommand;
import me.nucker.battlepass.commands.ReloadCommand;
import me.nucker.battlepass.events.*;
import me.nucker.battlepass.utils.Config;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public final class Battlepass extends JavaPlugin {
    public static FileConfiguration config;
    public static Config levelsConfig;
    public static Config data;
    public static HashMap<UUID,Long> cache;


    @Override
    public void onEnable() {
        // Plugin startup logic
        initConfig();
        initCommands();
        initEvents();
        cache = new HashMap<>();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        log("&cBye bye..");
    }


    // Init voids
    private void initConfig() {
        log("&aInitiating configs");
        saveDefaultConfig();
        config = getConfig();
        log("&aInitiated config.yml");
        levelsConfig = new Config("levels.yml");
        log("&aInitiated levels.yml");
        data = new Config("data/playerdata.yml");
        log("&aInitiated playerdata.yml");
        log("&aAll configs initiated");
    }
    private void initCommands() {
        log("Initiating commands");
        getCommand("battlepass").setExecutor(new BattlepassCommand());
        getCommand("debug").setExecutor(new DebugCommand());
        getCommand("battlepassreload").setExecutor(new ReloadCommand());
        log("Finished loading commands");
    }
    private void initEvents() {
        log("Initiating events");
        getServer().getPluginManager().registerEvents(new GUIEvents(), this);
        getServer().getPluginManager().registerEvents(new KillEvent(), this);
        getServer().getPluginManager().registerEvents(new JoinLeaveEvent(), this);
        getServer().getPluginManager().registerEvents(new PlayerMoveEvent(), this);
        getServer().getPluginManager().registerEvents(new DamageEvent(), this);
        log("Finished register events");
    }

    // Util methods
    public static String msg(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    public static void log(String message) {
        getPlugin(Battlepass.class).getServer().getConsoleSender().sendMessage(msg(message));
    }
}
