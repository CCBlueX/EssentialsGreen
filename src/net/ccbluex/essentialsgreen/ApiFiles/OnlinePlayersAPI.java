package net.ccbluex.essentialsgreen.ApiFiles;

import java.util.ArrayList;

import net.ccbluex.essentialsgreen.MainPackage.EssentialsGreen;

public class OnlinePlayersAPI {
	public static ArrayList<String> getAllOnlinePlayers(){
		ArrayList<String> Players = new EssentialsGreen().OnlinePlayers;
		return Players;
	}
}
