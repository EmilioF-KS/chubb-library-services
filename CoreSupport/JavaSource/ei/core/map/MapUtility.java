/**
 * $Log: MapUtility.java,v $
 * Revision 1.9  2019/06/20 15:36:02  p62211f
 * Add isPositiveInteger method
 *
 * Revision 1.8  2018/04/18 15:13:44  p62482j
 * 2018-04-18_OceanMarine_MP
 *
 * Revision 1.7  2018/01/04 20:05:03  p62211f
 * Add new method to serialize a DataObject into a String
 *
 * Revision 1.6  2017/06/22 15:43:57  p6248a3
 * Added isNumeric(String str)
 *
 * Revision 1.5  2017/01/20 21:21:22  p6248a3
 * New method to support String compare
 *
 * Revision 1.4  2016/11/28 17:13:16  p6248a3
 * Added trimOrNull method
 *
 * Revision 1.3  2016/04/18 19:14:00  npgm76n
 * BillingAccountRetrievalService CRM34X1 Initial development code - Mani
 *
 * Revision 1.2  2016/01/06 21:25:16  p621842
 * CP-New method in MapUtility
 *
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.45  2015/07/06 20:11:51  p6248a3
 * Convert correlation ids to readable string for debugging WN02 issue
 *
 * Revision 1.44  2015/07/06 19:04:51  p6248a3
 * Added method generateRandomString for correlating WN02 MQ messages
 *
 * Revision 1.43  2015/04/24 22:09:33  p62211f
 * EC - Client 2A Project development
 *
 * Revision 1.42  2015/03/20 22:04:09  p6248a3
 * New methods for working with DataObject
 *
 * Revision 1.41  2014/11/05 13:48:24  p626839
 * JS-Modified replaceInvalidXMLCharacters method.
 *
 * Revision 1.40  2014/09/08 20:51:20  p62211f
 * 9/8/14 - EC - Add new method to test if a List (java.util.List) is valued.
 *
 * Revision 1.39  2014/07/24 18:54:56  p6248a3
 * New method to replace non-XML Unicode characters with space
 *
 * Revision 1.38  2014/04/30 21:24:36  p6248a3
 * Arctic Booking
 *
 * Revision 1.37  2014/01/23 17:37:08  p6248a3
 * Support DocumentGenerationPRT1X5
 *
 * Revision 1.36  2014/01/16 16:58:09  p6248a3
 * New method getUnknownErrorCode()
 *
 * Revision 1.35  2013/07/03 18:37:31  p6248a3
 * Support BulkCommercialCustomerSearchCRM29X1
 *
 * Revision 1.34  2013/05/11 21:45:01  p62240b
 * AV 05.11.2013  Updated to support new operations in GetAccessUserProfileRetrievalCRP20X1
 *
 * Revision 1.33  2013/03/19 18:52:03  p6248a3
 * RSK6X2 EnrichCommercialSurveyOrder
 *
 * Revision 1.32  2013/03/10 00:36:52  p6248a3
 * Support character set conversion
 *
 * Revision 1.31  2013/02/20 15:02:42  p62211f
 * CQ42469 - EC - New service CommercialPolicyPerformanceMetricRetrievalCRM26X1
 *
 * Revision 1.30  2013/02/11 20:15:02  p62211f
 * CQ42469 - EC - New service: CommercialPolicyPerformanceMetricRetrievalCRM26X1 - add method to convert String to BigDecimal
 *
 * Revision 1.29  2013/02/05 13:33:48  p6248a3
 * Add copyBO method
 *
 * Revision 1.28  2013/01/31 15:20:21  p6248a3
 * Support character set conversion
 *
 * Revision 1.27  2013/01/28 22:37:39  p6248a3
 * Support character set conversion
 *
 * Revision 1.26  2012/10/18 18:00:20  p62240b
 * AV 10.18.2012 Initial implementation of WINSPolicyRetrievalUND809X1
 *
 * Revision 1.25  2012/06/14 00:07:59  p62240b
 * AV 06.12.12 ELIAS Delivery
 *
 * Revision 1.24  2011/12/07 16:29:14  p6248a3
 * WPS7 Migration - PRM4X1
 *
 * Revision 1.23  2011/11/21 23:17:38  p6248a3
 * WPS7 Migration - PRM1X3
 *
 * Revision 1.22  2011/09/24 18:33:57  p6248a3
 * WPS7 Migration
 *
 * Revision 1.21  2011/09/21 19:14:59  p6248a3
 * WPS7 Migration
 *
 * Revision 1.20  2011/09/21 14:29:55  p6248a3
 * WPS7 Migration
 *
 * Revision 1.19  2011/03/04 19:24:10  p6248a3
 * Added method removeNonAsciiCharacters(String s)
 *
 * Revision 1.18  2011/02/09 20:18:13  p6248a3
 * Add method getUniqueListOfStrings
 *
 * Revision 1.17  2011/01/26 13:49:28  p6248a3
 * New method extractIllegalArgumentTextFromFailureString
 *
 * Revision 1.16  2010/12/02 22:08:57  p6248a3
 * Add new method
 *
 * Revision 1.15  2010/11/02 15:58:21  npgm813
 * Adding utility method for filling string with a given character
 *
 * Revision 1.14  2010/08/19 22:05:44  p62211f
 * 8/19/10 - EC - helper method added for development of CustomerGroupRetrievalCRP16X1 service.
 *
 * Revision 1.13  2009/11/20 22:46:06  p62211f
 * 11/21/2009 - EC - Add new transform helper method
 *
 * Revision 1.12  2009/09/24 16:29:51  p6248a3
 * Trim string before padding
 *
 * Revision 1.11  2009/07/01 17:18:15  p62211f
 * 7/1/09 - EC - Clean up some warning messages
 *
 * Revision 1.10  2009/05/14 15:37:42  p625002
 * Cuesta - probably unnecessary
 *
 * Revision 1.9  2009/04/24 23:41:46  p624707
 * padOrTruncateLeft()
 *
 * Revision 1.8  2009/04/24 18:09:16  p624707
 * leftPadOrTruncate()
 *
 * Revision 1.7  2009/04/05 18:57:46  p624707
 * dateToString()
 *
 * Revision 1.6  2009/04/01 20:55:38  p625002
 * *** empty log message ***
 *
 * Revision 1.5  2009/02/26 13:51:44  p6248a3
 * Added isValidXmlDate method
 *
 * Revision 1.4  2009/01/05 15:51:59  p6248a3
 * Added new methods
 *
 * Revision 1.3  2008/12/22 21:34:11  p6248a3
 * Added isValued() method
 *
 */
