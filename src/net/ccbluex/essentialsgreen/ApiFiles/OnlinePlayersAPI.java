package net.ccbluex.essentialsgreen.ApiFiles;

import java.util.ArrayList;

import org.bukkit.Bukkit;

import net.ccbluex.essentialsgreen.MainPackage.EssentialsGreen;

public class OnlinePlayersAPI {
	public static ArrayList<String> getAllOnlinePlayers(){
		ArrayList<String> Players = new EssentialsGreen().OnlinePlayers;
		return Players;
	}
	
	public static boolean IfPlayerOnline(String Name){
		if(!(Bukkit.getPlayer(Name) == null)){
			return true;
		}else return false;
	}
}