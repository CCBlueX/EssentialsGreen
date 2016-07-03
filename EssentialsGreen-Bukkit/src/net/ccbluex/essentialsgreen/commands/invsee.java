package net.ccbluex.essentialsgreen.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;

public class invsee implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender instanceof Player) {
			Player p = (Player)sender;
			if(p.hasPermission("EssentialsGreen.invsee")) {
				if(args.length == 0) {
					p.sendMessage(EssentialsGreen.PREFIX + "/invsee <Player>");
				}else if(args.length > 0) {
					Player target = Bukkit.getPlayer(args[0]);
					if(!(target == null)) {
						p.openInventory(target.getInventory());
					}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The target player is not online");
				}
			}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		return true;
	}
}