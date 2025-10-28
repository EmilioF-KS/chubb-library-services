/**
 * $Log: MessageLogger.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.7  2008/11/13 20:36:02  p6248a3
 * Replace System.out with ICCLogger (JUL) calls
 *
 * Revision 1.6  2008/11/13 16:40:53  p6248a3
 * Redirect message logging to ICCLogger (JUL)
 *
 */
package ei.core.logger;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.logging.Level;

import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import commonj.sdo.DataObject;

/**
 * WebSphere ESB Mediation Custom Mediation Support Class to Print SMO
 * 
 * @author NPGM019 Gary Gershon
 * 
 * @date March 14, 2008
 */

public class MessageLogger {
	
	private static MessageLogger INSTANCE = new MessageLogger();
	
	/**
	 * Static public method
	 * @param dataObject SMO
	 * @param text String
	 */
	public static void log(ServiceMessageObject smo, String text) {
		INSTANCE.logDataObject((DataObject)smo, text);
	}
	
	/**
	 * Static public method
	 * @param smo
	 * @param text
	 * @param processName
	 * @param activityName
	 */
	public static void log(ServiceMessageObject smo, String text, String processName, String activityName) {
		INSTANCE.logDataObject((DataObject)smo, text, processName, activityName);
	}
	
	/**
	 * Instance public method
	 * @param dataObject DataObject
	 * @param text String
	 */
	public void logDataObject(DataObject dataObject, String text) {
		INSTANCE.logDataObject(dataObject, text, null, null);
	}
	/**
	 * Instance public method
	 * @param dataObject DataObject
	 * @param text String
	 * @param processName String
	 * @param activityName String
	 */
	public void logDataObject(DataObject dataObject, String text, String processName, String activityName) {
		ICCLogger logger = ICCLogger.getICCLogger();
		try {
			//System.out.println(text + "\n");
			logger.log(Level.INFO, text, processName, activityName);
			if (logger.isLoggable(Level.FINE)) {
				ByteArrayOutputStream baos = new ByteArrayOutputStream();
				BOXMLSerializer serializer = 
					(BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
				// Print the SDO Data Object for debugging
				correctHeaderData(dataObject);
				//serializer.writeDataObject(dataObject, dataObject.getType().getURI(), dataObject.getType().getName(), System.out);
				serializer.writeDataObject(dataObject, dataObject.getType().getURI(), dataObject.getType().getName(), baos);
				logger.log(Level.FINE, baos.toString(), processName, activityName);
			}
		} catch (IOException ioe) {
			throw new RuntimeException("IO Exception in XML SDO handing", ioe);
		} catch (NullPointerException npe) {
			throw new RuntimeException("Null Exception in XML SDO handing", npe);			
		} catch (Exception ex) {
			throw new RuntimeException("Exception in XML SDO handing.   If input is SMO, could be from malformed soap body, i.e. (body contains xsi:nil) or missing body" + ex.getMessage(), ex);
		}
	}

	/*
	 * The PutApplicationName is padded with hex 0's which causes an exception to be
	 * thrown during the logging.  Trim them before printing the smo.
	 */
	public void correctHeaderData(DataObject dataObject){
		String putApplName=null;
		try {
			putApplName = dataObject.getString("headers/MQHeader/md/PutApplName");
		} catch (NullPointerException npe){
			//no action needed -- just means we don't have an MQHeader
		}
		if (putApplName != null){
			ICCLogger.getICCLogger().log(Level.FINE, 
					"Trimming MQ PutApplName: " + putApplName, 
					this.getClass().getSimpleName(), 
					Thread.currentThread().getStackTrace()[2].getMethodName());
			dataObject.setString("headers/MQHeader/md/PutApplName",putApplName.trim());
		}
	}
}
