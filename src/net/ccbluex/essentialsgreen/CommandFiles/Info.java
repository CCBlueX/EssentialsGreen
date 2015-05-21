package net.ccbluex.essentialsgreen.CommandFiles;

import net.ccbluex.essentialsgreen.ApiFiles.OnlinePlayersAPI;
import net.ccbluex.essentialsgreen.MainPackage.EssentialsGreen;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class Info implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label,String[] args){
		if(sender.hasPermission("EssentialsGreen.Info")){
			String BV = Bukkit.getVersion();
			int MP = Bukkit.getMaxPlayers();
			int P = OnlinePlayersAPI.getAllOnlinePlayers().size();
			String IP = Bukkit.getIp();
			String Motd = Bukkit.getMotd();
			boolean OnlineMode = Bukkit.getOnlineMode();
			sender.sendMessage(EssentialsGreen.prefix + " [Info]\nThere are " + P + "/" + MP + "\nIP : " + IP + "\nMOTD : " + Motd + "\nOnlineMode : " + OnlineMode + "\nVersion : " + BV);
		}
		return true;
	}

}
