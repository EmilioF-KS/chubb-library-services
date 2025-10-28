/*
 * Created on Aug 3, 2007
 */
package ei.core.util;

import java.util.Calendar;

public class DgrGin {
	
	private Calendar cal;
	private static DgrGin instance = new DgrGin();
	
	public static void main(String[] args) {
		
		for(int i = 0;i<100;i++){
			String aGin = DgrGin.newGIN();
			System.out.println(aGin);
		}
	}

	public DgrGin() {
		super();
		cal = Calendar.getInstance();
	}
	
	private synchronized String generateGIN() {
		
		int aNumber = cal.get(Calendar.MILLISECOND);
		String time36 = Long.toString(aNumber,36).toUpperCase();
		
		StringBuffer sb = new StringBuffer();		
		sb.append(time36.charAt(time36.length()-1));
	// char 2,3: 2 digit year
		int year = cal.get(Calendar.YEAR);
		String yearStr = String.valueOf(year);
		sb.append(yearStr.substring(2));
		
	// char 4,5,6: 3 digit day
		int day = cal.get(Calendar.DAY_OF_YEAR);
		//System.out.println("Day of year:"+day);
		String dayStr = String.valueOf(day);
		if (dayStr.length() == 1) dayStr = "00" + dayStr;
		if (dayStr.length() == 2) dayStr = "0" + dayStr;
		sb.append(String.valueOf(dayStr));  
		 
	// char 7,8,9,10,11: 5 digit seconds in the day
		int hour  = cal.get(Calendar.HOUR_OF_DAY);
		int minute  = cal.get(Calendar.MINUTE);
		int sec = cal.get(Calendar.SECOND);
		int daySec = hour*3600 + minute*60 + sec;
		
		String daySecStr = String.valueOf(daySec);
		if (daySecStr.length() == 1) daySecStr = "0000" + daySecStr;
		if (daySecStr.length() == 2) daySecStr = "000" + daySecStr;
		if (daySecStr.length() == 3) daySecStr = "00" + daySecStr;
		if (daySecStr.length() == 4) daySecStr = "0" + daySecStr;
		sb.append(daySecStr);          
	
	// char 12: 1st byte from base 36 number
		if(time36.length() != 2)
			sb.append('0');
		else
			sb.append(time36.charAt(0));
		
		return sb.toString();	
	}
	/*
	private Calendar getCalendar(){
		cal.add(Calendar.MILLISECOND,3);
		return cal;
	}
	*/
	public static DgrGin getInstance() {
		return instance;
	}
	
	public synchronized String getNewGIN() {
		return (generateGIN());
	}
	
	public static String newGIN() {
		return getInstance().getNewGIN();
	} 

}
