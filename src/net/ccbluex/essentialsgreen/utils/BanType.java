/**
 * 
 */
package net.ccbluex.essentialsgreen.utils;

/**
 * @author Izuna Seikatsu
 *
 */
public enum BanType {

	Permanent,Temp;
	
	public static BanType of(String bantype) {
		if(bantype.equalsIgnoreCase("perma"))
			return Permanent;
		else if(bantype.equalsIgnoreCase("temp"))
			return Temp;
		return null;
	}
}