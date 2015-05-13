package net.ccbluex.essentialsgreen.MainPackage;

import java.io.File;
import java.io.IOException;

import net.ccbluex.essentialsgreen.CommandFiles.ActionBar;
import net.ccbluex.essentialsgreen.CommandFiles.Ban;
import net.ccbluex.essentialsgreen.CommandFiles.EssentialsGreenCommand;
import net.ccbluex.essentialsgreen.CommandFiles.Gamemode;
import net.ccbluex.essentialsgreen.CommandFiles.Heal;
import net.ccbluex.essentialsgreen.CommandFiles.Kick;
import net.ccbluex.essentialsgreen.CommandFiles.SetSpawn;
import net.ccbluex.essentialsgreen.CommandFiles.Spawn;
import net.ccbluex.essentialsgreen.CommandFiles.Teleport;
import net.ccbluex.essentialsgreen.CommandFiles.Time;
import net.ccbluex.essentialsgreen.CommandFiles.Unban;
import net.ccbluex.essentialsgreen.CommandFiles.XP;
import net.ccbluex.essentialsgreen.CommandFiles.banlist;
import net.ccbluex.essentialsgreen.CommandFiles.broadcast;
import net.ccbluex.essentialsgreen.CommandFiles.fly;
import net.ccbluex.essentialsgreen.CommandFiles.give;
import net.ccbluex.essentialsgreen.CommandFiles.invsee;
import net.ccbluex.essentialsgreen.CommandFiles.kill;
import net.ccbluex.essentialsgreen.CommandFiles.msg;
import net.ccbluex.essentialsgreen.CommandFiles.nick;
import net.ccbluex.essentialsgreen.CommandFiles.say;
import net.ccbluex.essentialsgreen.CommandFiles.speed;
import net.ccbluex.essentialsgreen.ListenerFiles.ExplosionListener;
import net.ccbluex.essentialsgreen.ListenerFiles.LogListener;
import net.ccbluex.essentialsgreen.ListenerFiles.MainListener;
import net.ccbluex.essentialsgreen.ListenerFiles.Signs;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class main extends JavaPlugin {
	public static String prefix = "§2[EG]§e ";
	public File SpawnF;
	public YamlConfiguration SpawnYaml;
	
	@Override
	public void onEnable(){
		System.out.println("[EssentialsGreen] Load Apis Completed");
		//Commands
		getCommand("EG").setExecutor(new EssentialsGreenCommand(this));
		getCommand("EssentialsGreen").setExecutor(new EssentialsGreenCommand(this));
		getCommand("tp").setExecutor(new Teleport());
		getCommand("gm").setExecutor(new Gamemode());
		getCommand("Gamemode").setExecutor(new Gamemode());
		getCommand("SetSpawn").setExecutor(new SetSpawn(this));
		getCommand("Spawn").setExecutor(new Spawn(this));
		getCommand("actionbar").setExecutor(new ActionBar());
		getCommand("kick").setExecutor(new Kick(this));
		getCommand("ban").setExecutor(new Ban(this));
		getCommand("unban").setExecutor(new Unban(this));
		getCommand("banlist").setExecutor(new banlist());
		getCommand("give").setExecutor(new give());
		getCommand("msg").setExecutor(new msg());
		getCommand("time").setExecutor(new Time());
		getCommand("XP").setExecutor(new XP());
		getCommand("broadcast").setExecutor(new broadcast());
		getCommand("say").setExecutor(new say());
		getCommand("kill").setExecutor(new kill());
		getCommand("fly").setExecutor(new fly());
		getCommand("speed").setExecutor(new speed());
		getCommand("invsee").setExecutor(new invsee());
		getCommand("heal").setExecutor(new Heal());
		getCommand("nick").setExecutor(new nick());
		//Listeners
		Bukkit.getPluginManager().registerEvents(new MainListener(this), this);
		Bukkit.getPluginManager().registerEvents(new ExplosionListener(this), this);
		Bukkit.getPluginManager().registerEvents(new Signs(), this);
		Bukkit.getPluginManager().registerEvents(new LogListener(), this);
		System.out.println("[EssentialsGreen] Load Commands Completed");
		System.out.println("[EssentialsGreen] Load Listener Completed");
		if(!(Bukkit.getPluginManager().getPlugin("EssentialsGreen-Nick") ==  null)){
			System.out.println("[EssentialsGreen] EssentialsGreen-Nick Loaded!");
		}else System.out.println("[EssentialsGreen] EssentialsGreen-Nick not Loaded!");
		
		saveDefaultConfig();
		
		SpawnF = new File("plugins/EssentialsGreen/Spawn.yml");
		SpawnYaml = YamlConfiguration.loadConfiguration(SpawnF);
		try{
			SpawnYaml.save(SpawnF);
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}