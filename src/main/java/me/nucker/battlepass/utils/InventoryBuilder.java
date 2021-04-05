package me.nucker.battlepass.utils;

import me.nucker.battlepass.Battlepass;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;

import static me.nucker.battlepass.Battlepass.*;

public class InventoryBuilder {

    private Plugin pl = Battlepass.getPlugin(Battlepass.class);

    // GUI Builder for Battlepass lobby gui
    public void openBattlepassLobbyGUI(Player p) {
        new BattlePassUtils().starPlayTime(p);
        // Create inv
        Inventory gui = Bukkit.createInventory(null, 9, msg(pl.getConfig().getString("gui.gui-names.main-menu")));



        // Lores
        List<String> lore = new ArrayList<>();
        lore.add(msg("&7Click here to see all of the challenges"));

        // Itemstacks
        ItemStack dye = new ItemStack(Material.INK_SACK, 1,DyeColor.PURPLE.getData());
        ItemMeta meta = dye.getItemMeta();
        meta.setLore(lore);
        meta.setDisplayName(msg(pl.getConfig().getString("gui.item-names.proceed-to-levels")));
        dye.setItemMeta(meta);

        // Set items
        gui.setItem(4, dye);

        // Open GUI
        p.openInventory(gui);
    }
    public void openBattlepassGUI(Player p) {
        // Create gui
        Inventory gui = Bukkit.createInventory(null, 9*3, msg(pl.getConfig().getString("gui.gui-names.levels-menu")));


        // Add items
        for (int i = 0; i < levelsConfig.getConfig().getStringList("levels").size(); i++) {
            List<String> list = levelsConfig.getConfig().getStringList("levels");
            ItemStack item;
            List<String> itemLore = new ArrayList<>();
            ItemMeta itemMeta;
            String path = "level-data."+list.get(i);

            itemLore.add(msg("&7"+levelsConfig.getConfig().getString(path+".reward")));

            if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(i)+".completed")) {
                item =  new ItemStack(Material.INK_SACK, 1, DyeColor.PURPLE.getData());
                itemMeta  = item.getItemMeta();
                itemMeta.setDisplayName(msg("&a"+levelsConfig.getConfig().getString(path+".title"))+msg(" &7- &a&lCompleted"));
                itemLore.add(msg("&a&lCompleted"));
            }else if(data.getConfig().getBoolean(p.getUniqueId()+".levels."+list.get(i)+".started")) {
                item= new ItemStack(Material.INK_SACK,1, DyeColor.LIME.getData());
                itemMeta = item.getItemMeta();
                itemMeta.setDisplayName(msg("&a"+levelsConfig.getConfig().getString(path+".title"))+msg(" &7- &dIn progress"));
                itemLore.add(msg("&dIn progress.."));
            }else {
                item = new ItemStack(Material.INK_SACK, 1, DyeColor.SILVER.getData());
                itemMeta = item.getItemMeta();
                itemMeta.setDisplayName(msg("&a" + levelsConfig.getConfig().getString(path + ".title")) + msg(" &7- &7Not completed"));
                itemLore.add(msg("&7To be completed"));
            }

            itemMeta.setLore(itemLore);
            item.setItemMeta(itemMeta);

            gui.setItem(i, item);
        }

        // Open GUI
        p.openInventory(gui);
    }
}
