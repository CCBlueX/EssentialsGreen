/**
 * 
 */
package net.ccbluex.essentialsgreen.managers;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;

import net.ccbluex.essentialsgreen.utils.Results;
import net.ccbluex.essentialsgreen.utils.Warp;

/**
 * @author Izuna Seikatsu
 *
 */
public class WarpManager {
	
	public Results removeWarp(String Name) {
		File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Name + ".yml");
		if(WarpFile.delete() == false)
			return Results.File_can_not_delete;
		return Results.Success;
	}
	
	public Collection<Warp> getWarps() {
		Collection<Warp> Warps = new ArrayList<Warp>();
		for(File file : new File("plugins/EssentialsGreen/Warp").listFiles()) {
			final String Warp = YamlConfiguration.loadConfiguration(file).getString("Name");
			Warp warp = new Warp() {
				
				@Override
				public Results setName(String Name) {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					WarpYaml.set("Name", Name);
					try{
						WarpYaml.save(WarpFile);
					}catch (IOException e) {
						e.printStackTrace();
						return  Results.File_can_not_save;
					}
					return Results.Success;
				}
				
				@SuppressWarnings("unused")
				@Override
				public Results setLocation(double x, double y, double z, Float yaw, Float pitch, String World) {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					if(Bukkit.getWorld(World) != null) {
						Location loc = new Location(Bukkit.getWorld(World), x, y, z, yaw, pitch);
						if(loc != null) {
							WarpYaml.set("Location.X", x);
							WarpYaml.set("Location.Y", y);
							WarpYaml.set("Location.Z", z);
							WarpYaml.set("Location.Yaw", yaw);
							WarpYaml.set("Location.Pitch", pitch);
							WarpYaml.set("Location.World", World);
							try{
								WarpYaml.save(WarpFile);
							}catch (IOException e) {
								e.printStackTrace();
								return  Results.File_can_not_save;
							}
						}else return Results.New_Location_ERROR;
					}else return Results.World_exist_not;
					return Results.Success;
				}
				
				@Override
				public Results setLocation(Location loc) {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					WarpYaml.set("Location.X", loc.getX());
					WarpYaml.set("Location.Y", loc.getY());
					WarpYaml.set("Location.Z", loc.getZ());
					WarpYaml.set("Location.Yaw", loc.getYaw());
					WarpYaml.set("Location.Pitch", loc.getPitch());
					WarpYaml.set("Location.World", loc.getWorld().getName());
					try{
						WarpYaml.save(WarpFile);
					}catch (IOException e) {
						e.printStackTrace();
						return  Results.File_can_not_save;
					}
					return Results.Success;
				}
				
				@Override
				public UUID getUUID() {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					return UUID.fromString(WarpYaml.getString("UUID"));
				}
				
				@Override
				public String getName() {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					return WarpYaml.getString("Name");
				}
				
				@Override
				public Location getLocation() {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration File = YamlConfiguration.loadConfiguration(WarpFile);
					World world = Bukkit.getWorld(File.getString("Location.World"));
					if(world != null) {
						Location loc = new Location(world, File.getDouble("Location.X"), File.getDouble("Location.Y"), File.getDouble("Location.Z"), new Float(File.getString("Location.Yaw")), new Float(File.getString("Location.Pitch")));
						return loc;
					}
					return null;
				}
			};
			Warps.add(warp);
		}
		return Warps;
	}
	
	public Warp getWarp(final String Warp) {
		if(new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml").exists()) {
			Warp warp = new Warp() {
				
				@Override
				public Results setName(String Name) {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					WarpYaml.set("Name", Name);
					try{
						WarpYaml.save(WarpFile);
					}catch (IOException e) {
						e.printStackTrace();
						return  Results.File_can_not_save;
					}
					return Results.Success;
				}
				
				@SuppressWarnings("unused")
				@Override
				public Results setLocation(double x, double y, double z, Float yaw, Float pitch, String World) {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					if(Bukkit.getWorld(World) != null) {
						Location loc = new Location(Bukkit.getWorld(World), x, y, z, yaw, pitch);
						if(loc != null) {
							WarpYaml.set("Location.X", x);
							WarpYaml.set("Location.Y", y);
							WarpYaml.set("Location.Z", z);
							WarpYaml.set("Location.Yaw", yaw);
							WarpYaml.set("Location.Pitch", pitch);
							WarpYaml.set("Location.World", World);
							try{
								WarpYaml.save(WarpFile);
							}catch (IOException e) {
								e.printStackTrace();
								return  Results.File_can_not_save;
							}
						}else return Results.New_Location_ERROR;
					}else return Results.World_exist_not;
					return Results.Success;
				}
				
				@Override
				public Results setLocation(Location loc) {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					WarpYaml.set("Location.X", loc.getX());
					WarpYaml.set("Location.Y", loc.getY());
					WarpYaml.set("Location.Z", loc.getZ());
					WarpYaml.set("Location.Yaw", loc.getYaw());
					WarpYaml.set("Location.Pitch", loc.getPitch());
					WarpYaml.set("Location.World", loc.getWorld().getName());
					try{
						WarpYaml.save(WarpFile);
					}catch (IOException e) {
						e.printStackTrace();
						return  Results.File_can_not_save;
					}
					return Results.Success;
				}
				
				@Override
				public UUID getUUID() {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					return UUID.fromString(WarpYaml.getString("UUID"));
				}
				
				@Override
				public String getName() {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
					return WarpYaml.getString("Name");
				}
				
				@Override
				public Location getLocation() {
					File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
					YamlConfiguration File = YamlConfiguration.loadConfiguration(WarpFile);
					World world = Bukkit.getWorld(File.getString("Location.World"));
					if(world != null) {
						Location loc = new Location(world, File.getDouble("Location.X"), File.getDouble("Location.Y"), File.getDouble("Location.Z"), new Float(File.getString("Location.Yaw")), new Float(File.getString("Location.Pitch")));
						return loc;
					}
					return null;
				}
			};
			return warp;
		}
		return null;
	}
	
	public Warp getWarp(UUID uuid) {
		for(File file : new File("plugins/EssentialsGreen/Warp").listFiles()) {
			YamlConfiguration warpyml = YamlConfiguration.loadConfiguration(file);
			if(UUID.fromString(YamlConfiguration.loadConfiguration(file).getString("")) == uuid) {
				final String Warp = warpyml.getName();
				Warp warp = new Warp() {
					
					@Override
					public Results setName(String Name) {
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
						YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
						WarpYaml.set("Name", Name);
						try{
							WarpYaml.save(WarpFile);
						}catch (IOException e) {
							e.printStackTrace();
							return  Results.File_can_not_save;
						}
						return Results.Success;
					}
					
					@SuppressWarnings("unused")
					@Override
					public Results setLocation(double x, double y, double z, Float yaw, Float pitch, String World) {
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
						YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
						if(Bukkit.getWorld(World) != null) {
							Location loc = new Location(Bukkit.getWorld(World), x, y, z, yaw, pitch);
							if(loc != null) {
								WarpYaml.set("Location.X", x);
								WarpYaml.set("Location.Y", y);
								WarpYaml.set("Location.Z", z);
								WarpYaml.set("Location.Yaw", yaw);
								WarpYaml.set("Location.Pitch", pitch);
								WarpYaml.set("Location.World", World);
								try{
									WarpYaml.save(WarpFile);
								}catch (IOException e) {
									e.printStackTrace();
									return  Results.File_can_not_save;
								}
							}else return Results.New_Location_ERROR;
						}else return Results.World_exist_not;
						return Results.Success;
					}
					
					@Override
					public Results setLocation(Location loc) {
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
						YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
						WarpYaml.set("Location.X", loc.getX());
						WarpYaml.set("Location.Y", loc.getY());
						WarpYaml.set("Location.Z", loc.getZ());
						WarpYaml.set("Location.Yaw", loc.getYaw());
						WarpYaml.set("Location.Pitch", loc.getPitch());
						WarpYaml.set("Location.World", loc.getWorld().getName());
						try{
							WarpYaml.save(WarpFile);
						}catch (IOException e) {
							e.printStackTrace();
							return  Results.File_can_not_save;
						}
						return Results.Success;
					}
					
					@Override
					public UUID getUUID() {
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
						YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
						return UUID.fromString(WarpYaml.getString("UUID"));
					}
					
					@Override
					public String getName() {
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
						YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
						return WarpYaml.getString("Name");
					}
					
					@Override
					public Location getLocation() {
						File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Warp + ".yml");
						YamlConfiguration File = YamlConfiguration.loadConfiguration(WarpFile);
						World world = Bukkit.getWorld(File.getString("Location.World"));
						if(world != null) {
							Location loc = new Location(world, File.getDouble("Location.X"), File.getDouble("Location.Y"), File.getDouble("Location.Z"), new Float(File.getString("Location.Yaw")), new Float(File.getString("Location.Pitch")));
							return loc;
						}
						return null;
					}
				};
				return warp;
			}
		}
		return null;
	}
	
	public boolean contains(String Name) {
		File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Name + ".yml");
		return WarpFile.exists();
	}
	
	public Results addWarp(String Name, double x, double y, double z, Float yaw, Float pitch, String World) {
		File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Name + ".yml");
		if(!WarpFile.exists()) {
			YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
			WarpYaml.set("Name", Name);
			WarpYaml.set("UUID", UUID.randomUUID().toString());
			WarpYaml.set("Location.X", x);
			WarpYaml.set("Location.Y", y);
			WarpYaml.set("Location.Z", z);
			WarpYaml.set("Location.Yaw", yaw);
			WarpYaml.set("Location.Pitch", pitch);
			WarpYaml.set("Location.World", World);
			try{
				WarpYaml.save(WarpFile);
			}catch (IOException e) {
				e.printStackTrace();
				return Results.File_can_not_save;
			}
			return Results.Success;
		}else return Results.File_exist;
	}
	
	public Results addWarp(String Name, Location loc) {
		File WarpFile = new File("plugins/EssentialsGreen/Warp/" + Name + ".yml");
		if(!WarpFile.exists()) {
			YamlConfiguration WarpYaml = YamlConfiguration.loadConfiguration(WarpFile);
			WarpYaml.set("Name", Name);
			WarpYaml.set("UUID", UUID.randomUUID().toString());
			WarpYaml.set("Location.X", loc.getX());
			WarpYaml.set("Location.Y", loc.getY());
			WarpYaml.set("Location.Z", loc.getZ());
			WarpYaml.set("Location.Yaw", loc.getYaw());
			WarpYaml.set("Location.Pitch", loc.getPitch());
			WarpYaml.set("Location.World", loc.getWorld().getName());
			try{
				WarpYaml.save(WarpFile);
			}catch (IOException e) {
				e.printStackTrace();
				return Results.File_can_not_save;
			}
			return Results.Success;
		}else return Results.File_exist;
	}
}