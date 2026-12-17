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
public class WarpSign extends EventSign {
	
	/**
	 * 
	 */
	public WarpSign() {
		super("WarpSign");
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#getTag()
	 */
	@Override
	public String getTag() {
		return "[Warp]";
	}
	
	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#change(org.bukkit.entity.Player, org.bukkit.block.Sign)
	 */
	@Override
	public Sign change(Player p, Sign sign) {
		if(p.hasPermission("EssentialsGreen.create.WarpSign")) {
			sign.setLine(0, "§1[Warp]");
			if(sign.getLine(1) == null)
				sign.setLine(1, "<Warp>");
		}
		return sign;
	}

	/* (non-Javadoc)
	 * @see net.ccbluex.essentialsgreen.util.EventSign#execute(org.bukkit.entity.Player, org.bukkit.block.Sign)
	 */
	@Override
	public void execute(Player p, Sign sign) {
		if(sign.getLine(0).equalsIgnoreCase("§1[Warp]")) {
			if(!sign.getLine(1).equalsIgnoreCase("<Warp>")) {
				p.performCommand("warp " + sign.getLine(1));
			}
		}
	}
}