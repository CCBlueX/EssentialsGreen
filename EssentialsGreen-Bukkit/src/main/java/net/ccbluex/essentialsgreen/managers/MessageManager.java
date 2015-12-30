package net.ccbluex.essentialsgreen.managers;

import java.io.IOException;

public interface MessageManager {

	public String getMessage(String message);
	public void setMessage(String message, String Path) throws IOException;
	public void create();
	public void createifnotexist();
}