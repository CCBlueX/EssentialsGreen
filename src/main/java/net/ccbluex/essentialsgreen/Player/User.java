/**
 * 
 */
package net.ccbluex.essentialsgreen.Player;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.UUID;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.Annotation.Working;
import net.ccbluex.essentialsgreen.util.Ban;

/**
 * @author Izuna Seikatsu
 *
 */
public interface User {

	public Player getPlayer();
	public OfflinePlayer getOfflinePlayer();
	public UUID getUUID();
	public InetSocketAddress getAddress();
	public void setMute(boolean mute) throws IOException;
	public boolean isMute();
	public Ban getBan();
	@Working
	public void setTempBan(boolean ban, String reason, String author);
	public void UpdateUserFile() throws IOException;
}