package ei.core.pad;
/*
 * Pad with leading zeroes.  If this string is greater than
 * the pad length, remove leading characters.
 */
public class ZeroPad {
	public static String zeroFill(String str, int length)
	{
		StringBuffer buf = new StringBuffer();
		int strLength = str.length();
		if (strLength>length){
			String newString = str.substring(strLength-length);
			buf.append(newString);
		}
		else {
			for (int i=0; i<length-strLength; i++)
			{
				buf.append('0');
			}
			
			buf.append(str);
		}
		return(buf.toString());
	}

	/**
	 * Zero fill routine for X(x) copybook fields.
	 * Creation date: (12/11/01 1:24:21 PM)
	 * @return java.lang.String
	 * @param str java.lang.String
	 * @param length int
	 */
	public static String zeroFill(String str, int length, boolean addSign)
	{
		StringBuffer buf = new StringBuffer(str);

		int size = buf.length();

		if (size >= 2)
		{
			if (buf.charAt(size-2) == '.')
			{
				buf.append('0');
				size += 1;
			}
		}

		for (int i=0; i<length-size; i++)
		{
			buf.insert(0, '0');
		}
		
		if (addSign == true)
		{
			if (new Double(str).doubleValue() >= 0)
			{
				buf.insert(0, "+");
			}
			else
			{
				buf.insert(0, "-");
			}
		}

		return(buf.toString());
	}
}
