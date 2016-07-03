package net.ccbluex.essentialsgreen.commands;

import net.ccbluex.essentialsgreen.EssentialsGreen;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public class nick implements CommandExecutor, Listener {
	
	@Override
	public boolean onCommand(final CommandSender sender, Command cmd, String Label,String[] args) {
		if(sender.hasPermission("EssentialsGreen.nick")) {
			if(sender instanceof Player) {
				Player p = (Player)sender;
				
				if(args.length == 0) {
					p.sendMessage(EssentialsGreen.prefix + "/nick <off/name>");
				}else if(args.length > 0) {
					if(args[0].length() < 16) {
						if(args[0].equalsIgnoreCase("off")) {
							String beforename = p.getDisplayName();
							String name = p.getName();
							p.setDisplayName(name);
							p.setPlayerListName(name);
							p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("yournameisnowagain").replace("{Player}", p.getName()).replace("{Nick}", beforename));
						}else{
							String prefix = EssentialsGreen.instance.getConfig().getString("NickNamePrefix").replace('&', '§');
							String nickname = prefix + args[0];
							p.setDisplayName(nickname);
							p.setPlayerListName(nickname);
							p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("yournameisnow").replace("{Player}", p.getName()).replace("{Nick}", nickname));
						}
					}else p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("thenamemustunder"));
				}
			}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("youmustplayer"));
		}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}