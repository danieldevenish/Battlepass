package me.nucker.battlepass.events;

import me.nucker.battlepass.utils.BattlePassUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static me.nucker.battlepass.Battlepass.*;

public class PlayerMoveEvent implements Listener {

    @EventHandler
    public void onWalkEvent(org.bukkit.event.player.PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if(data.getConfig().getString(p.getUniqueId()+".current") != null) {
            String levelName = data.getConfig().getString(p.getUniqueId()+".current");
            if(levelsConfig.getConfig().getString("level-data."+data.getConfig().getString(p.getUniqueId()+".current")+".tracking.type").equals("walking")) {
                if (!(e.getFrom().getBlockX() == e.getTo().getBlockX()) || !(e.getFrom().getBlockY() == e.getFrom().getBlockY())) {
                    if (e.getFrom() != e.getTo()) {
                        data.getConfig().set(p.getUniqueId() + ".data.walking.amount", data.getConfig().getInt(p.getUniqueId() + ".data.walking.amount") + 1);
                        data.saveConfig();
                        if (data.getConfig().getInt(p.getUniqueId() + ".data.walking.amount") == levelsConfig.getConfig().getInt("level-data." + levelName + ".tracking.amount")) {
                            new BattlePassUtils().completeLevel(levelName, p);
                        }
                    }
                }
            }
        }
    }

}
