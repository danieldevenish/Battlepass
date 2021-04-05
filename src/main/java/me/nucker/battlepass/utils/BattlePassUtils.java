package me.nucker.battlepass.utils;

import me.nucker.battlepass.Battlepass;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.List;

import static me.nucker.battlepass.Battlepass.*;

public class BattlePassUtils {
    
    private final Plugin pl = Battlepass.getPlugin(Battlepass.class);

    public void completeLevel(String levelName, Player p) {
        log(String.valueOf(levelName));
        p.sendMessage(msg(pl.getConfig().getString("messages.level-completed").replace("{level}",
                levelsConfig.getConfig().getString("level-data."+levelName+".title"))));
        p.playSound(p.getLocation(), Sound.LEVEL_UP, 10.0f, 1.0f);
        for (int i = 0; i < levelsConfig.getConfig().getStringList("level-data." + levelName + ".reward-commands").size(); i++) {
            Bukkit.getServer().dispatchCommand(Bukkit.getServer().getConsoleSender(), levelsConfig.getConfig().getStringList("level-data."+levelName+".reward-commands").get(i).replace("{player}", p.getDisplayName()));
        }
        data.getConfig().set(p.getUniqueId()+".levels."+levelName+".completed", true);
        data.getConfig().set(p.getUniqueId()+".levels."+levelName+".started", false);
        data.getConfig().set(p.getUniqueId()+".current", null);
        data.saveConfig();
    }
    public void startLevel(String levelName, Player p) {
        data.getConfig().set(p.getUniqueId()+".levels."+levelName+".started", true);
        data.getConfig().set(p.getUniqueId()+".current", levelName);
        data.saveConfig();
        initLevel(levelName, p);
        starPlayTime(p);

    }
    public void resetLevel(String levelName, Player p) {
        data.getConfig().set(p.getUniqueId()+".levels."+levelName+".completed", false);
        data.getConfig().set(p.getUniqueId()+".levels."+levelName+".started", false);
        data.getConfig().set(p.getUniqueId()+".current", null);
        data.saveConfig();
        resetData(levelName, p);
    }
    public void resetData(String levelName, Player player) {
        data.getConfig().set(player.getUniqueId()+".data", null);
        data.saveConfig();
    }
    public void resetLevels(Player p) {
        for (int i = 0; i < levelsConfig.getConfig().getStringList("levels").size(); i++) {
            String levelName = levelsConfig.getConfig().getStringList("levels").get(i);
            resetLevel(levelName, p);
        }
    }
    public void initLevel(String levelName, Player p) {
        if(levelsConfig.getConfig().getString("level-data."+levelName+".tracking.type").equals("playtime")) {
            if (data.getConfig().getString(p.getUniqueId() + ".current") != null) {
                if (data.getConfig().contains(p.getUniqueId() + ".data.playtime.amount")) {
                    Battlepass.cache.put(p.getUniqueId(), System.currentTimeMillis());
                } else {
                    Battlepass.cache.put(p.getUniqueId(), System.currentTimeMillis());
                    data.getConfig().set(p.getUniqueId() + ".data.playtime.amount", 0);
                    data.saveConfig();
                }
            }
        }
    }
    public void offlineComplete(String levelName, Player p) {
        List<String> list = data.getConfig().getStringList(p.getUniqueId()+".offline-completion");
        list.add(levelName);
        data.getConfig().set(p.getUniqueId()+".offline-completion", list);
        data.saveConfig();
    }

    public void starPlayTime(Player p) {
        if (Battlepass.data.getConfig().getString(p.getUniqueId() + ".current") != null) {
            if (Battlepass.levelsConfig.getConfig().getString("level-data." + Battlepass.data.getConfig().getString(p.getUniqueId() + ".current") + ".tracking.type").equals("playtime")) {
                Battlepass.cache.put(p.getUniqueId(), System.currentTimeMillis());
            } else {
                Battlepass.cache.put(p.getUniqueId(), System.currentTimeMillis());
                Battlepass.data.getConfig().set(p.getUniqueId() + ".data.playtime.amount", 0);
                Battlepass.data.saveConfig();
            }
        }
    }

    public void savePlaytime(Player p) {
        if (!Battlepass.cache.containsKey(p.getUniqueId())) return;
        if (Battlepass.levelsConfig.getConfig().getString("level-data."+Battlepass.data.getConfig().getString(p.getUniqueId()+".current")+".tracking.type").equals("playtime")) {
            String levelName = Battlepass.data.getConfig().getString(p.getUniqueId() + ".current");
            long loginlong = Battlepass.cache.get(p.getUniqueId());
            long time = Battlepass.data.getConfig().getLong(p.getUniqueId() + ".data.playtime.amount");
            long timepassed = System.currentTimeMillis() - loginlong;
            long allplaytime = time + timepassed;
            Battlepass.cache.remove(p.getUniqueId());
            Battlepass.data.getConfig().set(p.getUniqueId() + ".data.playtime.amount", allplaytime);
            Battlepass.data.saveConfig();
            if (Battlepass.data.getConfig().getInt(p.getUniqueId() + ".data.playtime.amount") >= Battlepass.levelsConfig.getConfig().getInt("level-data." + levelName + ".tracking.amount")) {
                BattlePassUtils utils = new BattlePassUtils();
                cache.remove(p.getUniqueId());
                utils.offlineComplete(levelName, p);
            }
        }
    }
}
