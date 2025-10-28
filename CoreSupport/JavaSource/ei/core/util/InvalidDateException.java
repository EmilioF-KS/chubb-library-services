package ei.core.util;

/*
 * File InvalidDateException.java
 * Created on Jul 11, 2004
 *
 */

/**
 * Local Exception from Date Parsing
 * 
 * @author Gary Gershon
 *
 */
@SuppressWarnings("serial")
public class InvalidDateException extends Exception {

	/**
	 * Constructor
	 * @param string String
	 */
	public InvalidDateException(String string) {
		super(string);
	}

}
