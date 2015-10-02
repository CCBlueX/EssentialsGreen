/**
 * 
 */
package net.ccbluex.essentialsgreen.managers;

/**
 * @author Izuna Seikatsu
 *
 */
public interface EssentialsGreenManager {
	public String getName();
	public String getVersion();
	public WarpManager getWarpManager();
	public void ReloadGroupPrefix();
	public UpdateManager getUpdateManager();
	public MessageManager getMessageManager();
	public ChunkLoaderManager getChunkLoaderManager();
	public FileManager getFileManager();
}