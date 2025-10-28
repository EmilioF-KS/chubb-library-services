package ei.core.pad;

public class SpacePad {
	/**
	 * Space fill routine for X(x) copybook fields.
	 * Creation date: (01/26/09 )
	 * @return java.lang.String
	 * @param str java.lang.String
	 * @param length int
	 */
	public static String spaceFill(String str, int length)
	{
		StringBuffer buf = new StringBuffer();
		for (int i=0; i<length-str.length(); i++)
		{
			buf.append(' ');
		}
		
		buf.append(str);

		return(buf.toString());
	}
	
	public static String spacePad(String str, int length)
	{
		StringBuffer buf = new StringBuffer();
		buf.append(str);
		for (int i=0; i<length-str.length(); i++)
		{
			buf.append(' ');
		}
		
		return(buf.toString());
	}
	public static String trimToFit(String str, int length)
	{	
		StringBuffer buf = new StringBuffer();
		int strLength = str.length();
		if (strLength>length){
			String newString = str.substring(strLength-length);
			buf.append(newString);
		}
		else 
			buf.append(str.trim());
		return(buf.toString());
	}
}
