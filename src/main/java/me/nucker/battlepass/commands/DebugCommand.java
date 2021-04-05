package me.nucker.battlepass.commands;

import me.nucker.battlepass.utils.BattlePassUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import static me.nucker.battlepass.Battlepass.msg;

public class DebugCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(sender instanceof Player) {
            Player p = (((Player) sender).getPlayer());
            BattlePassUtils utils = new BattlePassUtils();
            if(p.hasPermission("battlepass.command.debug")) {
                if(args.length > 0) {
                    if(args[0].equalsIgnoreCase("completeLevel")) {
                        if(args[1] != null) {
                            utils.completeLevel(args[1], p);
                            p.sendMessage(msg("&aDebug completed level "+args[1]+" for "+p.getDisplayName()));
                        }
                    }else if (args[0].equalsIgnoreCase("startLevel")) {
                        if(args[1] != null) {
                            utils.startLevel(args[1], p);
                            p.sendMessage(msg("&aDebug started level "+args[1]+" for "+p.getDisplayName()));
                        }
                    }else if (args[0].equalsIgnoreCase("resetLevel")) {
                        if(args[1] != null) {
                            utils.resetLevel(args[1], p);
                            p.sendMessage(msg("&aDebug reset level "+args[1]+" for "+p.getDisplayName()));
                        }
                    }else if (args[0].equalsIgnoreCase("resetLevels")) {
                        utils.resetLevels(p);
                        p.sendMessage(msg("&aDebug reset all levels for "+p.getDisplayName()));
                    }else if(args[0].equalsIgnoreCase("offlineComplete")) {
                        if(args[1] != null) {
                            utils.offlineComplete(args[1], p);
                        }
                    }else if(args[0].equalsIgnoreCase("resetData")) {
                        if (args[1] != null) {
                            utils.resetLevel(args[1], p);
                            p.sendMessage(msg("&aDebug reset "+args[1]+"'s data for "+p.getDisplayName()));
                        }
                    }

                }
            }
        }
        return true;
    }
}
