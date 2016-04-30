/**
 * 
 */
package net.ccbluex.essentialsgreen.commands;

import java.util.HashMap;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

import net.ccbluex.essentialsgreen.EssentialsGreen;

/**
 * @author Izuna
 *
 */
public class backteleport implements CommandExecutor, Listener {

	HashMap<String, Location> lastLocation = new HashMap<String, Location>();
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args){
		if(sender.hasPermission("EssentialsGreen.backteleport")){
			if(sender instanceof Player){
				Player p = (Player)sender;
				Location loc = lastLocation.get(p.getName());
				p.teleport(loc);
				p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("youteleporttolast"));
			}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("youmustplayer"));
		}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("nopermissions"));
		return true;
	}
	
	@EventHandler
	public void onPlayerJoin(PlayerJoinEvent e){
		Player p = e.getPlayer();
		lastLocation.put(p.getName(), p.getLocation());
	}
	
	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent e){
		Player p = e.getPlayer();
		lastLocation.remove(p.getName());
	}
	
	@EventHandler
	public void onPlayerTeleport(PlayerTeleportEvent e){
		Player p = e.getPlayer();
		lastLocation.put(p.getName(), p.getLocation());
	}
	
	@EventHandler
	public void onWorldChange(PlayerChangedWorldEvent e){
		Player p = e.getPlayer();
		lastLocation.put(p.getName(), p.getLocation());
	}
}