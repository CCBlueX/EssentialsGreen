/**
 * 
 */
package net.ccbluex.essentialsgreen;

import java.util.logging.Logger;

import org.spongepowered.api.event.Listener;
import org.spongepowered.api.event.game.state.GameStartedServerEvent;
import org.spongepowered.api.event.game.state.GameStartingServerEvent;
import org.spongepowered.api.event.game.state.GameStoppedServerEvent;
import org.spongepowered.api.event.game.state.GameStoppingServerEvent;
import org.spongepowered.api.plugin.Plugin;

import com.google.inject.Inject;

/**
 * @author Izuna
 *
 */
@Plugin(id = "EG", name = "EssentialsGreen", version = "1.0")
public class EssentialsGreen {
	
	@Inject
	private Logger logger;

	@Listener
	public void onLoad(GameStartingServerEvent e){
		
	}
	
	@Listener
	public void onEnable(GameStartedServerEvent e){
		
	}
	
	@Listener
	public void onDisLoad(GameStoppingServerEvent e){
		
	}
	
	@Listener
	public void onDisable(GameStoppedServerEvent e){
		
	}
	
	public void setLogger(Logger logger) {
		this.logger = logger;
	}
	
	public Logger getLogger() {
		return logger;
	}
}