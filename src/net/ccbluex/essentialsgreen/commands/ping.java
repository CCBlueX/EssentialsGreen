/**
 * 
 */
package net.ccbluex.essentialsgreen.commands;

import java.lang.reflect.InvocationTargetException;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;

/**
 * @author Izuna Seikatsu
 *
 */
public class ping implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(sender.hasPermission("EssentialsGreen.ping")) {
			if(args.length == 0) {
				if(sender instanceof Player) {
					try{
						int Ping = EssentialsGreen.getAPI().getUserManager().getUser(sender.getName()).getPing();
						sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Yourping").toString().replace("{Player}", sender.getName()).replace("{Ping}", String.valueOf(Ping)));
					}catch(NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
						sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("UnError"));
						e.printStackTrace();
					}
				}else sender.sendMessage(EssentialsGreen.PREFIX + "/ping <Player>");
			}else if(args.length > 0) {
				if(sender.hasPermission("EssentialsGreen.ping.other")) {
					Player p = Bukkit.getPlayer(args[0]);
					if(p != null) {
						try{
							int Ping = EssentialsGreen.getAPI().getUserManager().getUser(args[0]).getPing();
							sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Thepingfromplayer").toString().replace("{Player}", Bukkit.getPlayer(args[0]).getName()).replace("{Ping}", String.valueOf(Ping)));
						}catch(NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
							sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("UnError"));
							e.printStackTrace();
						}
					}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("theplayercannotfound"));
				}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions").toString());
			}
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions").toString());
		return true;
	}
}