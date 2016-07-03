package net.ccbluex.essentialsgreen.listeners;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

@SuppressWarnings("deprecation")
public class TabCompleteListener implements TabCompleter {

	@Override
	public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args)  {
		List<String> list = new ArrayList<String>();
		String command = cmd.getName();
		
		if(command.equalsIgnoreCase("defaultgamemode")) {
			if(args.length == 1) {
				list.add("survival");
				list.add("creative");
				list.add("adventure");
				list.add("spectator");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("effect")) {
			if(args.length == 2) {
				return list;
			}else if(args.length == 3) {
				list.add("30");
				return list;
			}else if(args.length == 4) {
				list.add("1");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("gamemode") || command.equalsIgnoreCase("gm")) {
			if(args.length == 1) {
				list.add("survival");
				list.add("creative");
				list.add("adventure");
				list.add("spectator");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("give")) {
			if(args.length == 2) {
				Material[] materials = Material.values();
				for(Material material : materials) {
					String name = material.name();
					if(args[1] == null || name.toUpperCase().startsWith(args[1].toUpperCase()))
						list.add(name);
				}
				return list;
			}else if(args.length == 3) {
				list.add("64");
				return list;
			}else if(args.length == 4) {
				list.add("0");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("kill")) {
			if(args.length == 2 && args[0].equalsIgnoreCase("@e")) {
				for(World w : Bukkit.getWorlds())
					list.add(w.getName());
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("seed")) {
			if(args.length == 1) {
				for(World w : Bukkit.getWorlds()) {
					list.add(w.getName());
				}
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("spawnmob")) {
			if(args.length == 1) {
				EntityType[] types = EntityType.values();
				for(EntityType type : types)
					list.add(type.name());
			}else if(args.length == 2) {
				list.add("1");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("spawnpoint")) {
			if(args.length == 2) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					Block b = p.getTargetBlock((HashSet<Byte>)null, 7);
					if(b != null) {
						list.add(""+b.getLocation().getX());
					}
					return list;
				}else{
					list.add("0");
				}
			}else if(args.length == 3) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					Block b = p.getTargetBlock((HashSet<Byte>)null, 7);
					if(b != null) {
						list.add(""+b.getLocation().getY());
					}
					return list;
				}else{
					list.add("0");
				}
			}else if(args.length == 4) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					Block b = p.getTargetBlock((HashSet<Byte>)null, 7);
					if(b != null) {
						list.add(""+b.getLocation().getZ());
					}
					return list;
				}else{
					list.add("0");
				}
			}else if(args.length == 5) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					list.add(p.getWorld().getName());
					return list;
				}else{
					for(World w : Bukkit.getWorlds()) {
						list.add(w.getName());
					}
					return list;
				}
			}
		}else if(command.equalsIgnoreCase("speed")) {
			if(args.length == 1) {
				list.add("2");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("time")) {
			if(args.length == 1) {
				list.add("set");
				list.add("add");
				list.add("query");
				return list;
			}
			
			if(args.length == 2) {
				if(args[0].equalsIgnoreCase("set") || args[0].equalsIgnoreCase("add")) {
					list.add("day");
					list.add("night");
					list.add("0");
					return list;
				}
			}
		}
		
		if(command.equalsIgnoreCase("unban")) {
			if(args.length == 1)
				for(OfflinePlayer op : Bukkit.getBannedPlayers())
					list.add(op.getName());
		}
		
		if(command.equalsIgnoreCase("warp")) {
			if(args.length == 1) {
				list.add("add");
				list.add("remove");
				list.add("list");
				File[] files = new File("plugins/EssentialsGreen/Warp").listFiles();
				for(File f : files)
					list.add(YamlConfiguration.loadConfiguration(f).getString("Name"));
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("whitelist")) {
			if(args.length == 1) {
				list.add("add");
				list.add("remove");
				list.add("list");
				list.add("on");
				list.add("off");
				list.add("reload");
				return list;
			}
		}
		
		if(command.equalsIgnoreCase("xp"))  {
			if(args.length == 1)  {
				list.add("set");
				list.add("add");
				return list;
			}
		}
		return null;
	}
}