package ei.core.map;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.Vector;

import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xml.type.internal.XMLCalendar;

import com.ibm.wbiserver.map.MapService;
import com.ibm.websphere.bo.BOCopy;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;
import commonj.sdo.Property;



/**
 * Utility to perform various mapping transformations
 * 
 * @author Gary Gershon (NPGM019)
 * @author Carolyn Naughton (P62021B) (ZeroFillString)
 * @author Alan Reider (P624707) (
 * 	dft and variants,dateToString,leftPadOrTruncate,repeat)
 *
 */

public class MapUtility {
	
	private static SimpleDateFormat MMSDDSYY_SDF = new SimpleDateFormat("MM/dd/yyyy");
	private static MapService mapService = null;
	private static CharsetEncoder charsetEncoder = Charset.forName("ISO-8859-1").newEncoder(); // "US-ASCII"
	private static BOCopy boCopyService = null;
	private static String UNKNOWN_ERROR_CODE = "EISP0001";
	private static BOXMLSerializer xmlSerializerService = null;

	
	/**
	 * Map a Date to format MM/DD/YYYY
	 * @param date java.util.Date
	 * @return String
	 */
	public static String mapToMMSDDSYY(Date date) {
		return MMSDDSYY_SDF.format(date);
	}

	public static String zeroFillString(String str, int length) {

		StringBuffer buf = new StringBuffer();

		if (str != null && str.length() > 0) {
			str = str.trim();
			for (int i = 0; i < length - str.length(); i++) {
				buf.append('0');
			}

			buf.append(str);
		}
		return (buf.toString());
	}
	
