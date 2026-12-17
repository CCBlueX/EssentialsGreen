/**
 * 
 */
package net.ccbluex.essentialsgreen.managers;

import java.io.File;
import java.io.IOException;

import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;

import net.ccbluex.essentialsgreen.APIs.FileAPI;
import net.ccbluex.essentialsgreen.EssentialsGreen;

/**
 * @author Izuna Seikatsu
 *
 */
public class MessageManager {
	
	public String getMessage(String path) {
		YamlConfiguration yaml = FileAPI.getYaml("plugins/EssentialsGreen/message.yml");
		
		String rawmessage = ChatColor.translateAlternateColorCodes('&', yaml.getString(path));
		return rawmessage;
	}
	
	public void setMessage(String message, String path) throws IOException {
		YamlConfiguration yaml = FileAPI.getYaml("plugins/EssentialsGreen/message.yml");
		File messagefile = FileAPI.getFile("plugins/EssentialsGreen/message.yml");
		yaml.set(path, message);
		yaml.save(messagefile);
	}
	
	public void create() {
		EssentialsGreen.INSTANCE.saveResource("message.yml", true);
	}
	
	public void createifnotexist() {
		EssentialsGreen.INSTANCE.saveResource("message.yml", false);
	}
}