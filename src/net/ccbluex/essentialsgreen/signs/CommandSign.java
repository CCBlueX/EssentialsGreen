/**
 * 
 */
package net.ccbluex.essentialsgreen.signs;

import org.bukkit.block.Sign;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.EssentialsGreen;
import net.ccbluex.essentialsgreen.utils.EventSign;

/**
 * @author Izuna Seikatsu
 *
 */
public class CommandSign extends EventSign {
	
	/**
	 * 
	 */
	public CommandSign() {
		super("CommandSign");
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#getTag()
	 */
	@Override
	public String getTag() {
		return "[Command]";
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#change(org.bukkit.block.Sign)
	 */
	@Override
	public Sign change(Player p, Sign sign) {
		if(p.hasPermission("EssentialsGreen.create.CommandSign")) {
			String[] command = sign.getLine(1).split(" ");
			if(!command[0].equalsIgnoreCase("op"))
				sign.setLine(0, "§1[Command]");
			else{
				sign.getBlock().breakNaturally();
				p.sendMessage(EssentialsGreen.PREFIX + "OP is not allowed!");
			}
		}
		return sign;
	}

	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#execute(org.bukkit.entity.Player, org.bukkit.block.Sign)
	 */
	@Override
	public void execute(Player p, Sign sign) {
		if(sign.getLine(0).equalsIgnoreCase("§1[Command]")) {
			p.performCommand(sign.getLine(1).replace("@p", p.getName()));
		}
	}
}