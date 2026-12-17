/**
 * 
 */
package net.ccbluex.essentialsgreen.utils;

import org.bukkit.block.Sign;
import org.bukkit.entity.Player;

/**
 * @author Izuna Seikatsu
 *
 */
public abstract class EventSign {
	
	private String name;
	
	/**
	 * @param name
	 */
	public EventSign(String name) {
		this.name = name;
	}
	
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * @return
	 */
	public abstract String getTag();
	
	/**
	 * @param sign
	 */
	public abstract Sign change(Player p, Sign sign);
	
	/**
	 * @param p
	 * @param lines
	 */
	public abstract void execute(Player p, Sign sign);
}