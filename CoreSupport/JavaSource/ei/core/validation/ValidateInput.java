package ei.core.validation;

import java.util.List;

import com.ibm.websphere.sibx.smobo.ServiceMessageObject;

import commonj.sdo.DataObject;
import commonj.sdo.Property;

public class ValidateInput {
private static ValidateInput INSTANCE = new ValidateInput();

public static void validateInput(ServiceMessageObject smo){
	INSTANCE.analyzeSmo(smo);
}

public void analyzeSmo(ServiceMessageObject smo){
	
	DataObject body = null;
	try {
		body = (DataObject)smo.getBody();
	}catch (Exception ex) {
		System.out.println("Exception caught");
		throw new RuntimeException("ServiceMessageObject does not contain a properly formed body");
	}
	analyzeBody(body);
}

public void analyzeBody(DataObject body){
//	 The body is  the /body element which is a duplicately-named parent of the actual response
	List properties = body.getInstanceProperties();
	if (properties.isEmpty())
		throw new RuntimeException("Header element and its parent missing in response message");
	
	Property property = (Property)properties.get(0);
	System.out.println("Response type is '" + property.getName() + "'");
	
	// Response is one element below the body
	//DataObject request = body.getDataObject(property);

}

public static String zeroFill(String str, int length)
{
	StringBuffer buf = new StringBuffer();
	for (int i=0; i<length-str.length(); i++)
	{
		buf.append('0');
	}
	
	buf.append(str);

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
