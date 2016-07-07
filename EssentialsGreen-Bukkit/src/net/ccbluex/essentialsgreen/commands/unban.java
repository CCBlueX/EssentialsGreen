package net.ccbluex.essentialsgreen.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.utils.User;

public class unban implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender p, Command cmd, String Label, String[] args) {
		if(p.hasPermission("EssentialsGreen.unban")) {
			if(args.length == 0) {
				p.sendMessage(EssentialsGreen.PREFIX + "/unban <Player>");
			}else if(args.length > 0) {
				if(EssentialsGreen.getAPI().getUserManager().existUser(args[0])) {
					User user = EssentialsGreen.getAPI().getUserManager().getUser(args[0]);
					if(user.getBan().isBanned() == true) {
						try{
							user.getBan().setBan(false, null, null, null);
						}catch (Exception e) {
							e.printStackTrace();
						}
						p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Playerisnotmorebanned").toString().replace("{banplayer}", args[0]));
					}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Playerisnotbanned").toString().replace("{banplayer}", args[0]));
				}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Playerisneverontheserver").toString().replace("{banplayer}", args[0]));
			}else p.sendMessage(EssentialsGreen.PREFIX + "/unban <Player>");
		}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}