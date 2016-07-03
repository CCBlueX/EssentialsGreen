package net.ccbluex.essentialsgreen.commands;

import net.ccbluex.essentialsgreen.EssentialsGreen;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class tp implements CommandExecutor {
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender.hasPermission("EssentialsGreen.tp")) {
			if(args.length == 1) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					Player target = Bukkit.getPlayer(args[0]);
					if(target != null) {
						p.teleport(target);
						p.sendMessage(EssentialsGreen.PREFIX + "Teleport...");
					}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The player is not online");
				}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
			}else if(args.length == 2) {
				Player target = Bukkit.getPlayer(args[0]);
				Player dp = Bukkit.getPlayer(args[1]);
				if(target != null) {
					if(dp != null) {
						target.teleport(dp);
						target.sendMessage(EssentialsGreen.PREFIX + "Teleport...");
					}else sender.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] This destination player is not online");
				}else sender.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The target player is not online");
			}else if(args.length == 4) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					try{
						World world = Bukkit.getWorld(args[3].replace("~", p.getLocation().getWorld().getName()));
						if(world != null) {
							Double x = Double.parseDouble(args[0].replace("~", String.valueOf(p.getLocation().getX())));
							Double y = Double.parseDouble(args[1].replace("~", String.valueOf(p.getLocation().getY())));
							Double z = Double.parseDouble(args[2].replace("~", String.valueOf(p.getLocation().getZ())));
							Location loc = new Location(world, x, y, z);
							p.teleport(loc);
							p.sendMessage(EssentialsGreen.PREFIX + "Teleport...");
						}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The World '" + args[3] + "' exist not!");
					}catch(NumberFormatException e) {
						p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] Syntax error!");
					}
				}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
			}else if(args.length > 4) {
				Player target = Bukkit.getPlayer(args[0]);
				if(target != null) {
					try{
						World world = Bukkit.getWorld(args[4].replace("~", target.getLocation().getWorld().getName()));
						if(world != null) {
							Double x = Double.parseDouble(args[1].replace("~", String.valueOf(target.getLocation().getX())));
							Double y = Double.parseDouble(args[2].replace("~", String.valueOf(target.getLocation().getY())));
							Double z = Double.parseDouble(args[3].replace("~", String.valueOf(target.getLocation().getZ())));
							Location loc = new Location(world, x, y, z);
							target.teleport(loc);
							target.sendMessage(EssentialsGreen.PREFIX + "Teleport...");
						}else sender.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The World '" + args[3] + "' exist not!");
					}catch(NumberFormatException e) {
						sender.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] Syntax error!");
					}
				}else sender.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The target player is not online");
			}else 				sender.sendMessage(EssentialsGreen.PREFIX + "/tp [target player] <destination player> or /tp [target player] <x> <y> <z> <world>");
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}