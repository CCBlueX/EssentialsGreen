package net.ccbluex.essentialsgreen.commands;

import java.io.File;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.utils.Results;
import net.ccbluex.essentialsgreen.utils.Warp;

public class warp implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender.hasPermission("EssentialsGreen.Warp")) {
			if(sender instanceof Player) {
				Player p = (Player)sender;
				if(args.length == 0) {
					p.sendMessage(EssentialsGreen.PREFIX + " [Warp Manager]\n"
							+ "/warp <Warp>\n"
							+ "/warp add <Name>\n"
							+ "/warp remove <Name>\n"
							+ "/warp list\n");
				}else if(args.length > 0) {
					if(args[0].equalsIgnoreCase("add")) {
						if(p.hasPermission("EssentialsGreen.Warp.*") | p.hasPermission("EssentialsGreen.Warp.add")) {
							if(args.length > 1) {
								if(!EssentialsGreen.getAPI().getWarpManager().contains(args[1])) {
									EssentialsGreen.getAPI().getWarpManager().addWarp(args[1], p.getLocation());
									p.sendMessage(EssentialsGreen.PREFIX + "Warp add!");
								}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] This Warp already exists!");
							}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] Please write a WarpName");
						}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] You do not have the permissions for the command!");
					}else if(args[0].equalsIgnoreCase("remove")) {
						if(p.hasPermission("EssentialsGreen.Warp.*") | p.hasPermission("EssentialsGreen.Warp.remove")) {
							if(args.length > 1) {
								if(EssentialsGreen.getAPI().getWarpManager().removeWarp(args[1]) == Results.Success) {
									p.sendMessage(EssentialsGreen.PREFIX + "Warp deleted!");
								}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] This Warp exists not!");
							}
						}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] You do not have the permissions for the command!");
					}else if(args[0].equalsIgnoreCase("list")) {
						if(p.hasPermission("EssentialsGreen.Warp.*") | p.hasPermission("EssentialsGreen.Warp.list")) {
							p.sendMessage(EssentialsGreen.PREFIX + "Warp List");
							File WarpFile = new File("plugins/EssentialsGreen/Warp");
							File[] Files = WarpFile.listFiles();
							for(int i = 0; i < Files.length; i++) {
								p.sendMessage("§e" + YamlConfiguration.loadConfiguration(Files[i]).getString("Name"));
							}
							p.sendMessage("§3" + Files.length + " warps exist!");
						}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] You do not have the permissions for the command!");
					}else{
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + args[0] + ".yml");
						if(WarpFile.exists()) {
							if(p.hasPermission("EssentialsGreen.Warp." + args[0]) | p.hasPermission("EssentialsGreen.Warp.*")) {
								Warp warp = EssentialsGreen.getAPI().getWarpManager().getWarp(args[0]);
								if(warp.getLocation() != null) {
									p.teleport(warp.getLocation());
									p.sendMessage(EssentialsGreen.PREFIX + "Teleport...");
								}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The World exist not more!");
							}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] You do not have the permissions for the Warp!");
						}else p.sendMessage(EssentialsGreen.PREFIX + "§4[§lError§r§4] The Warp exist not more!");
					}
				}
			}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}