	public static String charFillString(String str, int length,char charToFill) {

		StringBuffer buf = new StringBuffer();

		if (str != null && str.length() > 0) {
			str = str.trim();
			for (int i = 0; i < length - str.length(); i++) {
				buf.append(charToFill);
			}

			buf.append(str);
		}
		return (buf.toString());
	}

	/**
	 * Returns a String of length + 1 including sign
	 * @param str
	 * @param length
	 * @param addSign
	 * @return
	 */
	public static String zeroFillString(String str, int length, boolean addSign) {

		StringBuffer buf = new StringBuffer(str);
		char sign = '+';
		// Remove existing sign and save it
		if (buf.charAt(0) == '+' || buf.charAt(0) == '-') {
			sign = buf.charAt(0);
			buf.deleteCharAt(0);
		}

		int size = buf.length();

		if (size >= 2) {
			if (buf.charAt(size-2) == '.') {
				buf.append('0');
				size += 1;
			}
		}

		for (int i=0; i<length-size; i++) {
			buf.insert(0, '0');
		}
		
		if (addSign == true) {
			buf.insert(0, sign);
		}

		return(buf.toString());
	}
	/** 
	 * left pad or truncate a string with specified padChar. treat null as ""
	 * <br>For example:<ul>
	 * <li>padOrTruncateLeft("1234",8,'0') 			= "00001234"
	 * <li>padOrTruncateLeft("AAAA12345678",8,'0')	= "12345678"
	 * <li>padOrTruncateLeft(null,4,'0')			= "0000"
	 * </ul>
	 * @param str 
	 * @param tgtLen
	 * @param padChar
	 * @return pad or truncate if str.len < or >= tgtLen respectively
	 **/
public static String padOrTruncateLeft(String str, int tgtLen, char padChar){
	if (str == null) str = "";
	int padLen = tgtLen - str.length();
	return (padLen>0)
		? repeat(padChar,padLen) + str	// left pad
		: str.substring(-padLen);		// left truncate
}
/** 
 * right pad with specified padChar. if string length exceeds target length, truncate.  treat null as ""
 * <br>For example:<ul>
 * <li>padOrTruncateRight("1234",8,' ') 			= "1234    "
 * <li>padOrTruncateRight("AAAA12345678",8,' ')	= "AAAA1234"
 * <li>padOrTruncateRight(null,4,' ')			= "    "
 * </ul>
 * @param str 
 * @param tgtLen
 * @param padChar
 * @return pad or truncate if str.len < or >= tgtLen respectively
 **/
public static String padOrTruncateRight(String str, int tgtLen, char padChar){
if (str == null) str = "";
int padLen = tgtLen - str.length();
return (padLen>0)
	? str + repeat(padChar,padLen)	// right pad
	: str.substring(-padLen);		// right truncate - THIS IS ACTUALLY LEFT TRUNCATE
	//: str.substring(0, str.length()+padLen);	// this is the correct right truncate
}
	/**
	 * Remove the first occurrence of a string
	 * @param str
	 * @param stringToRemove
	 * @return
	 */
	public static String removeFromString(String str, String stringToRemove) {

        StringBuffer sb = new StringBuffer(str);
        int ix = sb.indexOf(stringToRemove);
        if (ix >= 0) {
        	for (int i=0; i<stringToRemove.length(); i++) {
        		sb.deleteCharAt(ix);
        	}
        	return sb.toString();
        }
        else return str;
	}
	/**
	 * 
	 * @param c
	 * @param len
	 * @return string of char @c repeated @len times
	 */
public static String repeat(char c,int len){
	StringBuffer buf = new StringBuffer(len);
	for (int i=0;i<len;i++){buf.append(c);};
	return buf.toString();
}
	/**
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isValued(String str) {

		if (str != null && str.trim().length() > 0) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * Allows a leading "-" (for negative number) and decimal point
	 * @param str
	 * @return
	 */
	public static boolean isNumeric(String str) {

		if (str == null || str.trim().length() == 0) {
			return false;
		} else {
			return str.matches("-?\\d+(\\.\\d+)?");
		}
	}
	
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isPositiveInteger(String str) {

		if (str == null || str.trim().length() == 0) {
			return false;
		} else {
			return str.matches("^\\d+$");
		}
		
	}
	
