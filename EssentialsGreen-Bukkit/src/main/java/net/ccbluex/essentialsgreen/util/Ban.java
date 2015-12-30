/**
 * 
 */
package net.ccbluex.essentialsgreen.util;

import java.io.IOException;
import java.util.Date;

/**
 * @author Izuna
 *
 */
public interface Ban {

	public void setBan(boolean ban, String reason, String author, Date date) throws IOException;
	public void setTempBan(boolean ban, String reason, String author, Date date, int years, int months, int days, int minutes, int seconds);
	public void setReason(String reason) throws IOException;
	public void setDate(Date date) throws IOException;
	public void setAuthor(String user) throws IOException;
	public void setType(BanType type) throws IOException;
	public String getReason();
	public String getDate();
	public String getAuthor();
	public BanType getType();
	public boolean isBanned();
	public String getBanScreen();
}