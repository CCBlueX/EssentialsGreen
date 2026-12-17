/**
 * 
 */
package net.ccbluex.essentialsgreen.signs;

import org.bukkit.block.Sign;
import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.utils.EventSign;

/**
 * @author Izuna Seikatsu
 *
 */
public class ColorSign extends EventSign {
	
	/**
	 * 
	 */
	public ColorSign() {
		super("ColorSign");
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#getTag()
	 */
	@Override
	public String getTag() {
		return null;
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#change(org.bukkit.entity.Player, org.bukkit.block.Sign)
	 */
	@Override
	public Sign change(Player p, Sign sign) {
		sign.setLine(0, sign.getLine(0).replace('&', '§'));
		sign.setLine(1, sign.getLine(1).replace('&', '§'));
		sign.setLine(2, sign.getLine(2).replace('&', '§'));
		sign.setLine(3, sign.getLine(3).replace('&', '§'));
		return sign;
	}

	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#execute(org.bukkit.entity.Player, org.bukkit.block.Sign)
	 */
	@Override
	public void execute(Player p, Sign sign) { }
}