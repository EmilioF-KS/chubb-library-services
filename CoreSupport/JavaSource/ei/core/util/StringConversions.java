/*
 * $Log: StringConversions.java,v $
 * Revision 1.3  2019/08/19 14:04:58  p62211f
 * Add new method for String manipulation.
 *
 * Revision 1.2  2018/04/30 19:20:08  p62211f
 * Add method to trim leading zeroes from a string.
 *
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.6  2015/04/27 18:41:05  p62211f
 * EC - Client 2A Project development
 *
 * Revision 1.5  2011/12/07 21:30:54  p6248a3
 * WPS7 Migration - PRM1X5
 *
 * Revision 1.4  2009/11/24 02:11:55  p62240b
 * Added collapseString method to remove embedded blanks from a given string
 * * 
 * Revision 1.3  2009/11/12 16:07:10  p62211f
 * 11/12/09 - EC - Add helper methods to StringConversion utility class
 *
 * Revision 1.2  2009/10/12 15:09:39  p62211f
 * 10/12/09 - EC - Add new String conversion method
 *
 * Revision 1.1  2009/06/22 20:06:19  p62211f
 * 6/22/09 - EC - New class added for string conversion helper methods
 *
 */

package ei.core.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;

public class StringConversions {
	
	static BOXMLSerializer xmlSerializerService = null;
    public static final String BOXMLSERIALIZER_NAMESPACE_CONSTANT = "com/ibm/websphere/bo/BOXMLSerializer";

	public static BOXMLSerializer getBOXMLSerializerService(){
		if (xmlSerializerService == null){
			xmlSerializerService = (BOXMLSerializer)ServiceManager.INSTANCE.locateService(BOXMLSERIALIZER_NAMESPACE_CONSTANT);
		}
		return xmlSerializerService;
	}
	
	/**
	 * <pre>
	 * trimLeadingCharacters
	 *  
	 * This method returns the value of aString once the leading characters identified by 
	 * aChar have been removed.
	 * 
	 * @param aString String
	 * @param aChar char
	 * @return trimmedString String
	 * </pre>
	 */
	public static String trimLeadingCharacters(String aString, char aChar) {
		
		int size = aString.length();
		String newString = "";

		if (size == 0) {
			return newString;
		}

		char[] chars = aString.toCharArray();

		for (int idx = 0; idx <= size; idx++){
			 char character = ((Character)Array.get(chars, idx)).charValue();
			 if (character != aChar){
				 newString = aString.substring(idx, size);
				 break;
			 } else if (idx == size - 1) {
			  	 //end of string
			 	 break;
			 }		 	 	   
		}
			
		return newString;
	}
	
	/**
	 * This method removes leading characters from a string but will stop
	 * when the specified minimum length has been reached. Strings that exceed
	 * the minimum length after leading characters are removed will not be 
	 * truncated.
	 * 
	 * @param aString
	 * @param aChar
	 * @param minLength
	 * @return trimmed string
	 */
	public static String trimLeadingCharacters(String aString, char aChar, int minLength) {
		String newString = "";
		
		if (aString == null) 
			return newString;
		
		int sizeDiff = aString.length() - minLength;
		
		if (sizeDiff <= 0) 
			return aString;
		
		for (int i = 0; i <= sizeDiff; i++) {
			if (aString.charAt(i) != aChar || i == sizeDiff) {
				newString = aString.substring(i);
				break;
			}
		}
		
		return newString;
	}

