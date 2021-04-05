package me.nucker.battlepass.commands;

import me.nucker.battlepass.Battlepass;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import static me.nucker.battlepass.Battlepass.*;

public class ReloadCommand implements CommandExecutor {

    private final Plugin pl = Battlepass.getPlugin(Battlepass.class);

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(sender instanceof Player) {
            Player p = (Player) sender;
            if(p.hasPermission("battlepass.reload")) {
                pl.reloadConfig();
                data.reload();
                levelsConfig.reload();
            }
        }
        return true;
    }
}
