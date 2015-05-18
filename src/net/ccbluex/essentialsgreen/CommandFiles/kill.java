package net.ccbluex.essentialsgreen.CommandFiles;

import net.ccbluex.essentialsgreen.ApiFiles.OnlinePlayersAPI;
import net.ccbluex.essentialsgreen.MainPackage.EssentialsGreen;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

public class kill implements CommandExecutor{

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender.hasPermission("EssentialsGreen.kill")){
			if(args.length == 0){
				sender.sendMessage(EssentialsGreen.prefix + "/kill <Player|@a|@e <World>>");
			}else if(args.length > 0){
				if(args[0].equalsIgnoreCase("@a")){
					ArrayList<String> Players = OnlinePlayersAPI.getAllOnlinePlayers();
					for(int i = 0; Players.size() > i; i++){
						Bukkit.getPlayer(Players.get(i)).setHealth(20.0);
					}
				}else if(args[0].equalsIgnoreCase("@e")){
					if(args.length > 1){
						World W = Bukkit.getWorld(args[1]); 
						if(!(W == null)){
							ArrayList<String> Players = OnlinePlayersAPI.getAllOnlinePlayers();
							for(int i = 0; Players.size() > i; i++){
								Player p = Bukkit.getPlayer(Players.get(i));
								if(p.getWorld().getName().equalsIgnoreCase(args[1])){
									p.setHealth(20.0);
								}
							}
							
							List<Entity> e = Bukkit.getWorld(args[1]).getEntities();
							for(int i = 0; e.size() > i; i++){
								Entity E = e.get(i);
								if(!E.getType().equals(EntityType.PLAYER)){
									E.remove();	
								}
							}
						}else sender.sendMessage(EssentialsGreen.prefix + "The World exist not!");
					}else sender.sendMessage(EssentialsGreen.prefix + "Please provide a World");
				}else{
					Player target = Bukkit.getPlayer(args[0]);
					if(!(target == null)){
						target.setHealth(0.0);
					}else sender.sendMessage(EssentialsGreen.prefix + "This player is not online");
				}
			}
		}else sender.sendMessage(EssentialsGreen.prefix + "You do not have the required permissions");
		return true;
	}
}