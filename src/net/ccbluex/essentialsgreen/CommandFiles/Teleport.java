package net.ccbluex.essentialsgreen.CommandFiles;

import net.ccbluex.essentialsgreen.MainPackage.EssentialsGreen;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Teleport implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender instanceof Player){
			Player p = (Player)sender;
			if(p.hasPermission("EssentialsGreen.tp")){
				if(args.length == 0){
					p.sendMessage(EssentialsGreen.prefix + "/tp <Target> or /tp <Player> <Target>");
				}else if(args.length == 1){
					Player target = Bukkit.getPlayer(args[0]);
					if(!(target == null)){
						p.teleport(target);
						p.sendMessage(EssentialsGreen.prefix + "Teleport...");
					}else p.sendMessage(EssentialsGreen.prefix + "This player is not online");
				}else if(args.length == 2){
					Player p2 = Bukkit.getPlayer(args[0]);
					Player target = Bukkit.getPlayer(args[1]);
					if(!(target == null)){
						if(!(p2 == null)){
							p2.teleport(target);
							p2.sendMessage(EssentialsGreen.prefix + "Teleport...");
						}else p.sendMessage(EssentialsGreen.prefix + "This teleport player is not online");
					}else p.sendMessage(EssentialsGreen.prefix + "This target player is not online");
				}
			}else p.sendMessage(EssentialsGreen.prefix + "You do not have the required permissions");
		}else System.out.println("[EssentialsGreen] You must be a Player!");
		return true;
	}
}