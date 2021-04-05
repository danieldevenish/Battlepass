package me.nucker.battlepass.events;

import me.nucker.battlepass.utils.BattlePassUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import static me.nucker.battlepass.Battlepass.*;

public class KillEvent implements Listener {

    @EventHandler
    public void onKillEvent(PlayerDeathEvent e) {
        if(e.getEntity().getKiller() == null) return;
        Player p = e.getEntity().getKiller();
        if(data.getConfig().getString(p.getUniqueId()+".current") != null) {
            if(levelsConfig.getConfig().getString("level-data."+data.getConfig().getString(p.getUniqueId()+".current")+".tracking.type").equals("kills")) {
                data.getConfig().set(p.getUniqueId()+".data.kills.amount", data.getConfig().getInt(p.getUniqueId()+".data.kills.amount")+1);
                log("Updated {player}'s kill count to {amount}".replace("{player}", p.getDisplayName()).replace("{amount}", String.valueOf(
                        data.getConfig().getInt(p.getUniqueId()+".data.kills.amount")
                )));
                BattlePassUtils utils = new BattlePassUtils();
                int amount =  data.getConfig().getInt(p.getUniqueId()+".data.kills.amount", data.getConfig().getInt(p.getUniqueId()+".data.kills.amount"));
                if(amount == levelsConfig.getConfig().getInt("level-data."+data.getConfig().getString(p.getUniqueId()+".current")+".tracking.amount")) {
                    utils.completeLevel(data.getConfig().getString(p.getUniqueId()+".current"), p);
                }
            }
            data.saveConfig();
        }
    }
}
