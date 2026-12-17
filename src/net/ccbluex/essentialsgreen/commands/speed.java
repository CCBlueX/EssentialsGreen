package net.ccbluex.essentialsgreen.commands;

import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.EssentialsGreen;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class speed implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender.hasPermission("EssentialsGreen.speed")) {
			if(args.length == 1) {
				if(sender instanceof Player) {
					Player p = (Player)sender;
					if(StringAPI.isInteger(args[0])) {
						float i = new Float(args[0])/10;
						if(Integer.parseInt(args[0]) < 11) {
							if(p.isFlying()) {
								p.setFlySpeed(i);
								p.sendMessage(EssentialsGreen.PREFIX + "Fly Speed changed!");
							}else{
								p.setWalkSpeed(i);
								p.sendMessage(EssentialsGreen.PREFIX + "Walk Speed changed!");
							}
						}else p.sendMessage(EssentialsGreen.PREFIX + "Please Write a number under 11");
					}else p.sendMessage(EssentialsGreen.PREFIX + "This is not a number");
				}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
			}else{
				if(args.length > 1) {
					Player target = Bukkit.getPlayer(args[1]);
					if(!(target == null)) {
						if(StringAPI.isInteger(args[0])) {
							float i = new Float(args[0])/10;
							if(Integer.parseInt(args[0]) < 11) {
								if(target.isFlying()) {
									target.setFlySpeed(i);
									target.sendMessage(EssentialsGreen.PREFIX + "Fly Speed changed!");
									sender.sendMessage(EssentialsGreen.PREFIX + "Fly Speed changed from " + args[1] + "!");
								}else{
									target.setWalkSpeed(i);
									target.sendMessage(EssentialsGreen.PREFIX + "Walk Speed changed!");
									sender.sendMessage(EssentialsGreen.PREFIX + "Walk Speed changed from " + args[1] + "!");
								}
							}else sender.sendMessage(EssentialsGreen.PREFIX + "Please Write a number under 11");
						}else sender.sendMessage(EssentialsGreen.PREFIX + "This is not a number");
					}else sender.sendMessage(EssentialsGreen.PREFIX + "This player is not online");
				}else sender.sendMessage(EssentialsGreen.PREFIX + "/speed <number> [Player]");
			}
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}