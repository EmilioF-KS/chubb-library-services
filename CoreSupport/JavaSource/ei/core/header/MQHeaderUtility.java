/*
 * Created on Nov 14, 2008
 *
 * $Log: MQHeaderUtility.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.10  2012/04/11 21:00:49  p6248a3
 * Support ISO-8859-1 form data - CQ36060
 *
 * Revision 1.9  2011/12/16 17:42:56  p6248a3
 * WPS7 Migration
 *
 * Revision 1.8  2011/12/16 14:23:37  p6248a3
 * WPS7 Migration
 *
 * Revision 1.7  2011/12/14 20:39:59  p6248a3
 * WPS7 Migration
 *
 * Revision 1.6  2011/11/30 17:36:40  p6248a3
 * WPS7 Migration
 *
 * Revision 1.5  2011/02/11 22:12:28  p6248a3
 * Refactor to use service logger
 *
 * Revision 1.4  2011/02/10 23:06:06  p6248a3
 * Support ICCLogger file lock reduction effort
 *
 * Revision 1.3  2011/02/08 20:22:51  p6248a3
 * Comment out informational use of ICCLogger
 *
 * Revision 1.2  2009/09/21 14:08:10  p6248a3
 * Add method for removing MQHeader from SMO
 *
 * Revision 1.1  2008/11/20 15:23:11  p6248a3
 * Refactored to CoreSupport project to avoid circular reference
 *
 * Revision 1.1  2008/11/14 20:58:04  p6248a3
 * Initial add to CVS
 *
 */
package ei.core.header;

import java.util.logging.Level;

import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import commonj.sdo.DataObject;

import ei.core.logger.ICCLogger;
import ei.core.logger.MQHeaderUtilityLogger;

public class MQHeaderUtility {
	// Single instance of class
	private static MQHeaderUtility INSTANCE = new MQHeaderUtility();
	/*
	 * The PutApplicationName is padded with hex 0's which causes an exception to be
	 * thrown during the logging.  Trim them before printing the smo.
	 */
	public void correctHeaderData(DataObject dataObject, ICCLogger iccLogger){
		String putApplName = null;
		try {
			putApplName = dataObject.getString("headers/MQHeader/md/PutApplName");
		} catch (NullPointerException npe){
			//no action needed -- just means we don't have an MQHeader
		}
		if (putApplName != null) {
			iccLogger.log(
					Level.FINE, 
					"Trimming MQ PutApplName: " + putApplName, 
					this.getClass().getSimpleName(),
					Thread.currentThread().getStackTrace()[2].getMethodName());
			dataObject.setString("headers/MQHeader/md/PutApplName", putApplName.trim());
		}
	}
	
	public void correctHeaderData(DataObject dataObject){
		correctHeaderData(dataObject, MQHeaderUtilityLogger.getLogger());
	}
	
	public void correctHeaderData(ServiceMessageObject smo) {
		correctHeaderData((DataObject)smo);
	}
	
	public ServiceMessageObject removeMQHeader(ServiceMessageObject smo) {
		DataObject smoDO = (DataObject)smo;
		try {
			smoDO.setDataObject("headers/MQHeader", null);
		} catch (NullPointerException npe){
			//no action needed -- just means we don't have an MQHeader
		}
		return smo;
	}
	
	public ServiceMessageObject removeJMSHeader(ServiceMessageObject smo) {
		DataObject smoDO = (DataObject)smo;
		try {
			smoDO.setDataObject("headers/JMSHeader", null);
		} catch (NullPointerException npe){
			//no action needed -- just means we don't have a JMSHeader
		}
		return smo;
	}
	
	public ServiceMessageObject removeHeaderProperties(ServiceMessageObject smo) {
		DataObject smoDO = (DataObject)smo;
		try {
			smoDO.setDataObject("headers/properties", null);
		} catch (NullPointerException npe){
			//no action needed -- just means we don't have a JMSHeader
		}
		return smo;
	}
	
	public ServiceMessageObject clearHeaders(ServiceMessageObject smo) {
		smo = removeJMSHeader(smo);
		smo = removeMQHeader(smo);
		smo = removeHeaderProperties(smo);
		return smo;
	}
	
	public ServiceMessageObject setCodedCharSetId(ServiceMessageObject smo, int codedCharSetId) {
		DataObject smoDO = (DataObject)smo;
		DataObject headers = smoDO.getDataObject("headers");
		if (headers == null) headers = smoDO.createDataObject("headers");
		DataObject mqHeader = headers.getDataObject("MQHeader");
		if (mqHeader == null) mqHeader = headers.createDataObject("MQHeader");
		DataObject control = mqHeader.getDataObject("control");
		if (control == null) control = mqHeader.createDataObject("control");
		control.setInt("CodedCharSetId", codedCharSetId);
		return smo;
	}
	
	public static MQHeaderUtility getInstance() {
		if (null == INSTANCE) {
			INSTANCE = new MQHeaderUtility();
		}
		return INSTANCE;
	}

}
