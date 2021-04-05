package me.nucker.battlepass.events;

import me.nucker.battlepass.utils.BattlePassUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import static me.nucker.battlepass.Battlepass.*;

public class DamageEvent implements Listener {


    @EventHandler
    public void onDamageEvent(EntityDamageByEntityEvent e) {
        if(e.getEntity() instanceof Player && e.getDamager() instanceof Player) {
            Player p = (Player) e.getDamager();
            if(data.getConfig().getString(p.getUniqueId()+".current") != null) {
                String levelName = data.getConfig().getString(p.getUniqueId()+".current");
                if(levelsConfig.getConfig().getString("level-data."+data.getConfig().getString(p.getUniqueId()+".current")+".tracking.type").equals("damage")) {
                    data.getConfig().set(p.getUniqueId()+".data.damage.amount", data.getConfig().getInt(p.getUniqueId()+".data.damage.amount")+(int)e.getFinalDamage());
                    data.saveConfig();
                    if(data.getConfig().getInt(p.getUniqueId()+".data.damage.amount") >= levelsConfig.getConfig().getInt("level-data."+levelName+".tracking.amount")) {
                        new BattlePassUtils().completeLevel(levelName, p);
                    }
                }
            }
        }
    }

}
