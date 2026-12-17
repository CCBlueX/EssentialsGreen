/**
 * 
 */
package net.ccbluex.essentialsgreen.utils;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.util.UUID;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

/**
 * @author Izuna Seikatsu
 *
 */
public class User {
	
	private OfflinePlayer offlinePlayer;
	
	public User(OfflinePlayer offlinePlayer) {
		this.offlinePlayer = offlinePlayer;
	}
	
	public Player getPlayer() {
		return offlinePlayer.getPlayer();
	}
	
	public OfflinePlayer getOfflinePlayer() {
		return offlinePlayer;
	}
	
	public UUID getUUID() {
		return offlinePlayer.getUniqueId();
	}
		
	public InetSocketAddress getAddress() {
		return getPlayer().getAddress();
	}
	
	
	public Ban getBan() {
		return new Ban(this);
	}
	
	public void setMute(boolean mute) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("Mute.enable", mute);
		useryaml.save(userfile);
	}
	
	public boolean isMute() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return useryaml.getString("Mute.enable").equalsIgnoreCase("true");
	}
	
	public void updateUser() throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("Username", offlinePlayer.getName());
		Player p = getPlayer();
		if(p != null) {
			useryaml.set("IP", p.getAddress().getAddress().toString());
			useryaml.set("Port", p.getAddress().getPort());
		}
		useryaml.save(userfile);
	}
	
	public int getPing() throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {
		Player p = getPlayer();
		if(p != null) {
			Object nms_player = p.getClass().getMethod("getHandle").invoke(p);
			Field fieldPing = nms_player.getClass().getDeclaredField("ping");
			fieldPing.setAccessible(true);
			return fieldPing.getInt(nms_player);
		}
		return -1;
	}
	
	public String getPrefix() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return useryaml.getString("prefix");
	}
	
	public void setPrefix(String prefix) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("prefix", prefix);
		useryaml.save(userfile);
	}
	
	public boolean isNewPlayer() {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		return useryaml.getBoolean("IsNewPlayer");
	}
	
	public void setNewPlayer(boolean isnewplayer) throws IOException {
		File userfile = new File("plugins/EssentialsGreen/users/" + offlinePlayer.getUniqueId().toString() + ".user");
		YamlConfiguration useryaml = YamlConfiguration.loadConfiguration(userfile);
		useryaml.set("IsNewPlayer", isnewplayer);
		useryaml.save(userfile);
	}
}