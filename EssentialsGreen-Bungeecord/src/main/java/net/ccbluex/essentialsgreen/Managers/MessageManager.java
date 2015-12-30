/**
 * 
 */
package net.ccbluex.essentialsgreen.Managers;

import net.ccbluex.essentialsgreen.util.Languages;

/**
 * @author Izuna
 *
 */
public interface MessageManager {
	public String getMessage(String messages, Languages lang);
	public void setMessage(String string, String message, Languages lang);
	public void setup();
	public String translateetextcodes(String string, Languages lang);
}