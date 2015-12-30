/**
 * 
 */
package net.ccbluex.essentialsgreen.Plugin;

/**
 * @author Izuna
 *
 */
public interface Plugin {

	public String getName();
	public double getVersion();
	
	public void onEnable();
	public void onDisable();
}