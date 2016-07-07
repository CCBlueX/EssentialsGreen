package net.ccbluex.essentialsgreen.listeners;

import java.io.IOException;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerLoginEvent.Result;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.utils.User;

import org.bukkit.event.player.PlayerQuitEvent;

public class EGListener implements Listener {
	
	@EventHandler(priority = EventPriority.HIGHEST)
	public void onLogin(PlayerLoginEvent e) {
		Player p = e.getPlayer();
		User user = EssentialsGreen.getAPI().getUserManager().getUser(p.getUniqueId());
		//Banned: Load ban screen and set ban Screen!
		if(e.getResult() == Result.KICK_BANNED)
			e.setKickMessage(user.getBan().getBanScreen());
	}

	@EventHandler(priority= EventPriority.HIGH)
	public void onJoin(PlayerJoinEvent e) {
		Player p = e.getPlayer();
		User user = null;
		//Create or Update the user file from the player!
		try{
			if(EssentialsGreen.getAPI().getUserManager().existUser(p.getUniqueId()) == false) {
				user = EssentialsGreen.getAPI().getUserManager().createUser(p, true);
				EssentialsGreen.getAPI().reloadPrefix();
			}else{
				user = EssentialsGreen.getAPI().getUserManager().getUser(p.getName());
				user.updateUser();
				EssentialsGreen.getAPI().reloadPrefix();
			}
		}catch(Exception exception) {
			exception.printStackTrace();
		}
		
		//Set the join message
		if(!user.isNewPlayer())
			e.setJoinMessage((EssentialsGreen.INSTANCE.getConfig().getString("JoinMessage").replace("{Group}", user.getPrefix()).replace("{Player}", p.getDisplayName())).replace('&', '§'));
		else
			e.setJoinMessage((EssentialsGreen.INSTANCE.getConfig().getString("FirstJoinMessage").replace("{Group}", user.getPrefix()).replace("{Player}", p.getDisplayName())).replace('&', '§'));
		
		//Set is new player to true if is false.
		if(!user.isNewPlayer()) {
			try{
				user.setNewPlayer(false);
			}catch(IOException exception) {
				exception.printStackTrace();
			}
		}
		
		//Send the player to spawn if is join spawn teleport enable in the config.
		if(EssentialsGreen.INSTANCE.getConfig().getString("JoinSpawnTeleport").equalsIgnoreCase("true"))
			p.performCommand("spawn");
	}

	@EventHandler
	public void onQuit(PlayerQuitEvent e) {
		Player p = e.getPlayer();
		User user = EssentialsGreen.getAPI().getUserManager().getUser(p.getName());
		e.setQuitMessage(EssentialsGreen.INSTANCE.getConfig().getString("LeaveMessage").replace("{Group}", user.getPrefix()).replace("{Player}", p.getDisplayName()).replace('&', '§'));
	}

	@EventHandler(priority= EventPriority.HIGHEST)
	public void onChatEvent(AsyncPlayerChatEvent e) {
		Player p = e.getPlayer();
		User user = EssentialsGreen.getAPI().getUserManager().getUser(p.getName());
		//Check: is player op?
		if(p.isOp())
			e.setFormat(EssentialsGreen.INSTANCE.getConfig().getString("ChatFormat").replace("{Group}", user.getPrefix()).replace("{Player}", "§" + EssentialsGreen.INSTANCE.getConfig().getInt("ops-name-color") + p.getDisplayName()).replace("{Message}", e.getMessage()).replace('&', '§'));
		else
			e.setFormat(EssentialsGreen.INSTANCE.getConfig().getString("ChatFormat").replace("{Group}", user.getPrefix()).replace("{Player}", p.getDisplayName()).replace("{Message}", e.getMessage()).replace('&', '§'));
		
		//Check: is player mute?
		if(user.isMute()) {
			//Cancel the event!
			e.setCancelled(true);
			//send mute message
			p.sendMessage(EssentialsGreen.PREFIX + EssentialsGreen.getAPI().getMessageManager().getMessage("youmute").toString());
		}
	}

	@EventHandler
	public void onDeath(PlayerDeathEvent e) {
		Player p = e.getEntity();
		e.setDeathMessage(e.getDeathMessage().replace(p.getName(), p.getDisplayName()));
	}
}