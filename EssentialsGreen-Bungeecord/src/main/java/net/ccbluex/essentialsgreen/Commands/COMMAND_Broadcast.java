/**
 * 
 */
package net.ccbluex.essentialsgreen.Commands;

import net.ccbluex.essentialsgreen.EGAPI;
import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.util.Languages;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;

/**
 * @author Izuna
 *
 */
public class COMMAND_Broadcast extends Command {

	public COMMAND_Broadcast(String name) {
		super(name);
	}

	@SuppressWarnings("deprecation")
	@Override
	public void execute(CommandSender sender, String[] args) {
		if(sender.hasPermission("EssentialsGreen.broadcast")){
			if(args.length == 0){
				sender.sendMessage("§c/bcbroadcast <Nachricht>");
			}else{
				String message = StringAPI.toCompleteString(args, 0);
				EssentialsGreen.maintance.getProxy().broadcast(message);
				sender.sendMessage("§eDie nachricht wurde gesendet.");
			}
		}else sender.sendMessage(EGAPI.getAPI().getMessageManager().getMessage("NoPermissions", Languages.German));
	}
}