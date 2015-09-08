package net.ccbluex.essentialsgreen.managers;

import net.ccbluex.essentialsgreen.util.Results;

public interface UpdateManager {

	public boolean checkUpdate();
	public Results downloadUpdate(String OUTPATH, boolean reload);
	public String getFile();
}