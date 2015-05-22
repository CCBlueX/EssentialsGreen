package net.ccbluex.essentialsgreen.MainPackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import net.ccbluex.essentialsgreen.CommandFiles.ActionBar;
import net.ccbluex.essentialsgreen.CommandFiles.Ban;
import net.ccbluex.essentialsgreen.CommandFiles.Gamemode;
import net.ccbluex.essentialsgreen.CommandFiles.Heal;
import net.ccbluex.essentialsgreen.CommandFiles.Info;
import net.ccbluex.essentialsgreen.CommandFiles.Kick;
import net.ccbluex.essentialsgreen.CommandFiles.SetSpawn;
import net.ccbluex.essentialsgreen.CommandFiles.Spawn;
import net.ccbluex.essentialsgreen.CommandFiles.Teleport;
import net.ccbluex.essentialsgreen.CommandFiles.Time;
import net.ccbluex.essentialsgreen.CommandFiles.Unban;
import net.ccbluex.essentialsgreen.CommandFiles.XP;
import net.ccbluex.essentialsgreen.CommandFiles.banlist;
import net.ccbluex.essentialsgreen.CommandFiles.broadcast;
import net.ccbluex.essentialsgreen.CommandFiles.clear;
import net.ccbluex.essentialsgreen.CommandFiles.fly;
import net.ccbluex.essentialsgreen.CommandFiles.give;
import net.ccbluex.essentialsgreen.CommandFiles.invsee;
import net.ccbluex.essentialsgreen.CommandFiles.kill;
import net.ccbluex.essentialsgreen.CommandFiles.list;
import net.ccbluex.essentialsgreen.CommandFiles.msg;
import net.ccbluex.essentialsgreen.CommandFiles.nick;
import net.ccbluex.essentialsgreen.CommandFiles.say;
import net.ccbluex.essentialsgreen.CommandFiles.seed;
import net.ccbluex.essentialsgreen.CommandFiles.setworldspawn;
import net.ccbluex.essentialsgreen.CommandFiles.speed;
import net.ccbluex.essentialsgreen.ListenerFiles.ExplosionListener;
import net.ccbluex.essentialsgreen.ListenerFiles.LogListener;
import net.ccbluex.essentialsgreen.ListenerFiles.MainListener;
import net.ccbluex.essentialsgreen.ListenerFiles.Signs;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class EssentialsGreen extends JavaPlugin implements CommandExecutor {

	public static ArrayList<String> OnlinePlayers = new ArrayList<String>();
	public static String prefix = "§2[EG]§e ";
	public File SpawnF;
	public YamlConfiguration SpawnYaml;

	@Override
	public void onEnable(){
		//Register Commands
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
		getCommand("nick").setExecutor(new nick(this));
		getCommand("setworldspawn").setExecutor(new setworldspawn());
		getCommand("seed").setExecutor(new seed());
		getCommand("clear").setExecutor(new clear());
		getCommand("Info").setExecutor(new Info());
		getCommand("list").setExecutor(new list());
		//Register Listeners
		Bukkit.getPluginManager().registerEvents(new MainListener(this), this);
		Bukkit.getPluginManager().registerEvents(new ExplosionListener(this), this);
		Bukkit.getPluginManager().registerEvents(new Signs(), this);
		Bukkit.getPluginManager().registerEvents(new LogListener(), this);
		//CopyDefaultConfig
		saveDefaultConfig();
		//Spawn Config File
		SpawnF = new File("plugins/EssentialsGreen/Spawn.yml");
		SpawnYaml = YamlConfiguration.loadConfiguration(SpawnF);
		try{SpawnYaml.save(SpawnF);}catch (IOException e){e.printStackTrace();}
		System.out.println("[EssentialsGreen] Load Completed");
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String Label, String[] args) {
		if(cmd.getName().equalsIgnoreCase("eg") | cmd.getName().equalsIgnoreCase("EssentialsGreen")){
			if(args.length == 0){
				sender.sendMessage(prefix + "By Izuna Seikatsu | [Izuna]\n§3"
						+ "/eg info\n"
						+ "/eg reload\n");
			}else{
				if(args[0].equalsIgnoreCase("info")){
					sender.sendMessage(prefix + "§a\n"
							+ "Name: " + getDescription().getName() + "\n"
							+ "Version: " + getDescription().getVersion() + "\n"
							+ "Authors: " + getDescription().getAuthors());
				}else if(args[0].equalsIgnoreCase("reload")){
					if(sender.hasPermission("EssentialsGreen.reload")){
						reloadConfig();
						sender.sendMessage(prefix + "Config Reload completed");
					}
				}
			}
		}
		return true;
	}
}