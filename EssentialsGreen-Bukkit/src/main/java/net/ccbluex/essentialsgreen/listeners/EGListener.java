package net.ccbluex.essentialsgreen.listeners;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.YamlConfiguration;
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
import net.ccbluex.essentialsgreen.util.User;

import org.bukkit.event.player.PlayerQuitEvent;

public class EGListener implements Listener {

	@EventHandler(priority = EventPriority.HIGHEST)
	public void PlayerLogin(PlayerLoginEvent e){
		Player p = e.getPlayer();
		User user = EssentialsGreen.getAPI().getUserManager().getUser(p.getUniqueId());
		//Banned: Load ban screen and set ban Screen!
		if(e.getResult() == Result.KICK_BANNED){
			e.setKickMessage(user.getBan().getBanScreen());
		}
	}

	@EventHandler(priority= EventPriority.HIGH)
	public void PlayerJoin(PlayerJoinEvent e){
		Player p = e.getPlayer();
		User user = null;
		//Create or Update the user file from the player!
		try{
			if(EssentialsGreen.getAPI().getUserManager().existUser(p.getUniqueId()) == false){
				user = EssentialsGreen.getAPI().getUserManager().createUser(p, true);
				EssentialsGreen.getAPI().reloadPrefix();
			}else{
				user = EssentialsGreen.getAPI().getUserManager().getUser(p.getName());
				user.updateUser();
				EssentialsGreen.getAPI().reloadPrefix();
			}
		}catch(Exception ex){
			ex.printStackTrace();
		}
		
		//JoinMessage
		if(user.isNewPlayer() == false){
			e.setJoinMessage((EssentialsGreen.instance.getConfig().getString("JoinMessage").replace("{Group}", user.getPrefix()).replace("{Player}", p.getDisplayName())).replace('&', '§'));
		}else{
			e.setJoinMessage((EssentialsGreen.instance.getConfig().getString("FirstJoinMessage").replace("{Group}", user.getPrefix()).replace("{Player}", p.getDisplayName())).replace('&', '§'));
			try{
				user.setNewPlayer(false);
			}catch(IOException e1){}
		}
		
		//SpawnTeleport with a if methode
		if(EssentialsGreen.instance.getConfig().getString("JoinSpawnTeleport").equalsIgnoreCase("true"))
			p.performCommand("Spawn");
	}

	@EventHandler
	public void PlayerLeave(PlayerQuitEvent e){
		Player p = e.getPlayer();
		YamlConfiguration UserFileYaml = YamlConfiguration.loadConfiguration(new File("plugins/EssentialsGreen/users/" + p.getUniqueId().toString() + ".user"));
		e.setQuitMessage(EssentialsGreen.instance.getConfig().getString("LeaveMessage").replace("{Group}", UserFileYaml.getString("GroupPrefix")).replace("{Player}", p.getDisplayName()).replace('&', '§'));
	}

	@EventHandler(priority= EventPriority.HIGHEST)
	public void PlayerChatEvent(AsyncPlayerChatEvent e){
		Player p = e.getPlayer();
		User user = EssentialsGreen.getAPI().getUserManager().getUser(p.getName());
		File UserFile = new File("plugins/EssentialsGreen/users/" + p.getUniqueId().toString() + ".user");
		YamlConfiguration UserFileYaml = YamlConfiguration.loadConfiguration(UserFile);
		//Check: is player op?
		if(p.isOp())
			e.setFormat(EssentialsGreen.instance.getConfig().getString("ChatFormat").replace("{Group}", UserFileYaml.getString("GroupPrefix")).replace("{Player}", "§" + EssentialsGreen.instance.getConfig().getInt("ops-name-color") + p.getDisplayName()).replace("{Message}", e.getMessage()).replace('&', '§'));
		else
			e.setFormat(EssentialsGreen.instance.getConfig().getString("ChatFormat").replace("{Group}", UserFileYaml.getString("GroupPrefix")).replace("{Player}", p.getDisplayName()).replace("{Message}", e.getMessage()).replace('&', '§'));
		
		//Check: is player mute?
		if(user.isMute()){
			//Cancel the event!
			e.setCancelled(true);
			//send mute message
			p.sendMessage(EssentialsGreen.prefix + EssentialsGreen.getAPI().getMessageManager().getMessage("youmute").toString());
		}
	}

	@EventHandler
	public void PlayerDeth(PlayerDeathEvent e){
		Player p = e.getEntity();
		e.setDeathMessage(e.getDeathMessage().replace(p.getName(), p.getDisplayName()));
	}
}