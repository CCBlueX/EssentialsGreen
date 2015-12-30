/**
 * 
 */
package net.ccbluex.essentialsgreen.Player;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.util.UUID;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.util.Ban;

/**
 * @author Izuna
 *
 */
public interface User {

	public Player getPlayer();
	public OfflinePlayer getOfflinePlayer();
	public int getPing() throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException, NoSuchMethodException;
	public UUID getUUID();
	public InetSocketAddress getAddress();
	public void setMute(boolean mute) throws IOException;
	public boolean isMute();
	public Ban getBan();
	public void UpdateUserFile() throws IOException;
	public String getGroupPrefix();
	public void setGroupPrefix(String prefix) throws IOException;
	public boolean isNewPlayer();
	public void setisNewPlayer(boolean isnewplayer) throws IOException;
}