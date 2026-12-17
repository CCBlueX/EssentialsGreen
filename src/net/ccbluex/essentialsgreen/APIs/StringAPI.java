package net.ccbluex.essentialsgreen.APIs;

public class StringAPI {

	public static int getCount(String input, char c) {
	    int count = 0;
	    for(char act : input.toCharArray())
	        if(act == c)
	            count++;
	    return count;
	}
	
	public static String toCompleteString(String[] args, int start) {
		String text = "";
		for(int i = start; args.length > i; i++) {
			if(text != "") {
				text = text + " " + args[i];
			}else{
				text = args[i];
			}
		}
		return text;
	}
	
	public static boolean isLong(String string) {
	   boolean isNumber;
	   try{
	      Long.parseLong(string);
	      isNumber = true;
	   }catch(NumberFormatException e) {
	      isNumber = false;
	   }
	   return isNumber;
	}
	
	public static boolean isInteger(String string) {
		boolean isNumber;
		try{
			Integer.parseInt(string);
			isNumber = true;
		}catch(NumberFormatException e) {
			isNumber = false;
		}
		return isNumber;
	}

	public static boolean isDouble(String string) {
		boolean isNumber;
		try{
			Double.parseDouble(string);
			isNumber = true;
		}catch(NumberFormatException e) {
			isNumber = false;
		}
		return isNumber;
	}
}