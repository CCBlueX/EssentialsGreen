package net.ccbluex.essentialsgreen.managers;

import java.io.IOException;

import net.ccbluex.essentialsgreen.util.Message;

public interface MessageManager {

	public Message getMessage(String message);
	public void setMessage(String message, String Path) throws IOException;
	public void reload();
	public void save() throws IOException;
	public void create();
	public void createifnotexist();
	public void load();
}