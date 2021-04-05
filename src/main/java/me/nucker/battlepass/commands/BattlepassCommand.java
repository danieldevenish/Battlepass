package me.nucker.battlepass.commands;

import me.nucker.battlepass.Battlepass;
import me.nucker.battlepass.utils.BattlePassUtils;
import me.nucker.battlepass.utils.InventoryBuilder;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;


import static me.nucker.battlepass.Battlepass.*;

public class BattlepassCommand implements CommandExecutor {

    private final Plugin pl = Battlepass.getPlugin(Battlepass.class);

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(sender instanceof Player) {
            Player p = (Player) sender;
            if(p.hasPermission("battlepass.gui")) {
                InventoryBuilder invBuidler = new InventoryBuilder();
                invBuidler.openBattlepassLobbyGUI(p);
            }else {
                p.sendMessage(msg(pl.getConfig().getString("messages.permission-message")));
            }
        }else {
            log("&cYou must be a player to run this command");
        }
        return true;
    }
}
