package ei.core.header;

import java.util.List;

import com.ibm.websphere.sca.ServiceRuntimeException;
import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import com.ibm.wsspi.sibx.mediation.MediationBusinessException;
import com.ibm.wsspi.sibx.mediation.MediationConfigurationException;
import commonj.sdo.DataObject;
import commonj.sdo.Property;
import commonj.sdo.Sequence;

/**
 * WebSphere ESB Mediation Custom Mediation Support Class to Analyze Header
 * 
 * Throws exception if Header is missing (imcomplete or malformed response) or
 * if Header contains errors of serverity "E".
 * 
 * @author NPGM019 Gary Gershon
 * 
 * @date March 9, 2008
 */

public class HeaderAnalyzer {
	
	private static HeaderAnalyzer INSTANCE = new HeaderAnalyzer();
	
	/**
	 * Analyze Header - Static Method
	 * Invoked from Custom Mediation for response messages containing Chubb Header
	 * @param smo ServiceMessageObject
	 * @throws MediationConfigurationException
	 * @throws MediationBusinessException
	 */
	public static void analyzeHeader(ServiceMessageObject smo) {
		 
		INSTANCE.analyzeSmo(smo);
	 }
	
	/**
	 * Analyze SMO
	 * @param smo ServiceMessageObject
	 * If the smo does not contain a /body, a RuntimeException is thrown with a 
	 * ClassCastException message.  Catch the runtime error and provide this info.
	 */
	public void analyzeSmo(ServiceMessageObject smo) {
		DataObject body=null;
		try {
			body = (DataObject)smo.getBody();
		} catch (Exception ex){
			System.out.println("Exception caught in analyzeSmo method of HeaderAnalyzer: " + ex.getClass().getName() + " " + ex.getMessage());
			throw new RuntimeException("ServiceMessageObject does not contain a properly formed /body");
		}
		analyzeBody(body);
	}
	
	/**
	 * Analyze Body of SMO, which is the response message
	 * @param body DataObject
	 */
	public void analyzeBody(DataObject body) {
		
		// The body is  the /body element which is a duplicately-named parent of the actual response
		List properties = null;
		try {
			properties = body.getInstanceProperties();
		} catch(NullPointerException npe) {
			throw new RuntimeException("Message body missing in response message");
		}
		if (properties.isEmpty())
			throw new RuntimeException("Header element and its parent missing in response message");
		
		Property property = (Property)properties.get(0);
		System.out.println("Response type is '" + property.getName() + "'");
		
		// Response is one element below the body
		DataObject response = body.getDataObject(property);
		
		// The first child of the response should be the Header
		
		// Check that the Header element exists - error if missing
		DataObject header = response.getDataObject("Header");
		if (header == null)
			throw new RuntimeException("Header element missing in response message");
		
		// Check for a MessageStatus element - not an error if missing
		DataObject messageStatus = header.getDataObject("MessageStatus");
		if (messageStatus != null)
			analyzeMessageStatus(messageStatus);
	}
	
	@SuppressWarnings("unchecked")
	public void analyzeMessageStatus(DataObject messageStatus) {
		
		StringBuffer sb = new StringBuffer();
		
		// ErrorInMessage boolean is true for a StatusCode of "E" or one or more Errors have a level "E"
		boolean errorInMessage = false;
		
		// Check the status code, although it is not reliable
		String statusCode = messageStatus.getString("StatusCode");
		errorInMessage |= isError(statusCode);
		
		// Check for Errors and build a message string
		DataObject errors = messageStatus.getDataObject("Errors");
		if (errors != null) {
			List <DataObject> errorList = errors.getList("Error");
			if (errorList != null) {
				
				// First iterate through the list and append "E" level errors so they appear first in the fault
				for (DataObject error : errorList) {
					boolean errorLevelMessage = isError(error.getString("ErrorSeverityLevel"));
					errorInMessage |= errorLevelMessage;
					if (errorLevelMessage)
						appendError(sb, error);
				}
				
				// Then iterate through the list one more time and append non-"E" level errors
				for (DataObject error : errorList) {
					if (!isError(error.getString("ErrorSeverityLevel")))
						appendError(sb, error);
				}
			}
		}
		
		// If we have any error then throw an exception!
		if (errorInMessage) {
			if (sb.length() == 0) // Only if StatusCode was 'E' but there were no error messages
				sb.append("Status Code of 'E' returned in StatusMessage");
			throw new ServiceRuntimeException(sb.toString());
		}
	}
	
	/**
	 * Helper method to test for error severity of "E"
	 * @param errorSeverityLevel String
	 */
	private boolean isError(String errorSeverityLevel) {
		if (errorSeverityLevel == null)
			return false;
		return "E".equalsIgnoreCase(errorSeverityLevel);
	}
	
	/**
	 * Method to append an error message to the buffer
	 * @param sb StringBuffer
	 * @param error DataObject
	 */
	private void appendError(StringBuffer sb, DataObject error) {
		String errorCode = error.getString("ErrorCode");
		if (errorCode.length() == 0)
			errorCode = "EISA0002";  // Service returned error without a specified code
		String errorDescription = error.getString("ErrorDescription");
		String errorSeverityLevel = error.getString("ErrorSeverityLevel");
		String errorSourceIdentifier = error.getString("ErrorSourceIdentifier");
		
		if (sb.length() > 0)
			sb.append("\n");
		sb.append(errorCode);
		sb.append(errorSeverityLevel);
		sb.append(" ");
		sb.append(errorDescription);
		sb.append(" (");
		sb.append(errorSourceIdentifier);
		sb.append(")");
	}
		
	/**
	 * Concatenate and return trimmed value of element mixed text
	 */
	public String text(DataObject dataObject) {
		if (dataObject == null)
			return "";
		StringBuffer sb = new StringBuffer();
		Sequence sequence = dataObject.getSequence();
		for (int i = 0; i < sequence.size(); i++) {
			Object so = sequence.getValue(i);
			if (so instanceof String)
				sb.append(so);
		}
		return sb.toString().trim();
	}
	
	/**
	 * Convenience method to print the children of a DataObject
	 * @param dataObject DataObject
	 */
	public void displayChildren(DataObject dataObject) {
		Sequence sequence = dataObject.getSequence();
		if (sequence != null) {
			for (int i = 0; i < sequence.size(); i++) {
				Object so = sequence.getValue(i);
				if (so instanceof String) {
					System.out.println("Child #" + i + " is text '" + so + "'");
				} else {
					String elementName = ((Property)dataObject.getInstanceProperties().get(i)).getName();
					System.out.println("Child #" + i + " is element '" + elementName + "'");
				}
			}
		} else {
			List properties = dataObject.getInstanceProperties();
			for (int i = 0; i < properties.size(); i++) {
				Property property = (Property)properties.get(i);
				System.out.println("Property #" + i + " is element '" + property.getName() + "'");

			}
		}
	}			
}
