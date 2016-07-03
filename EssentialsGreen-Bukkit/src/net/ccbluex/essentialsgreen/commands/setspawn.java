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
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender instanceof Player) {
			Player p = (Player)sender;
			if(p.hasPermission("EssntialsGreen.setspawn")) {
				Location loc = p.getLocation();
				File spawnfile = new File("plugins/EssentialsGreen/spawn.yml");
				YamlConfiguration spawnyml = YamlConfiguration.loadConfiguration(spawnfile);
				spawnyml.set("Spawn.Enable", true);
				spawnyml.set("Spawn.Location.X", loc.getX());
				spawnyml.set("Spawn.Location.Y", loc.getY());
				spawnyml.set("Spawn.Location.Z", loc.getZ());
				spawnyml.set("Spawn.Location.Yaw", loc.getYaw());
				spawnyml.set("Spawn.Location.Pitch", loc.getPitch());
				spawnyml.set("Spawn.Location.World", loc.getWorld().getName());
				p.sendMessage(EssentialsGreen.prefix + "Spawn Location set!");
				try{
					spawnyml.save(spawnfile);
				}catch (IOException e) {
					e.printStackTrace();
				}
			}else p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		}else System.out.println(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		return true;
	}
}