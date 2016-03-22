/**
 * 
 */
package net.ccbluex.essentialsgreen;

import java.util.logging.Logger;

import org.spongepowered.api.Sponge;
import org.spongepowered.api.command.args.GenericArguments;
import org.spongepowered.api.command.spec.CommandSpec;
import org.spongepowered.api.event.Listener;
import org.spongepowered.api.event.game.state.GameStartingServerEvent;
import org.spongepowered.api.event.game.state.GameStoppedServerEvent;
import org.spongepowered.api.plugin.Plugin;
import org.spongepowered.api.text.Texts;

import com.google.inject.Inject;

import net.ccbluex.essentialsgreen.commands.heal;

/**
 * @author Izuna
 *
 */
@Plugin(id = "EG", name = "EssentialsGreen", version = "1.0")
public class EssentialsGreen {
	
	private Logger logger;

	@Listener
	public void onEnable(GameStartingServerEvent e){
		logger.info("[EssentialsGreen] The plugin is in loading...");
		
		CommandSpec heal = CommandSpec.builder()
				.description(Texts.of("This Command heal you."))
				.permission("EssentialsGreen.heal")
				.arguments(GenericArguments.optional(GenericArguments.playerOrSource(Texts.of("player"))))
				.executor(new heal())
				.build();
		
		Sponge.getCommandDispatcher().register(this, heal, "heal");
		logger.info("[EssentialsGreen] The plugin is load.");
	}
	
	@Listener
	public void onDisable(GameStoppedServerEvent e){
		
	}
	
	@Inject
	public void setLogger(Logger logger) {
		this.logger = logger;
	}
	
	public Logger getLogger() {
		return logger;
	}
}