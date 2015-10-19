package net.ccbluex.essentialsgreen.managers;

import java.io.IOException;
import java.util.UUID;

import org.bukkit.entity.Player;

import net.ccbluex.essentialsgreen.Player.User;

public interface UserManager {
	public User getUser(Player p);
	public User getUser(UUID uuid);
	public User createUser(Player p, boolean isNew) throws IOException;
	public User getUser(String name);
	public boolean existUser(Player p);
	public boolean existUser(String name);
	public boolean existUser(UUID uuid);
}