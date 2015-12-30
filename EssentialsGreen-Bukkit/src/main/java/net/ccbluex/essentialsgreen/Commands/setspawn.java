package net.ccbluex.essentialsgreen.Commands;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import java.io.IOException;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class setspawn implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender instanceof Player){
			Player p = (Player)sender;
			if(p.hasPermission("EssntialsGreen.setspawn")){
				Location loc = p.getLocation();
				YamlConfiguration SY = EssentialsGreen.maintance.SpawnYaml;
				SY.set("Spawn.Enable", true);
				SY.set("Spawn.Location.X", loc.getX());
				SY.set("Spawn.Location.Y", loc.getY());
				SY.set("Spawn.Location.Z", loc.getZ());
				SY.set("Spawn.Location.Yaw", loc.getYaw());
				SY.set("Spawn.Location.Pitch", loc.getPitch());
				SY.set("Spawn.Location.World", loc.getWorld().getName());
				p.sendMessage(EssentialsGreen.prefix + "Spawn Location set!");
				try{
					SY.save(EssentialsGreen.maintance.SpawnFile);
				}catch (IOException e) {
					e.printStackTrace();
				}
			}else p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("nopermissions"));
		}else System.out.println(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("youmustplayer"));
		return true;
	}
}