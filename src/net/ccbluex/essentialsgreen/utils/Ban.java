/**
 * 
 */
package net.ccbluex.essentialsgreen.utils;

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
 * @author Izuna Seikatsu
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
	
	public void setTempBan(boolean ban, String reason, String author, Date date, Date enddate) throws IOException {
		//Check values!
		if(reason == null) reason = "";
		if(author == null) author = "";
		if(date == null) date = new Date();
		if(enddate == null) return;
		//Set values.
		offlinePlayer.setBanned(ban);
		setReason(reason);
		setAuthor(author);
		setDate(date);
		setEndDate(date);
		setType(BanType.Temp);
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
		useryaml.set("Ban.date", date.getTime());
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
	
	public void setEndDate(Date date) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("Ban.enddate", date.getTime());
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
		long datetime = useryaml.getLong("Ban.date");
		Date date = new Date(datetime);
		SimpleDateFormat time = new SimpleDateFormat("dd.MM.yyyy - HH:mm:ss");
		return time.format(date);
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
	
	public String getEndDate() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		long datetime = useryaml.getLong("Ban.enddate");
		Date date = new Date(datetime);
		SimpleDateFormat time = new SimpleDateFormat("dd.MM.yyyy - HH:mm:ss");
		return time.format(date);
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