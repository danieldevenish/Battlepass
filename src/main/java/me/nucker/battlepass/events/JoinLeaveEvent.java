package me.nucker.battlepass.events;

import java.util.List;
import me.nucker.battlepass.Battlepass;
import me.nucker.battlepass.utils.BattlePassUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinLeaveEvent implements Listener {
    @EventHandler
    public void onJoinEvent(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        new BattlePassUtils().starPlayTime(p);
        if (Battlepass.data.getConfig().getStringList(p.getUniqueId() + ".offline-completion").size() > 0)
            for (int i = 0; i < Battlepass.data.getConfig().getStringList(p.getUniqueId() + ".offline-completion").size(); i++) {
                (new BattlePassUtils()).completeLevel(Battlepass.data.getConfig().getStringList(p.getUniqueId() + ".offline-completion").get(i), p);
                List<String> list = Battlepass.data.getConfig().getStringList(p.getUniqueId() + ".offline-completion");
                list.remove(list.get(i));
                Battlepass.data.getConfig().set(p.getUniqueId() + ".offline-completion", list);
                Battlepass.data.saveConfig();
            }
    }

    @EventHandler
    public void onLeaveEvent(PlayerQuitEvent e) {
        Player p = e.getPlayer();
        new BattlePassUtils().savePlaytime(p);
    }
}