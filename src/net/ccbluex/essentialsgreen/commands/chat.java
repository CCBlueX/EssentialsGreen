package net.ccbluex.essentialsgreen.commands;

import java.util.Collection;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.APIs.StringAPI;
import net.ccbluex.essentialsgreen.EssentialsGreen;

public class chat implements CommandExecutor {

	@SuppressWarnings("unchecked")
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(sender.hasPermission("EssentialsGreen.chat")) {
			if(args.length == 0) {
				sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatmanagerprefix").toString() + "\n"
						+ "§e/chat clear <Player/@a>\n"
						+ "§e/chat send <Player/@a> <Message>\n"
						+ "§e/chat mute <Player/@a> <true/false>");
			}else if(args.length > 0) {
				if(args[0].equalsIgnoreCase("clear")) {
					if(args.length > 1) {
						if(args[1].equalsIgnoreCase("@a")) {
							EssentialsGreen.getAPI().getChatManager().clear((Collection<Player>)Bukkit.getOnlinePlayers());
							sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatclearall"));
						}else if(Bukkit.getPlayer(args[1]) != null) {
							Player p = Bukkit.getPlayer(args[1]);
							EssentialsGreen.getAPI().getChatManager().clear(p);
							sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatclearforplayer").toString().replace("{Player}", p.getDisplayName()));
						}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("theplayercannotfound").toString());
					}else sender.sendMessage(EssentialsGreen.PREFIX + "/chat clear <Player/@a>");
				}else if(args[0].equalsIgnoreCase("send")) {
					if(args.length > 2) {
						if(args[1].equalsIgnoreCase("@a")) {
							EssentialsGreen.getAPI().getChatManager().send((Collection<Player>)Bukkit.getOnlinePlayers(), ChatColor.translateAlternateColorCodes('&', StringAPI.toCompleteString(args, 2)));
							sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatsendforall"));
						}else if(Bukkit.getPlayer(args[1]) != null) {
							Player p = Bukkit.getPlayer(args[1]);
							EssentialsGreen.getAPI().getChatManager().send(p, ChatColor.translateAlternateColorCodes('&', StringAPI.toCompleteString(args, 2)));
							sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatsendforplayer").toString().replace("{Player}", p.getDisplayName()));
						}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("theplayercannotfound").toString());
					}else sender.sendMessage(EssentialsGreen.PREFIX + "/chat send <Player/@a> <Message>");
				}else if(args[0].equalsIgnoreCase("mute")) {
					if(args.length > 2) {
						if(args[1].equalsIgnoreCase("@a")) {
							boolean b = Boolean.parseBoolean(args[2]);
							try{
								EssentialsGreen.getAPI().getChatManager().mute(Bukkit.getOnlinePlayers(), b);
								sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatmuteforall"));
							}catch(NullPointerException e) {
								sender.sendMessage(EssentialsGreen.PREFIX + "/chat mute <Player/@a> <true/false>");
							}catch(Exception e) {}
						}else if(Bukkit.getPlayer(args[1]) != null) {
							Player p = Bukkit.getPlayer(args[1]);
							boolean b = Boolean.parseBoolean(args[2]);
							try{
								EssentialsGreen.getAPI().getChatManager().mute(p, b);
								sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("chatmuteforplayer").toString().replace("(Player)", p.getDisplayName()));
							}catch(NullPointerException e) {
								sender.sendMessage(EssentialsGreen.PREFIX + "/chat mute <Player/@a> <true/false>");
							}catch(Exception e) {}
						}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("theplayercannotfound").toString());
					}else sender.sendMessage(EssentialsGreen.PREFIX + "/chat mute <Player/@a> <true/false>");
				}
			}
		}else sender.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("nopermissions").toString());
		return true;
	}
}