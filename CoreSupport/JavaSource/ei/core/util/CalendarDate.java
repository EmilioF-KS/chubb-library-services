package ei.core.util;
/*
 * File CalendarDate.java
 * Created on Jul 11, 2004
 *
 */

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.text.SimpleDateFormat;

/**
 * CalendarDate is a subclass of Date and represents Dates without hours, minutes, or seconds
 * 
 * This class returns CalendarDate objects for:
 * 	a.  YYYY-MM-DD date strings
 *  b.  today()
 *  c.  date(y, m, d) (where m is zero-indexed as in all Java Date code)
 *  
 * The code avoids expensive conversions by retaining a HashMap of dates keyed on the string values.
 * The same CalendarDate object is always returned for an identical date string
 * 
 * By suppressing the setters, the dates are made immutable to prevent an inadvertant 
 * modification of a Date instance causing side effects on object users.
 * 
 * @author Gary Gershon
 *
 */
public class CalendarDate 
extends Date {
	
	private static final long serialVersionUID = -2722898890917237202L;
	private static HashMap <String, CalendarDate> dateStringMap = new HashMap<String, CalendarDate>(1000);
	// Timezone default is null for local time zone. Otherwise a standard time zone value , e.g. "UTC"
	private static String timeZone;
	private static CalendarDate today;
//	private static CalendarDate tomorrow;
	
	private String dateString;

	/**
	 * Constructor from an YYYY-MM-DD date string and a matching Date instance
	 */
	protected CalendarDate(String dateString, Date date) {
		super(date.getTime());
		this.dateString = dateString;
	}
	
	/**
	 * Return calendar in appropriate time zone.  Default is local timezone.
	 * @return Calendar
	 */
	public static Calendar getNewCalendar() {
		return timeZone == null ? 
			Calendar.getInstance() :
			new GregorianCalendar(TimeZone.getTimeZone(timeZone));
	}

	/**
	 * This method will answer a new CalendarDate for today's date.
	 * @return CalendarDate
	 */
	public static CalendarDate forToday() {
		if (today != null) {
			long lastMidnightTime = today.getTime();
			long timeNow = System.currentTimeMillis();
			// See if we're within 24 hours of the today object's midnight time
			// 86400000 = 24*60*60*1000 = 24 hours in milliseconds
			// Check if clock was set backwards on system too.
			if ((timeNow >= lastMidnightTime)
			 && (timeNow < (lastMidnightTime + 86400000L)))			
				return today;
		}
		return today = forDate(getNewCalendar());
	}
	/**
	 * This method will answer the string representation of CalendarDate for today's date.
	 * @return CalendarDate
	 */
	public static String forTodayAsString() {
		return CalendarDate.forToday().toDateString();
	}	
	/**
	 * Answer a CalendarDate given a YYYY-MM-DD Date String
	 * @param dateString
	 * @return CalendarDate
	 */
	public static CalendarDate forDate(String dateString)
		throws InvalidDateException {
		CalendarDate result = dateStringMap.get(dateString);
		if (result != null)
			return result;
		result = new CalendarDate(dateString, parseDate(dateString));
		dateStringMap.put(dateString, result);
		return result;
	}
	/*
	 * amv 03.21.07 
	 * Answer a CalendarDate given a YYYYMMDD Date String
	 * @param dateString
	 * @return CalendarDate 
	 */
	public static CalendarDate forYYYYMMDD(String dateString) throws InvalidDateException {
		if (dateString == null)
			return null;
		String yearStr = String.valueOf(dateString.substring(0,4));
		String monthStr = String.valueOf(dateString.substring(4,6));
		String dayStr = String.valueOf(dateString.substring(6,8));
		return forDate(yearStr + "-" + monthStr + "-" + dayStr);
	}
	/*
	 * amv 11.26.08 
	 * Answer a CalendarDate given a DB2 MM/DD/YYYY Date String
	 * @param dateString
	 * @return CalendarDate 
	 */
	public static CalendarDate forDB2Date(String dateString) throws InvalidDateException {
		if (dateString == null)
			return null;
		
		String monthStr = String.valueOf(dateString.substring(0,2));
		String dayStr = String.valueOf(dateString.substring(3,5));
		String yearStr = String.valueOf(dateString.substring(6,10));
		return forDate(yearStr + "-" + monthStr + "-" + dayStr);
	}

	/*
	 * amv 07.20.09 
	 * Answer a CalendarDate from a String representing a date in the format MMCCYY
	 * @param dateString
	 * @return CalendarDate 
	 */
	public static CalendarDate forMMYYYY(String dateString) throws InvalidDateException {
		if (dateString == null)
			return null;
		String monthStr = String.valueOf(dateString.substring(0,2));
		String yearStr = String.valueOf(dateString.substring(2,6));
		int year = Integer.parseInt(yearStr);
		int month = Integer.parseInt(monthStr);
		Calendar cal = getNewCalendar();
		cal.clear();
		cal.set(year,month-1,1);
		int days = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
		return forYYYYMMDD(yearStr + monthStr + String.valueOf(days));
	}

	/*
	 * amv 08.03.09 
	 * Answer a CalendarDate one month prior to the given date.  If the given day of the month exceeds the
	 * maximum for the following month, respond with the last day of the new month
	 * i.e. given 06152009 reply with 05152009
	 * 		given 09302009 reply with 08302009
	 * 		given 10312009 reply with 09302009
	 * 		given 01312010 reply with 12312009
	 * @param dateString
	 * @return CalendarDate 
	 */
	public static CalendarDate forPreviousMonth(Date aDate) throws InvalidDateException {
		if (aDate == null)
			return null;
		String dateString = asYYYYMMDDWithSeparator(aDate, "-");
		Calendar cal = getCalendar(dateString);
		cal.add(Calendar.MONTH, -1);
		return forDate(cal);
	}
	
	public static CalendarDate forOneDayAfter(Date date)throws InvalidDateException {
		if (date == null)
			return null;
		String dateString = asYYYYMMDDWithSeparator(date, "-");
		Calendar cal = getCalendar(dateString);
		cal.add(Calendar.DAY_OF_MONTH, +1);
		return forDate(cal);
	}
	
	/**
	 * Answer a CalendarDate given a Date instance
	 * @param date Date
	 * @return CalendarDate
	 */
	public static CalendarDate forDate(Date date) {
		Calendar calendar = getNewCalendar();
		calendar.setTime(date);
		return forDate(calendar);
	}
	/**
	 * Answer a String in the format yyyymmdd given a Date instance
	 * @param date Date
	 * @return String
	 */
	public static String asYYYYMMDD(Date date){
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		String dateString = formatter.format(date);
		return dateString;
	}
	
	/**
	 * Answer a String in the format yyyy-mm-dd given a Date instance and the
	 * desired separator.  If no separator is provided, use a dash
	 * @param date Date
	 * @return String
	 */
	public static String asYYYYMMDDWithSeparator(Date date, String separator){
		if (separator == null)
			separator = "-";
		String format = "yyyy" + separator + "MM" + separator + "dd";
		SimpleDateFormat formatter = new SimpleDateFormat(format);
		String dateString = formatter.format(date);
		return dateString;
	}
	/**
	 * Answer a CalendarDate given a Calendar instance
	 * @param calendar Calendar
	 * @return CalendarDate
	 */
	public static CalendarDate forDate(Calendar calendar) {
		calendar.clear(Calendar.MILLISECOND);
		calendar.clear(Calendar.MINUTE);
		calendar.clear(Calendar.HOUR);
		calendar.clear(Calendar.SECOND);
		calendar.clear(Calendar.HOUR_OF_DAY);
		String dateString = dateString(calendar);
		CalendarDate result = dateStringMap.get(dateString);
		if (result == null) {
			result = new CalendarDate(dateString, calendar.getTime());
			dateStringMap.put(dateString, result);
		}
		return result;
	}

	/**
	 * This method will answer a CalendarDate for the specified date
	 * Note that month is zero-index based!
	 * @param year
	 * @param monthIndex
	 * @param day
	 * @return CalendarDate
	 */
	public static CalendarDate forDate(
		int year,
		int monthIndex,
		int day) {
		String dateString = dateString(year, monthIndex, day);
		CalendarDate result = dateStringMap.get(dateString);
		if (result == null) {
			Calendar calendar = getNewCalendar();
			calendar.clear();
			calendar.set(year, monthIndex, day);
			result = new CalendarDate(dateString, calendar.getTime());
			dateStringMap.put(dateString, result);
		}
		return result;
	}
	
	/**
	 * This method will answer a CalendarDate for the specified Julian date
	 * @param year int
	 * @param dayOfYear int
	 * @return CalendarDate
	 */
	public static CalendarDate forJulianDate(
		int year,
		int dayOfYear) {
		Calendar calendar = getNewCalendar();
		calendar.clear();
		calendar.set(Calendar.YEAR, year);
		calendar.set(Calendar.DAY_OF_YEAR, dayOfYear);
		return forDate(calendar);
	}

	/**
	 * This method will answer a CalendarDate for the specified Julian date
	 * @param julianDate in 7 digit int form YYYYDDD
	 * @return CalendarDate
	 */
	public static CalendarDate forJulianDate(
		int julianDate) {
		return forJulianDate(julianDate / 1000, julianDate % 1000);
	}

	/**
	 * This method will answer a CalendarDate for the specified Julian date
	 * @param julianDate in 7 digit String form YYYYDDD
	 * @return CalendarDate
	 */
	public static CalendarDate forJulianDate(
		String julianDateString)
		throws InvalidDateException {
		int julianDate = 0;
		try {
			julianDate = Integer.parseInt(julianDateString);	
		} catch (NumberFormatException nfe) {
			throw new InvalidDateException(
				"[" + nfe.getMessage() + "] is not an integer");
		}
		return forJulianDate(julianDate);
	}

	/**
	 * Answer the original date string - No conversion is required.
	 * @return String
	 */
	public String toDateString() {
		return dateString;
	}
	
	/**
	 * Answer the date as a string representation 
	 * Currently same as toDateString() - but could be changed
	 * to be the long format used by Date toString()
	 * @return String
	 */
	public String toString() {
		return toDateString();
	}
	
	/**
	 * Answer the time zone.  Null for local. e.g. "UTC" for GMT.
	 * @return String
	 */
	public static String getTimeZone() {
		return timeZone;
	}

	/**
	 * Set the time zone.  Null for local. e.g. "UTC" for GMT.
	 * @param string String
	 */
	public static void setTimeZone(String string) {
		timeZone = string;
	}

	/**
	 * Parse the given string in YYYY-MM-DD format and build a Date object.
	 * This is similar to ISO 8601 XML DateParser class except that it uses
	 * a local timezone instead of GMT/UTC and is granular just to the day.
	 * @param dateString
	 * @return a Date instance
	 * @exception InvalidDateException if the date is not valid
	 */
	private static Date parseDate(String dateString) throws InvalidDateException {
		Calendar calendar = getCalendar(dateString);
		return calendar.getTime();
	}

	/**
	 * Parse the given date in YYYY-MM-DD format and build a Calendar object.
	 * @param dateString
	 * @return
	 * @throws InvalidDateException
	 */
	private static Calendar getCalendar(String dateString)
		throws InvalidDateException {
		// YYYY-MM-DD
		StringTokenizer st = new StringTokenizer(dateString, "-", true);
		Calendar calendar = Calendar.getInstance();
		calendar.clear();
		try {
			// Year
			if (st.hasMoreTokens()) {
				int year = Integer.parseInt(st.nextToken());
				calendar.set(Calendar.YEAR, year);
			} else {
				formatException(dateString);
			}
			// Month
			if (check(st, "-") && (st.hasMoreTokens())) {
				int month = Integer.parseInt(st.nextToken()) - 1;
				calendar.set(Calendar.MONTH, month);
			} else {
				formatException(dateString);
			}
			// Day
			if (check(st, "-") && (st.hasMoreTokens())) {
				int day = Integer.parseInt(st.nextToken());
				calendar.set(Calendar.DAY_OF_MONTH, day);
			} else {
				formatException(dateString);
			}
		} catch (NumberFormatException nfe) {
			throw new InvalidDateException(
				"[" + nfe.getMessage() + "] is not an integer");
		}
		return calendar;
	}

	/**
	 * Check for proper delimiting token
	 * @param st String Tokenizer
	 * @param token String
	 * @return boolean
	 * @throws InvalidDateException
	 */
	private static boolean check(StringTokenizer st, String token)
		throws InvalidDateException {
		try {
			if (st.nextToken().equals(token)) {
				return true;
			} else {
				throw new InvalidDateException("Missing [" + token + "]");
			}
		} catch (NoSuchElementException ex) {
			return false;
		}
	}
	
	/**
	 * Throw exception for incorrect format date string
	 * @param dateString String
	 * @throws InvalidDateException
	 */
	private static void formatException(String dateString)
		throws InvalidDateException {
			throw new InvalidDateException("Date [" + dateString +
			"] is not in format YYYY-MM-DD");
	}

	/**
	 * Generate a YYYY-MM-DD date string from a Calendar instance
	 * @param date a Date instance
	 * @return a string representing the date in YYYY-MM-DD format
	 */
	private static String dateString(Calendar calendar) {
		StringBuffer buffer = new StringBuffer();
		buffer.append(calendar.get(Calendar.YEAR));
		buffer.append('-');
		buffer.append(twoDigit(calendar.get(Calendar.MONTH) + 1));
		buffer.append('-');
		buffer.append(twoDigit(calendar.get(Calendar.DAY_OF_MONTH)));
		return buffer.toString();
	}
	
	/**
	 * Generate a YYYY-MM-DD date string from int y, m, and d values
	 * @param y int (assumed to be four digit)
	 * @param m int (0 to 11)
	 * @param d int (1 to 31)
	 * @return a string representing the date in YYYY-MM-DD format
	 */
	private static String dateString(int y, int m, int d) {
		StringBuffer buffer = new StringBuffer();
		buffer.append(String.valueOf(y));
		buffer.append('-');
		buffer.append(twoDigit(m + 1));
		buffer.append('-');
		buffer.append(twoDigit(d));
		return buffer.toString();
	}	

	/**
	 * Answer a two digit string for an integer
	 * @param i int
	 * @return String of length two
	 */
	private static String twoDigit(int i) {
		if (i >= 0 && i < 10) {
			return "0"+String.valueOf(i);
		}
	return String.valueOf(i);
	}

	/*
	 * The following methods were created by the WSAD Generate Delegate Methods tool
	 * These Setters were suppressed to maintain immutability.
	 */
	 
	/**
	 * Signal that operation is not allowed
	 */
	private void signalNotSupported() {
		throw new UnsupportedOperationException("Date is immutable and may not be modified");
	}
	 
	/**
	 * @deprecated
	 * @see java.util.Date#setDate(int)
	 */
	public void setDate(int arg0) {
		signalNotSupported();
	}

	/**
	 * @deprecated
	 * @see java.util.Date#setHours(int)
	 */
	public void setHours(int arg0) {
		signalNotSupported();
	}

	/**
	 * @deprecated
	 * @see java.util.Date#setMinutes(int)
	 */
	public void setMinutes(int arg0) {
		signalNotSupported();
	}

	/**
	 * @deprecated
	 * @see java.util.Date#setMonth(int)
	 */
	public void setMonth(int arg0) {
		signalNotSupported();
	}

	/**
	 * @deprecated
	 * @see java.util.Date#setSeconds(int)
	 */
	public void setSeconds(int arg0) {
		signalNotSupported();
	}

	/**
	 * @see java.util.Date#setTime(long)
	 */
	public void setTime(long arg0) {
		signalNotSupported();
	}

	/**
	 * @deprecated
	 * @see java.util.Date#setYear(int)
	 */
	public void setYear(int arg0) {
		signalNotSupported();
	}
	
	/**
	 * Test Main
	 * @param args
	 */
	public static void main(String[] args)
		throws Exception {
		System.out.println(Calendar.getInstance().getTime());
		System.out.println(CalendarDate.forDate(new Date(0)));
		System.out.println(CalendarDate.forDate(new Date()));
		System.out.println(CalendarDate.forDate("2004-07-11"));
		System.out.println(CalendarDate.forDate(2004,6,11));
		System.out.println(CalendarDate.forDate(Calendar.getInstance()));
		System.out.println(CalendarDate.forToday());
		System.out.println(CalendarDate.forJulianDate(2004,1));
		System.out.println(CalendarDate.forJulianDate(2004001));
		System.out.println(CalendarDate.forJulianDate("2004001"));
		System.out.println(CalendarDate.forJulianDate("2004365"));
		System.out.println(CalendarDate.forJulianDate("200400X"));
	}
}