	/**
	 * <pre>
	 * replaceString
	 * 
	 * This method parses through aString replacing all occurrences of oldValue with
	 * replacementValue.
	 * 
	 * @param oldValue String
	 * @param replacementValue String
	 * @param aString String
	 * @return newString String
	 * </pre>
	 */
	public static String replaceString(String oldValue, String replacementValue, String aString) {
		
		if (oldValue == null) {
			//If oldValue is null, the indexOf() method will throw a NullPointerException
			return aString;		
		}
			   
		String newString;
		StringBuffer stringBuffer = new StringBuffer();
		int atEnd = 0;
		int startingIdx = 0;
		int endingIdx = aString.indexOf(oldValue);
			
		if (oldValue.equals("")) {
			//If oldValue is an empty string it will result in an infinite loop since 
			//the indexOf() method will always return zero for the starting index
			newString = aString;
		} else if (endingIdx != -1) {
			//Ensures that the oldValue being replaced exists in aString
			while (atEnd != -1) {
				stringBuffer.append(aString.substring(startingIdx, endingIdx));
				stringBuffer.append(replacementValue);
				startingIdx = endingIdx + oldValue.length();
				atEnd = aString.indexOf(oldValue, startingIdx);
				if (atEnd == -1) {
					//If there is anything after the last occurrence of oldValue, append it
					stringBuffer.append(aString.substring(startingIdx, aString.length()));
				}
				endingIdx = aString.indexOf(oldValue, startingIdx);
			}
			newString = stringBuffer.toString();
		}
		else {
			//The oldValue does not exist in aString
			newString = aString;
		}
			
		return newString;
	}
	
	/**
	 * <pre>
	 * equalsSpaces
	 * 
	 * This method returns a boolean indicating whether or not the entire String 
	 * is composed of space characters.
	 * 
	 * @param aString String
	 * @return boolean
	 * </pre>
	 */
	 public static boolean equalsSpaces(String aString) {
		
		return trimLeadingSpaces(aString).length() == 0;
	 }
	/**
	 * <pre>
	 * trimLeadingSpaces
	 * 
	 * This method returns the value of aString once the leading spaces have been removed.
	 * 
	 * @param aString String
	 * @return String
	 * </pre>
	 */
	 
	public static String trimLeadingSpaces(String aString) {
		
		return trimLeadingCharacters(aString, " ".charAt(0));
	}
	
	/**
	 * <pre>
	 * trimLeadingZeroes
	 *  
	 * This method returns the value of aString after removing leading zeroes.
	 * 
	 * @param aString String
	 * </pre>
	 */
	public static String trimLeadingZeroes(String aString) {
		
		return trimLeadingCharacters(aString, "0".charAt(0));
		
	}
	
	/**
	 * collapseString
	 * 
	 * This method will remove embedded spaces from a string.
	 * For example, given collapseString("local lang uage"), this
	 * method will return "locallanguage"
	 * @param aString
	 * @return
	 */
	public static String collapseString(String aString) {
		if (aString == null)
				return aString;
		
		String[] words = aString.split(" ");
		List<String> wordList = new ArrayList<String>(Arrays.asList(words));
		StringBuffer sb = new StringBuffer(0);
		for (int x = 0; x < wordList.size(); x++) {
			sb.append(wordList.get(x));
		}

		return sb.toString();

	}
	
	/**
	 * collapseString
	 * 
	 * This method will remove characters specified by delimiter from a string.
	 * For example, given collapseString("89-323", "-"), this
	 * method will return "89323"
	 * @param aString String
	 * @param delimiter String
	 * @return String
	 */
	public static String collapseString(String aString, String delimiter) {
		if (aString == null)
				return aString;
		
		String[] words = aString.split(delimiter);
		List<String> wordList = new ArrayList<String>(Arrays.asList(words));
		StringBuffer sb = new StringBuffer(0);
		for (int x = 0; x < wordList.size(); x++) {
			sb.append(wordList.get(x));
		}

		return sb.toString();

	}
	
	static public DataObject stringToDataObject(String dataObjectAsString){
		try {
			if (dataObjectAsString == null) {
				return null;
			}
			ByteArrayInputStream bis = new ByteArrayInputStream(dataObjectAsString.getBytes());
			return getBOXMLSerializerService().readXMLDocument(bis).getDataObject();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	static public String dataObjectToString(DataObject dataObject) {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		String replyString = new String();
		
		try {
			getBOXMLSerializerService().writeDataObject(dataObject, dataObject.getType().getURI(), dataObject.getType().getName(), baos);
			replyString = baos.toString();
		} catch (Exception e) {
			try {
				replyString = "Could not convert DataObject of type " + dataObject.getType().getURI() + " to a String";
			} catch (Exception ex) {
				replyString = "Could not convert DataObject to a String";
			}
		}
		return replyString;
	}	
}
