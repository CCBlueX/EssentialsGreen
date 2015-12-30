package net.ccbluex.essentialsgreen.Commands;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.APIs.BukkitAPI;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class nick implements CommandExecutor {
	
	@Override
	public boolean onCommand(final CommandSender sender, Command cmd, String Label,String[] args) {
		if(sender.hasPermission("EssentialsGreen.nick")){
			if(sender instanceof Player){
				Player p = (Player)sender;
				//Is NickNamer installed?
				boolean nicknamer = false;
				if(BukkitAPI.getPlugins().contains("NickNamer")){
					nicknamer = true;
				}
				
				if(args.length == 0){
					p.sendMessage(EssentialsGreen.prefix + "/nick <off/name>");
				}else if(args.length > 0){
					if(args[0].length() < 16){
						if(args[0].equalsIgnoreCase("off")){
							String beforename = p.getDisplayName();
							String name = p.getName();
							p.setDisplayName(name);
							p.setPlayerListName(name);
							if(nicknamer){
								de.inventivegames.nickname.Nicks.removeNick(p.getUniqueId());
								de.inventivegames.nickname.Nicks.removeSkin(p.getUniqueId());
							}
							p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("yournameisnowagain").replace("{Player}", p.getName()).replace("{Nick}", beforename));
						}else{
							String prefix = EssentialsGreen.maintance.getConfig().getString("NickNamePrefix").replace('&', '§');
							String nickname = prefix + args[0];
							p.setDisplayName(nickname);
							p.setPlayerListName(nickname);
							if(nicknamer){
								de.inventivegames.nickname.Nicks.setNick(p.getUniqueId(), nickname);
								de.inventivegames.nickname.Nicks.setSkin(p.getUniqueId(), args[0]);
							}
							p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("yournameisnow").replace("{Player}", p.getName()).replace("{Nick}", nickname));
						}
					}else p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("thenamemustunder"));
				}
			}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("youmustplayer"));
		}else sender.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getEssentialsGreenManager().getMessageManager().getMessage("nopermissions"));
		return true;
	}
}