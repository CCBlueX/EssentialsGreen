/**
 * 
 */
package net.ccbluex.essentialsgreen.util;

/**
 * @author Izuna Seikatsu
 *
 */
public enum BanType {

	Perma,Temp;
	
	public static BanType of(String bantype){
		if(bantype.equalsIgnoreCase("perma")){
			return Perma;
		}else if(bantype.equalsIgnoreCase("temp")){
			return Temp;
		}
		return null;
	}
}