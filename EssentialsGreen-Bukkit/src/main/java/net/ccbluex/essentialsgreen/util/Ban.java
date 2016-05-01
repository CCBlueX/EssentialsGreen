/**
 * 
 */
package net.ccbluex.essentialsgreen.util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.API;

/**
 * @author Izuna
 *
 */
@SuppressWarnings("all")
public class Ban {
	
	private User user;
	private OfflinePlayer offlinePlayer;
	
	public Ban(User user) {
		this.user = user;
		this.offlinePlayer = user.getOfflinePlayer();
	}
	
	public void setBan(boolean ban, String reason, String author, Date date) throws IOException {
		//Check values!
		if(reason == null) reason = "";
		if(author == null) author = "";
		if(date == null) date = new Date();
		//Set values.
		offlinePlayer.setBanned(ban);
		setReason(reason);
		setAuthor(author);
		setDate(date);
		setType(BanType.Permanent);
		//Kick the player when online!
		if(offlinePlayer instanceof Player)
			user.getPlayer().kickPlayer(ChatColor.translateAlternateColorCodes('&', getBanScreen()));
	}
	
	public void setReason(String reason) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("Ban.reason", reason);
		useryaml.save(userfile);
	}
	
	public void setDate(Date date) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		SimpleDateFormat time = new SimpleDateFormat("dd.MM.yyyy - HH:mm:ss");
		useryaml.set("Ban.date", time.format(date));
		useryaml.save(userfile);
	}
	
	public void setAuthor(String user) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("Ban.author", user);
		useryaml.save(userfile);
	}
	

	public void setType(BanType type) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("Ban.type", type.name());
		useryaml.save(userfile);
	}
	
	public String getReason() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return useryaml.getString("Ban.reason");
	}
	
	public String getDate() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return useryaml.getString("Ban.date");
	}
	
	public String getAuthor() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return useryaml.getString("Ban.author");
	}

	public BanType getType() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return BanType.of(useryaml.getString("Ban.type"));
	}
	
	public boolean isBanned() {
		return offlinePlayer.isBanned();
	}

	public String getBanScreen() {
		String screen = ChatColor.translateAlternateColorCodes('&', API.getAPI().getMessageManager().getMessage("BanFormat").toString());
		screen = screen.replace("{Reason}", getReason()).replace("{Date}", getDate()).replace("{Author}", getAuthor());
		return screen;
	}
}