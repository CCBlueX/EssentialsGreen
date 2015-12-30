/**
 * 
 */
package net.ccbluex.essentialsgreen.managers;

import java.io.IOException;

/**
 * @author Izuna
 *
 */
public interface EssentialsGreenManager {
	public String getName();
	public String getVersion();
	public UserManager getUserManager();
	public WarpManager getWarpManager();
	public void ReloadGroupPrefix() throws IOException;
	public MessageManager getMessageManager();
	public FileManager getFileManager();
	public ChatManager getChatManager();
}