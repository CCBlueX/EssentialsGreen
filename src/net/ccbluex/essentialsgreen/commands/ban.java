package net.ccbluex.essentialsgreen.commands;

import java.util.Date;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.utils.User;

public class ban implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender p, Command cmd, String Label, final String[] args) {
		if(p.hasPermission("EssentialsGreen.ban")) {
			if(args.length == 0) {
				p.sendMessage(EssentialsGreen.PREFIX + "/ban <Player/uuid> [Reason...]");
			}else{
				//Reason
				String Reason;
				if(args.length == 1) {
					Reason = "§7No Reason!";
				}else{
					Reason = StringAPI.toCompleteString(args, 1);
				}
				if(EssentialsGreen.getAPI().getUserManager().existUser(args[0])) {
					User user = EssentialsGreen.getAPI().getUserManager().getUser(args[0]);
					if(user.getBan().isBanned() == false) {
						try{
							user.getBan().setBan(true, Reason, p.getName(), new Date());
						}catch(Exception e) {
							e.printStackTrace();
						}
						p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Playerisnowbanned").toString().replace("{banplayer}", args[0]));
					}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Thisplayerhasbeenbanned").toString().replace("{banplayer}", args[0]));
				}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("Playerisneverontheserver").toString().replace("{banplayer}", args[0]));
			}
		}else p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}