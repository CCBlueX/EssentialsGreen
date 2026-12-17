package net.ccbluex.essentialsgreen.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;

public class list implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label,String[] args) {
		if(sender.hasPermission("EssentialsGreen.list")) {
			sender.sendMessage(EssentialsGreen.PREFIX + "[List]\n" + "There are " + Bukkit.getOnlinePlayers().size() + "/" + Bukkit.getMaxPlayers());
			for(Player p : Bukkit.getOnlinePlayers()) {
				sender.sendMessage("§e" + p.getName());
			}
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}