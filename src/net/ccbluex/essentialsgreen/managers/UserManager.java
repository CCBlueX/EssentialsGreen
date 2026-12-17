/**
 * 
 */
package net.ccbluex.essentialsgreen.managers;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.APIs.FileAPI;
import net.ccbluex.essentialsgreen.utils.User;

/**
 * @author Izuna Seikatsu
 *
 */
@SuppressWarnings("all")
public class UserManager {

	public User createUser(Player p, boolean isNew) throws IOException {
		if(p != null) {
			YamlConfiguration defaultyaml = YamlConfiguration.loadConfiguration(FileAPI.getResource("uuid.user", getClass()));
			defaultyaml.set("Username", p.getName());
			defaultyaml.set("IsNewPlayer", isNew);
			defaultyaml.set("IP", p.getAddress().getAddress().toString());
			defaultyaml.set("Port", p.getAddress().getPort());
			File userfile = new File("plugins/EssentialsGreen/users/" + p.getUniqueId().toString() + ".user");
			defaultyaml.save(userfile);
			return getUser(p.getName());
		}
		return null;
	}
	
	public User getUser(String name) {
		return getUser(Bukkit.getOfflinePlayer(name).getUniqueId());
	}
	
	public User getUser(UUID uuid) {
		OfflinePlayer op = Bukkit.getOfflinePlayer(uuid);
		return new User(op);
	}

	public boolean existUser(String name) {
		File F = new File("plugins/EssentialsGreen/users");
		File[] list = F.listFiles();
		for(int i = 0; i < list.length; i++) {
			YamlConfiguration Player = YamlConfiguration.loadConfiguration(list[i]);
			if(Player.getString("Username").equalsIgnoreCase(name)) {
				return true;
			}
		}
		return false;
	}

	public boolean existUser(UUID uuid) {
		return new File("plugins/EssentialsGreen/users/" + uuid.toString() + ".user").exists();
	}
}