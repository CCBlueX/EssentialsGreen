package net.ccbluex.essentialsgreen.APIs;

import java.util.ArrayList;
import java.util.Collection;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class BukkitAPI {

	public static Collection<String> getPlugins(){
		Collection<String> Plugins = new ArrayList<String>();
		for(Plugin p : Bukkit.getPluginManager().getPlugins()){
			Plugins.add(p.getName());
		}
		return Plugins;
	}
}