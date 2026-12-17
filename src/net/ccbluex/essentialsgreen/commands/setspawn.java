package net.ccbluex.essentialsgreen.commands;

import java.io.File;
import java.io.IOException;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;

public class setspawn implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender instanceof Player) {
			Player player = (Player) sender;
			if(player.hasPermission("EssntialsGreen.setspawn")) {
				Location loc = player.getLocation();
				File spawnfile = new File("plugins/EssentialsGreen/spawn.yml");
				YamlConfiguration spawnyml = YamlConfiguration.loadConfiguration(spawnfile);
				spawnyml.set("enable", true);
				spawnyml.set("X", loc.getX());
				spawnyml.set("Y", loc.getY());
				spawnyml.set("Z", loc.getZ());
				spawnyml.set("Yaw", loc.getYaw());
				spawnyml.set("Pitch", loc.getPitch());
				spawnyml.set("World", loc.getWorld().getName());
				player.sendMessage(EssentialsGreen.PREFIX + "Spawn Location set!");
				try{
					spawnyml.save(spawnfile);
				}catch (IOException e) {
					e.printStackTrace();
				}
			}else
				player.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		}else
			sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		return true;
	}
}