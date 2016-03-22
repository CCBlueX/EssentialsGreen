/**
 * 
 */
package net.ccbluex.essentialsgreen.commands;

import org.spongepowered.api.command.CommandException;
import org.spongepowered.api.command.CommandResult;
import org.spongepowered.api.command.CommandSource;
import org.spongepowered.api.command.args.CommandContext;
import org.spongepowered.api.command.spec.CommandExecutor;
import org.spongepowered.api.entity.living.player.Player;
import org.spongepowered.api.text.Texts;

/**
 * @author Izuna
 *
 */
public class heal implements CommandExecutor {

	@Override
	public CommandResult execute(CommandSource src, CommandContext args) throws CommandException {
		Player p = (Player)args.getOne("player").get();
		if(p.isOnline()){
			p.health().set(p.health().getMaxValue());
			p.sendMessage(Texts.of("You'd healed."));
			if(!p.equals(src)){
				src.sendMessage(Texts.of("You " + p.getName() + "healed."));
			}
		}
		return CommandResult.success();
	}
}