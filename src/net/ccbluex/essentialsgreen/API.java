/**
 * 
 */
package net.ccbluex.essentialsgreen;

import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.managers.*;
import net.ccbluex.essentialsgreen.utils.User;

/**
 * @author Izuna Seikatsu
 *
 */
public class API {

	public static API getAPI() {
		return new API();
	}
	
	public String getName() {
		return EssentialsGreen.INSTANCE.getDescription().getName();
	}
	
	public String getVersion() {
		return EssentialsGreen.INSTANCE.getDescription().getVersion();
	}
	
	public void reloadPrefix() throws IOException {
		for(Player p : Bukkit.getOnlinePlayers()) {
			User user = getUserManager().getUser(p.getUniqueId());
			try{
				Class.forName("ru.tehkode.permissions.bukkit.PermissionsEx");
			    user.setPrefix(ru.tehkode.permissions.bukkit.PermissionsEx.getUser(p).getPrefix());
			}catch(ClassNotFoundException e) {
				user.setPrefix("");
			}
		}
	}
	
	public WarpManager getWarpManager() {
		return new WarpManager();
	}
	
	public UserManager getUserManager() {
		return new UserManager();
	}
	
	public ChatManager getChatManager() {
		return new ChatManager();
	}
	
	public MessageManager getMessageManager() {
		return new MessageManager();
	}
}