package net.ccbluex.essentialsgreen.commands;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;

public class spawn implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		File spawnfile = new File("plugins/EssentialsGreen/spawn.yml");
		YamlConfiguration spawnyml = YamlConfiguration.loadConfiguration(spawnfile);
		if(args.length == 0) {
			if(sender instanceof Player) {
				Player p = (Player)sender;
				if(p.hasPermission("EssentialsGreen.spawn")) {
					if(spawnyml.getString("Spawn.Enable").equalsIgnoreCase("true")) {
						World world = Bukkit.getWorld(spawnyml.getString("Spawn.Location.World"));
						if(world != null) {
							Location SpawnLoc = new Location(world, spawnyml.getDouble("Spawn.Location.X"), spawnyml.getDouble("Spawn.Location.Y"), spawnyml.getDouble("Spawn.Location.Z"), new Float(spawnyml.getString("Spawn.Location.Yaw")), new Float(spawnyml.getString("Spawn.Location.Pitch")));
							p.teleport(SpawnLoc);
							p.sendMessage(EssentialsGreen.prefix + "Teleport...");
						}else p.sendMessage(EssentialsGreen.prefix + "§4[§lError§r§4] The World exist not more!");
					}else p.sendMessage(EssentialsGreen.prefix + "§4[§lError§r§4] No Spawn Found");
				}else p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
			}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		}else if(args.length > 0) {
			if(sender.hasPermission("EssentialsGreen.spawn.other")) {
				if(spawnyml.getString("Spawn.Enable").equalsIgnoreCase("true")) {
					Player target = Bukkit.getPlayer(args[0]);
					if(!(target == null)) {
						World world = Bukkit.getWorld(spawnyml.getString("Spawn.Location.World"));
						if(world != null) {
							Location SpawnLoc = new Location(world, spawnyml.getDouble("Spawn.Location.X"), spawnyml.getDouble("Spawn.Location.Y"), spawnyml.getDouble("Spawn.Location.Z"), new Float(spawnyml.getString("Spawn.Location.Yaw")), new Float(spawnyml.getString("Spawn.Location.Pitch")));
							target.teleport(SpawnLoc);
							target.sendMessage(EssentialsGreen.prefix + "Spawn Teleport By " + sender.getName());
						}else sender.sendMessage(EssentialsGreen.prefix + "§4[§lError§r§4] The World exist not more!");
					}else sender.sendMessage(EssentialsGreen.prefix + "§4[§lError§r§4] The player is not online!");
				}else sender.sendMessage(EssentialsGreen.prefix + "§4[§lError§r§4] No Spawn Found");
			}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		}
		return true;
	}
}