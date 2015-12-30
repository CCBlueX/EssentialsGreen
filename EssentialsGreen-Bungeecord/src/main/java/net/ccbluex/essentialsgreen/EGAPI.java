/**
 * 
 */
package net.ccbluex.essentialsgreen;

import java.util.HashMap;

import net.ccbluex.essentialsgreen.Managers.EssentialsGreenManager;
import net.ccbluex.essentialsgreen.Managers.MessageManager;
import net.ccbluex.essentialsgreen.util.Languages;
import net.md_5.bungee.api.ChatColor;

/**
 * @author Izuna
 *
 */
public class EGAPI {

	public static EssentialsGreenManager getAPI(){
		EssentialsGreenManager api = new EssentialsGreenManager() {
			
			public MessageManager getMessageManager() {
				MessageManager messagemanager = new MessageManager() {
					
					HashMap<String, HashMap<Languages, String>> messages = new HashMap<String, HashMap<Languages,String>>();
					
					public void setup() {
						/* List of the Messages:
						 * - NoPermissions
						 * - YouMustbeaPlayer
						 * - Prefix
						 * - Error
						*/
						/* Prefix */
						setMessage("§7§l[§r§eE§2G§7§l]§r§3", "Prefix", Languages.Unknow);
						/* Error */
						setMessage("§4§l[Error]§r§7", "Error", Languages.English);
						setMessage("§4§l[Fehler]§r§7", "Error", Languages.German);
						/* NoPermissions */
						setMessage("$prefix$ $error$ You have no Permissions for this.", "NoPermissions", Languages.English);
						setMessage("$prefix$ $error$ Du hast keine Permissions für das hier.", "NoPermissions", Languages.German);
						/* Youmustplayer */
						setMessage("$prefix$ $error$ You must be a Player..", "YouMustbeaPlayer", Languages.English);
						setMessage("$prefix$ $error$ Du must ein Spieler sein.", "YouMustbeaPlayer", Languages.German);
					}
					
					public void setMessage(String string, String message, Languages lang) {
						HashMap<Languages, String> msg;
						msg = messages.get(messages);
						if(msg == null) msg = new HashMap<Languages, String>();
						msg.put(lang, string);
					}

					public String getMessage(String message, Languages lang) {
						String mess = messages.get(message).get(lang);
						mess = translateetextcodes(mess, lang);
						return mess;
					}

					public String translateetextcodes(String string, Languages lang){
						string.replace("$prefix$", getMessage("Prefix", Languages.Unknow));
						string.replace("$error$", getMessage("Error", lang));
						string = ChatColor.translateAlternateColorCodes('&', string);
						return string;
					}
				};
				return messagemanager;
			}
		};
		return api;
	}
}