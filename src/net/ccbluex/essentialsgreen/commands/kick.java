package net.ccbluex.essentialsgreen.commands;

import net.md_5.bungee.api.ChatColor;
import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.EssentialsGreen;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class kick implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender p, Command cmd, String Label, String[] args) {
			if(p.hasPermission("EssentialsGreen.kick")) {
				if(args.length == 0) {
					p.sendMessage(EssentialsGreen.PREFIX + "/kick <Player> <Reason...>");
				}else{
					//Reason
					String Reason;
					if(args.length == 1) {
						Reason = "§7You kicked from this Server!";
					}else{
						Reason = StringAPI.toCompleteString(args, 1);
					}
					//Kick
					Player kickPlayer = Bukkit.getPlayer(args[0]);
					if(!(kickPlayer == null)) {
						kickPlayer.kickPlayer(ChatColor.translateAlternateColorCodes('&', EssentialsGreen.getAPI().getMessageManager().getMessage("Kick-Prefix").toString() + " " + Reason));
						Bukkit.broadcastMessage(EssentialsGreen.PREFIX + args[0] + " was kicked, Reason : " + Reason);
					}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The player is not online");
				}
			}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}