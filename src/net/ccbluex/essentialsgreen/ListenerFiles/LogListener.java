package net.ccbluex.essentialsgreen.ListenerFiles;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class LogListener implements Listener {
	
	@EventHandler
	public void ChatLogger(AsyncPlayerChatEvent e){
	    Date date = new Date();
	    SimpleDateFormat Zeit = new SimpleDateFormat("hh:mm:ss_MMMM_yyyy");
		File file = new File("plugins/EssentialsGreen/LogFile.log");
		YamlConfiguration ChatYaml = YamlConfiguration.loadConfiguration(file);
		
		ChatYaml.set(Zeit.format(date) + " | Username : " + e.getPlayer().getName(), e.getMessage());
		try{ChatYaml.save(file);}catch(IOException e1){}
	}
	
	@EventHandler
	public void CommandLogger(PlayerCommandPreprocessEvent e){
	    Date date = new Date();
	    SimpleDateFormat Zeit = new SimpleDateFormat("hh:mm:ss_MMMM_yyyy");
		File file = new File("plugins/EssentialsGreen/LogFile.log");
		YamlConfiguration ChatYaml = YamlConfiguration.loadConfiguration(file);
		
		ChatYaml.set(Zeit.format(date) + " | Username : " + e.getPlayer().getName() + " | Command :", e.getMessage());
		try{ChatYaml.save(file);}catch(IOException e1){}
	}
	
	@EventHandler
	public void PlayerLeave(PlayerQuitEvent e){
	    Date date = new Date();
	    SimpleDateFormat Zeit = new SimpleDateFormat("hh:mm:ss_MMMM_yyyy");
		File file = new File("plugins/EssentialsGreen/LogFile.log");
		YamlConfiguration ChatYaml = YamlConfiguration.loadConfiguration(file);
		
		ChatYaml.set(Zeit.format(date) + " | Username : " + e.getPlayer().getName(), e.getQuitMessage());
		try{ChatYaml.save(file);}catch(IOException e1){}
	}
	
	@EventHandler
	public void PlayerJoin(PlayerJoinEvent e){
	    Date date = new Date();
	    SimpleDateFormat Zeit = new SimpleDateFormat("hh:mm:ss_MMMM_yyyy");
		File file = new File("plugins/EssentialsGreen/LogFile.log");
		YamlConfiguration ChatYaml = YamlConfiguration.loadConfiguration(file);
		
		ChatYaml.set(Zeit.format(date) + " | Username : " + e.getPlayer().getName(), e.getJoinMessage());
		try{ChatYaml.save(file);}catch(IOException e1){}
	}
}