/**
 * 
 */
package net.ccbluex.essentialsgreen.Commands;

import net.ccbluex.essentialsgreen.EGAPI;
import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.util.Languages;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;

/**
 * @author Izuna
 *
 */
public class COMMAND_msg extends Command {

	public COMMAND_msg(String name) {
		super(name);
	}

	@SuppressWarnings("deprecation")
	@Override
	public void execute(CommandSender sender, String[] args) {
		if(sender.hasPermission("EssentialsGreen.msg")){ 
			if(args.length < 1){
				String player;
				if(args[0] == null){
					player = "<Spieler>";
				}else{
					player = args[0];
				}
				sender.sendMessage("§c/bcmsg " + player + " <Nachricht>");
			}else{
				ProxiedPlayer input = ProxyServer.getInstance().getPlayer(args[0]);
				CommandSender output = sender;
				String msg = StringAPI.toCompleteString(	args, 1);
				if(input != null){
					input.sendMessage("§4[§7MSG§4] §7" + output.getName() + " -> " + input.getName() + ":" +  msg);
					output.sendMessage("§cDie nachricht wurde versendet!");
				}else sender.sendMessage("§cDer Spieler konnte nicht gefunden werden!");
			}
		}else sender.sendMessage(EGAPI.getAPI().getMessageManager().getMessage("NoPermissions", Languages.German));
	}
}