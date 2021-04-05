package me.nucker.battlepass.events;

import me.nucker.battlepass.Battlepass;
import me.nucker.battlepass.utils.BattlePassUtils;
import me.nucker.battlepass.utils.InventoryBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.Arrays;
import java.util.List;

import static me.nucker.battlepass.Battlepass.*;

public class GUIEvents implements Listener {

    private final Plugin pl = Battlepass.getPlugin(Battlepass.class);

    @EventHandler
    public void clickEvent(InventoryClickEvent e) {
        Player p = (Player) e.getWhoClicked();
        if(msg(e.getClickedInventory().getTitle()).equals(msg(pl.getConfig().getString("gui.gui-names.main-menu")))) {
            if(e.getCurrentItem() != null) {
                e.setCancelled(true);
                if(e.getCurrentItem().getType() == Material.INK_SACK) {
                    // Open gui
                    InventoryBuilder invBuilder = new InventoryBuilder();
                    invBuilder.openBattlepassGUI(p);
                }
            }
        }else if(e.getClickedInventory().getTitle().equals(msg(pl.getConfig().getString("gui.gui-names.levels-menu")))) {
            if(e.getCurrentItem() != null) {
                e.setCancelled(true);
                if(e.getCurrentItem() == null || e.getCurrentItem().getItemMeta() == null) return;
                    BattlePassUtils utils = new BattlePassUtils();
                    List<ItemStack> itemStacks = Arrays.asList(e.getClickedInventory().getContents());
                    int id = itemStacks.indexOf(e.getCurrentItem());
                    List<String> list = levelsConfig.getConfig().getStringList("levels");
                    if(id > 0) {
                        if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(id)+".completed")) return;
                        if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(id)+".started")) return;
                        if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(id-1)+".completed")) {
                            utils.startLevel(list.get(id), p);
                                p.sendMessage(msg(pl.getConfig().getString("messages.level-started")));
                                p.playSound(p.getLocation(), Sound.NOTE_PLING, 1.0f, 1.0f);
                        }else{
                            p.sendMessage(msg(pl.getConfig().getString("messages.level-not-unlocked")));
                            p.playSound(p.getLocation(), Sound.VILLAGER_NO, 1.0f, 1.0f);
                        }
                    }else {
                        if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(id)+".completed")) return;
                        if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(id)+".started")) return;
                        utils.startLevel(levelsConfig.getConfig().getStringList("levels").get(id), p);
                        p.sendMessage(msg(pl.getConfig().getString("messages.level-started")));
                        p.playSound(p.getLocation(), Sound.NOTE_PLING, 1.0f, 1.0f);
                    }
            }
            p.closeInventory();
        }
    }

}