	/**
	 * stringToDecimal
	 * 
     * This is a static method that will convert a String to a BigDecimal.
     * This method assumes that the input String will contain two decimal
     * places and will insert a decimal point in the output.
     * 
     * Example: 
     * input +000040050
     * output 400.50
     * 
	 * @param arg
	 * @return BigDecimal
	 */	
	public static BigDecimal stringToDecimal(String arg){
		String integerPart = arg.substring(0, arg.length()-2);
		String fractionPart = arg.substring(arg.length()-2, arg.length());
		String newString = integerPart + "." + fractionPart;
		return new BigDecimal(newString);
	}
	
	/**
	 * 
	 * @param str : the parameter to be tested for being valued 
	 * @param dft : the value to return if str not valued
	 * @return    : str or dft
	 */
	public static Object dft(String str,String dft){
		if (str == null) return dft;
		if (str.trim().length() == 0) return dft;
		return str;
	}
	public static Object dft(Object obj,Object dft){
		if (obj == null) return dft;
		return obj;
	}
	public static Object dft_Y(String val){
		return dft(val,"Y");
	}
	public static Object dft_space(String str){
		StringBuffer buf = new StringBuffer();

		if (str != null && str.length() > 0) {
			for (int i = 0; i < str.length(); i++) {
				buf.append(' ');
			}

			buf.append(str);
		}
		return (buf.toString());
	}
	/*
	 * 
	 * @date	: an instance of java.util.Date
	 * @pattern	: format string cf. SimpleDateFormat. eg: "yyyyDDD"
	 * @return	: new SimpleDateFormat(pattern).format(date)
	 */
	public static String dateToString(Date date, String pattern) {
		return new SimpleDateFormat(pattern).format(date);
	}
	public static Object dft_N(String val){
		return dft(val,"N");
	}
	public static Object dft_0(String val){
		return dft(val,"0");
	}
	public static boolean isValued(Object obj) {

		if (obj != null) {
			return true;
		} else {
			return false;
		}
	}
    /**
     * 
     * @param dateString
     * @return
     */
	public static boolean isValidXmlDate(String dateString) {
		
		try {
		    @SuppressWarnings("unused")
			XMLCalendar date = new XMLCalendar(dateString, XMLCalendar.DATE);
		} catch (Exception e) {
		    return false;
		}
        return true;
	}
	public static String bytesToHexString(byte[] bytes) {   
	    StringBuilder sb = new StringBuilder(bytes.length * 2);   
	  
	    Formatter formatter = new Formatter(sb);   
	    for (byte b : bytes) {   
	        formatter.format("%02x", b);   
	    }   
	  
	    return sb.toString();   
	}  
	public static byte[] hexStringToByteArray(String s) {
	    int len = s.length();
	    byte[] data = new byte[len / 2];
	    for (int i = 0; i < len; i += 2) {
	        data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
	                             + Character.digit(s.charAt(i+1), 16));
	    }
	    return data;
	}	
	public static String convertStringFromISO88591ToUTF8(String str) throws Exception {   
	    return new String(str.getBytes(Charset.forName("UTF-8")), Charset.forName("UTF-8"));
	}  
	public static String convertStringFromUTF8ToISO88591(String str) throws Exception {   
	    //return convertStringCharset(str, "UTF-8", "ISO-8859-1"); 
	    return new String(str.getBytes(Charset.forName("ISO-8859-1")), Charset.forName("ISO-8859-1"));
	}  
	public static String convertStringCharset(String stringToConvert, String fromCharset, String toCharset) throws Exception {   
		Charset fromSet = Charset.forName(fromCharset);
		Charset toSet = Charset.forName(toCharset);

		ByteBuffer inputBuffer = ByteBuffer.wrap(stringToConvert.getBytes(fromCharset));

		// decode from character set (ex. UTF-8)
		CharBuffer data = fromSet.decode(inputBuffer);

		// encode to character set (ex. ISO-8859-1)
		ByteBuffer outputBuffer = toSet.encode(data);
		byte[] outputData = outputBuffer.array();
	  
	    return new String(outputData, toCharset);   
	}  
	public static void main(String[] args) {
		String str = "";
		//str = "ID:9ca3a3f8a99c46abaee52ba33c6f0c4ca3bbf6f16fe52028";
        //str = "ID:99f7a3c498d5a4f7d1c284d5a4d1c3e2c8e496a4e9e8c7f4"; //EBCDIC
        //          r 7 t D q N u 7 J B d N u J C S H U o u Z Y G 4
        str = "ID:948481c1c1c894f698f882f3c393d1c5d4f7f895a8c3e489"; //EBCDIC
        str = "ID:89f694d7a8a4f1f89687a387f1c197f4c3a9d9c39184d499"; //EBCDIC
        /*
        byte[] buffer = new byte[str.length()/2];
        for (int i=0; i<buffer.length; i++) {
        	buffer[i] = Byte.parseByte(str.substring(i*2, 2), 64);
        }
        */
        System.out.println(str);
        byte[] buffer = hexStringToByteArray(str.substring(3));
        System.out.println("len: " + buffer.length);
        String result = "";
        try {
            result = new String(buffer, "IBM-037");
            System.out.println(result);
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
    /**
     * transform
     * 
     * This is a static method that will invoke the MapService to run a business object map (specified by the parameter
     * mapName) to transform the sourceBO into the destinationBO.
     * 
     * @param sourceBO DataObject
     * @param destinationBO DataObject
     * @param namespace String
     * @param mapName String
     * @return void
     */
	public static void transform(DataObject sourceBO, DataObject destinationBO, String nameSpace, String mapName) throws Exception {
		if (mapService == null){ 
			mapService = (MapService)ServiceManager.INSTANCE.locateService("com/ibm/wbiserver/map/MapService");
		}
		mapService.simpleTransform(nameSpace, mapName, sourceBO, destinationBO);
	}    
	
	public static void transform(HashMap sourceHM, HashMap destinationHM, String nameSpace, String mapName) throws Exception {
		if (mapService == null){ 
			mapService = (MapService)ServiceManager.INSTANCE.locateService("com/ibm/wbiserver/map/MapService");
		}
		mapService.transform(nameSpace, mapName, sourceHM, destinationHM,null );

	}
    /**
     * convertDoubleToBigDecimal
     * 
     * Attempts to convert an element defined as double to BigDecimal.  Returns BigDecimal.ZERO as default.
     * 
     * @param sourceDO DataObject
     * @param elementName String
     * @return BigDecimal
     */
	public static BigDecimal convertDoubleToBigDecimal(DataObject sourceDO, String elementName) {
		BigDecimal bigDecimalValue = BigDecimal.ZERO;
		try {
			bigDecimalValue = new BigDecimal(sourceDO.getDouble(elementName));
			bigDecimalValue = bigDecimalValue.setScale(2, BigDecimal.ROUND_HALF_UP);
		} catch (Exception e) {
			// Nothing to do
		}
		return bigDecimalValue;
	}    
	
    /**
     * returnInitializedString
     * 
     * Returns a trimmed element defined as String.  Returns empty String as default.
     * 
     * @param sourceDO DataObject
     * @param elementName String
     * @return String
     */
	public static String returnInitializedString(DataObject sourceDO, String elementName) {
		if (sourceDO.getString(elementName) != null) {
			return sourceDO.getString(elementName).trim();
		} else {
			return "";
		}
	}    
	
    /**
     * returnIntValueOrZero
     * 
     * Returns an element defined as int.  Returns zero as default.
     * 
     * @param sourceDO DataObject
     * @param elementName String
     * @return int
     */
	public static int returnIntValueOrZero(DataObject sourceDO, String elementName) {
		if (sourceDO.isSet(elementName)) {
			return sourceDO.getInt(elementName);
		} else {
			return 0;
		}
	}    
	
    /**
     * returnDateStringFromPattern
     * 
     * Converts an element defined as date to a String from pattern.  Returns empty String as default.
     * 
     * @param sourceDO DataObject
     * @param elementName String
     * @param pattern String
     * @return String
     */
	public static String returnDateStringFromPattern(DataObject sourceDO, String elementName, String pattern) {
		try {
			return new SimpleDateFormat(pattern).format(sourceDO.getDate(elementName));
		} catch (Exception e) {
			return "";
		}
	}    
	
	/**
     * trimString
     * 
     * This is a static method that will trim trailing spaces from a string after first
     * checking to make sure it is valued (not null).
     * 
     * @param string String
     * @return String trimmedString
     */
	public static String trimString(String string){
		String trimmedString = string;
		if (MapUtility.isValued(string)){
			trimmedString = string.trim();
		}
		return trimmedString;
	}
	/**
	 * trimToMaxLen
	 * 
     * This is a static method that will trim a string to the provided length after first
     * checking to make sure it is valued (not null).
     * 
	 * @param str
	 * @param length
	 * @return
	 */
	public static String trimToMaxLen(String str, int length) {

		if (str != null && str.length() > length) {
			str = str.substring(0, length);
		}
		return str;
	}
	/**
	 * Returns a unique list of strings in sorted order
	 * 
	 * @param strings
	 * @return
	 */
	public static List<String> getUniqueListOfStrings(List<String> strings) {
		SortedSet<String> sortedSet = new TreeSet<String>(strings);
		Vector<String> uniqueStrings = new Vector(sortedSet);
		return uniqueStrings;
	}

	
	public static String extractIllegalArgumentTextFromFailureString(String failureString) {

		if (failureString == null || failureString.length() == 0) return "";
		String searchText = "IWAA0124E";
		int index = failureString.indexOf(searchText);
		if (index == -1) return "";
		index = index + searchText.length();
		return failureString.substring(index);
	}
	
	public static String removeNonAsciiCharacters(String s) {

		int len = s.length();
		StringBuffer newString = new StringBuffer();

		for (int i = 0; i < len; i++)
			if (charsetEncoder.canEncode(s.charAt(i))) {
				newString.append(s.charAt(i));
			}

		return newString.toString();
	}
	public static DataObject castBusinessObjectAsDataObject(DataObject businessObject) {
		return (DataObject)businessObject;
	}
	
	public static DataObject castObjectAsDataObject(Object object) {
		return (DataObject)object;
	}
	
	public static String translateForeignCharactersToEnglish(String value) throws Exception {

		
		String isoString = new String(value.getBytes("ISO-8859-1"), "ISO-8859-1");
		byte[] isoBytes = isoString.getBytes("ISO-8859-1");
		
		for (int i=0; i<isoBytes.length; i++) {
			// Translates ������ 
			if ((int)isoString.charAt(i) > 191 && (int)isoString.charAt(i) < 198) isoBytes[i] = (byte)'A';
			// Translates �
			if ((int)isoString.charAt(i) == 199) isoBytes[i] = (byte)'C';
			// Translates ����
			if ((int)isoString.charAt(i) > 199 && (int)isoString.charAt(i) < 204) isoBytes[i] = (byte)'E';
			// Translates ����
			if ((int)isoString.charAt(i) > 203 && (int)isoString.charAt(i) < 208) isoBytes[i] = (byte)'I';
			// Translates � 
			if ((int)isoString.charAt(i) == 209) isoBytes[i] = (byte)'N';
			// Translates �����
			if ((int)isoString.charAt(i) > 209 && (int)isoString.charAt(i) < 215) isoBytes[i] = (byte)'O';
			// Translates �
			if ((int)isoString.charAt(i) == 216) isoBytes[i] = (byte)'O';
			// Translates ����
			if ((int)isoString.charAt(i) > 216 && (int)isoString.charAt(i) < 221) isoBytes[i] = (byte)'U';
			// Translates �
			if ((int)isoString.charAt(i) == 221) isoBytes[i] = (byte)'Y';
			// Translates ������
			if ((int)isoString.charAt(i) > 223 && (int)isoString.charAt(i) < 230) isoBytes[i] = (byte)'a';
			// Translates �
			if ((int)isoString.charAt(i) == 231) isoBytes[i] = (byte)'c';
			// Translates ����
			if ((int)isoString.charAt(i) > 231 && (int)isoString.charAt(i) < 236) isoBytes[i] = (byte)'e';
			// Translates ����
			if ((int)isoString.charAt(i) > 235 && (int)isoString.charAt(i) < 240) isoBytes[i] = (byte)'i';
			// Translates �
			if ((int)isoString.charAt(i) == 241) isoBytes[i] = (byte)'n';
			// Translates �����
			if ((int)isoString.charAt(i) > 241 && (int)isoString.charAt(i) < 247) isoBytes[i] = (byte)'o';
			// Translates �
			if ((int)isoString.charAt(i) == 248) isoBytes[i] = (byte)'o';
			// Translates ����
			if ((int)isoString.charAt(i) > 248 && (int)isoString.charAt(i) < 253) isoBytes[i] = (byte)'u';
			// Translates �
			if ((int)isoString.charAt(i) == 253) isoBytes[i] = (byte)'y';
			// Translates �
			if ((int)isoString.charAt(i) == 255) isoBytes[i] = (byte)'y';
		}
		
		return new String(isoBytes); 
	}
	/**
	 * longtoDecimal
	 * 
     * This is a static method that will convert a long to a BigDecimal
     * 
	 * @param arg
	 * @return BigDecimal
	 */
	public static BigDecimal longToDecimal(long arg) {
		
		return BigDecimal.valueOf(arg);
	}
	/**
	 * @param code1 existingStatusCode  
	 * @param code2 newStatusCode
	 * @return Compare the existingStatusCode with the newStatusCode and respond with the one 
	 * having the highest severity.  
	 */
	public static String selectHighestStatusCode (String existingStatusCode, String newStatusCode){
		if (newStatusCode == null || newStatusCode.trim().isEmpty())
			return newStatusCode;
		
		String formattedExistingStatusCode = existingStatusCode.trim().toUpperCase();
		String formattedNewStatusCode = newStatusCode.trim().toUpperCase();
		
		if (formattedExistingStatusCode.equals("E")) 
			return formattedExistingStatusCode;
		else if (formattedExistingStatusCode.equals("W") &&
				formattedNewStatusCode.equals("E"))
			return formattedNewStatusCode;
		else if (formattedExistingStatusCode.equals("W") &&
				formattedNewStatusCode.equals("S"))
			return formattedExistingStatusCode;
		else
			return formattedNewStatusCode;
	}
	/**
	 * Returns a copy of the sourceBO
	 * @param sourceBO
	 * @return
	 */
	public static DataObject copyBO(DataObject sourceBO) {
		if (boCopyService == null){ 
			boCopyService = (BOCopy)ServiceManager.INSTANCE.locateService("com/ibm/websphere/bo/BOCopy");
		}
		return boCopyService.copy(sourceBO);
	}
	/**
	 * Answers true if the DataObject has a "set" property
	 * @param dataObject
	 * @return
	 */
	public static boolean isValued(DataObject dataObject) {
		if (dataObject == null) return false;
		List<Property> properties = dataObject.getInstanceProperties();
		for (Property property : properties) {
			if (dataObject.isSet(property)) return true;
		}
		return false;
	}
	
	/**
	 * @param delimitedString A string that contains a delimiter i.e. firstName$lastName
	 * @param delimiter The string used to demarcate the substrings
	 * @return A List of strings formed by breaking the strings at the delimiting string; an empty list if parameters are null
	 */
	public static List split(String delimitedString, String delimiter){
		List list = new ArrayList();
		if (delimitedString == null || delimiter == null)
			return list;
		
		String[] strings = delimitedString.split(delimiter);
		list = Arrays.asList(strings);
		return list;		
	}

	public static String getUnknownErrorCode() {
		return UNKNOWN_ERROR_CODE;
	}
    /**
     * Replace offending characters in the buffer with a space
     * @param buffer
     * @return
     */
	public static byte[] replaceInvalidXMLCharacters(byte[] buffer){
		int count = 0;
		try {
			String s = new String(buffer,"ISO-8859-1");
	    	StringBuilder out = new StringBuilder();
	        int codePoint;
	        int i = 0;
	        while (i < s.length()){
	            // This is the unicode code of the character.
	            codePoint = s.codePointAt(i);
	            if ((codePoint == 0x9) ||
	                    (codePoint == 0xA) ||
	                    (codePoint == 0xD) ||
	                    ((codePoint >= 0x20) && (codePoint <= 0xD7FF)) ||
	                    ((codePoint >= 0xE000) && (codePoint <= 0xFFFD)) ||
	                    ((codePoint >= 0x10000) && (codePoint <= 0x10FFFF)))// || 
	                    //codePoint == 0x0)
	                    {
	                out.append(s.charAt(i));
	             } else {
	            	out.append(' ');
	            	count++;
	             }
	            i += Character.charCount(codePoint);
	        }
           	if(count == 0){
        		return buffer;
        	} else {
        		return out.toString().getBytes(Charset.forName("ISO-8859-1"));
        	}
		} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
		}
			return null;
    }
	
	/**
	 * Answers true if the List is not null or not empty.
	 * @param list java.util.List
	 * @return boolean
	 */
	public static boolean isValued(List list) {
		if (list != null && !list.isEmpty()) {
			return true;
		} else {
			return false;
		}
	}
	
	public static void addToList(Object item, List list){
		list.add(item);
	}
	
	public static BOXMLSerializer getBOXMLSerializerService(){
		if (xmlSerializerService == null){
			xmlSerializerService = (BOXMLSerializer)ServiceManager.INSTANCE.locateService("com/ibm/websphere/bo/BOXMLSerializer");
		}
		return xmlSerializerService;
	}

	public static byte[] serializeBOAsByteArray(DataObject dataObject, boolean formattedXML, String typeURI, String typeName) throws Exception {
		byte[] byteArrayReply = null;
		if (dataObject != null) {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			HashMap options = new HashMap();
			options.put(XMLResource.OPTION_FORMATTED, formattedXML);
			getBOXMLSerializerService().writeDataObjectWithOptions(dataObject, dataObject.getType().getURI(), dataObject.getType().getName(), baos, options);
			byteArrayReply = baos.toByteArray();
		}
		return byteArrayReply;
	}
	
	public static String serializeBOAsString(DataObject dataObject, boolean formattedXML, String typeURI, String typeName) throws Exception {
		
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		if (dataObject != null) {
			HashMap options = new HashMap();
			options.put(XMLResource.OPTION_FORMATTED, formattedXML);
			getBOXMLSerializerService().writeDataObjectWithOptions(dataObject, dataObject.getType().getURI(), dataObject.getType().getName(), baos, options);
		}
		return baos.toString();
	}

	/**
	 * Returns a random String of length stringLength (can be used for MQ correlation (specify length 24))
	 * @param stringLength
	 * @return
	 */
	public static String generateRandomString(int stringLength) {
		final String characterPool = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
		final int poolLength = characterPool.length();
		StringBuffer sb = new StringBuffer(stringLength);
		Random r = new Random();
		for (int i = 0; i < stringLength; i++) {
			sb.append(characterPool.charAt(r.nextInt(poolLength)));
		}
		return sb.toString();
	}

	/**
	 * Returns the String with all spaces removed
	 * @param str
	 * @return
	 */
	public static String removeSpaceFromString(String str) {
		if (str == null) return null;
		return str.replaceAll("\\s+","");
	}

	/**
	 * Returns a trimmed String if trimmed length is greater than zero, or null
	 * @param str
	 * @return
	 */
	public static String trimOrNull(String str) {
		if (str != null && str.trim().length() > 0) return str.trim();
		return null;
	}
	/**
	 * 
	 * @param str1
	 * @param str2
	 * @return
	 */
	public static boolean equal(String str1, String str2) {

		String s1 = str1 != null ? str1.trim() : str1;
		String s2 = str2 != null ? str2.trim() : str2;
		if (s1 == null && s2 == null) return true;
		if (s1 == null && s2 != null) return false;
		if (s1 != null && s2 == null) return false;
		return s1.equalsIgnoreCase(s2);
	}
	
}
