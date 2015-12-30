/**
 * 
 */
package net.ccbluex.essentialsgreen;

import java.util.logging.Logger;

import net.ccbluex.essentialsgreen.Commands.COMMAND_Broadcast;
import net.ccbluex.essentialsgreen.Commands.COMMAND_msg;
import net.ccbluex.essentialsgreen.Listeners.MainListeners;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;

/**
 * @author Izuna
 *
 */
public class EssentialsGreen extends Plugin {

	public static EssentialsGreen maintance;
	Logger log;
	
	@Override
	public void onLoad() {
		maintance = this;
		//Register Logger
		log = getLogger();
		//loading message
		log.info("[EssentialsGreen] The plugin is in the loading process...");
		//Setup messages.
		EGAPI.getAPI().getMessageManager().setup();
		//loading finish message
		log.info("[EssentialsGreen] The plugin loading process is finish!");
	}
	
	@Override
	public void onEnable() {
		//isInEnabling.
		log.info("[EssentialsGreen] The plugin enabling process is in running...");
		//Register Commands
		ProxyServer.getInstance().getPluginManager().registerCommand(this, new COMMAND_Broadcast("bcbroadcast"));
		ProxyServer.getInstance().getPluginManager().registerCommand(this, new COMMAND_msg("bcmsg"));
		//Register Listeners
		ProxyServer.getInstance().getPluginManager().registerListener(this, new MainListeners());
		//Enabled.
		log.info("[EssentialsGreen] The plugin enabling process is finish!");
	}
	
	@Override
	public void onDisable() {
		//Is in disable
		log.info("[EssentialsGreen] The plugin disabling process is in running...");
		//Unregister Commands
		ProxyServer.getInstance().getPluginManager().unregisterCommand(new COMMAND_Broadcast("bcbroadcast"));
		ProxyServer.getInstance().getPluginManager().unregisterCommand(new COMMAND_msg("bcmsg"));
		//Unregister Listeners
		
		//Disable
		log.info("[EssentialsGreen] The plugin disable process is finish!");
	}
}