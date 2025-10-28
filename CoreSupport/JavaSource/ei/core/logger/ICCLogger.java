/**
 * $Log: ICCLogger.java,v $
 * Revision 1.2  2016/03/21 20:05:20  p6248a3
 * Ensure only one file handler is added to the logger
 *
 * Revision 1.1  2015/09/01 17:46:54  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.15  2015/04/28 22:18:31  p62211f
 * EC - Client 2A Project development
 *
 * Revision 1.14  2013/05/20 16:11:33  p6248a3
 * Added convenience methods
 *
 * Revision 1.13  2011/05/05 20:49:06  p6248a3
 * Set logging path according to WPS7 standards
 *
 * Revision 1.12  2011/03/03 17:09:28  p6248a3
 * Fixed missed addHandler() call
 *
 * Revision 1.11  2011/02/11 22:12:28  p6248a3
 * Refactor to use service logger
 *
 * Revision 1.10  2010/11/03 21:05:56  p6248a3
 * Refactored to limit unnecessary file locks when constructor is invoked via sub-class
 *
 * Revision 1.9  2010/11/02 16:27:10  p6248a3
 * Use lazy initialization
 *
 * Revision 1.8  2010/08/23 20:39:18  p626825
 * added new method to ICCLogger that will accept a Throwable. changed ICCLogMessageFormatter to print Throwable (when provided).
 *
 * Revision 1.7  2009/11/09 20:06:01  p6248a3
 * Refactored to support sub-classing
 *
 * Revision 1.6  2009/01/12 20:53:14  p6248a3
 * Added try/catch to support DOs without a header
 *
 * Revision 1.5  2008/11/20 15:24:19  p6248a3
 * Correct MQ Header before serializing (to be safe)
 *
 * Revision 1.4  2008/11/19 20:24:08  p6248a3
 * Use Jndi class for name space binding lookups
 *
 * Revision 1.3  2008/11/17 17:42:24  p6248a3
 * Removed MQ Header correction
 *
 * Revision 1.2  2008/11/13 14:40:54  p6248a3
 * Support logging of serialized DataObjects
 *
 */
package ei.core.logger;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import com.chubb.util.Jndi;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import commonj.sdo.DataObject;

import ei.core.header.MQHeaderUtility;
import ei.core.util.StringConversions;
import ei.core.util.XMLStringMask;

/**
 * @author p62880s Tom Judge
 * 
 */
public class ICCLogger {
	// Single instance of class
	private static ICCLogger INSTANCE = null;
	// Single instance of Logger
	protected Logger logger;
	// Single instance of FileHandler
	protected FileHandler filehandler;
	// Path for location of log file
	protected String logLocation() {
		StringBuffer sb = new StringBuffer();
		sb.append(Jndi.getChubbAppWorkspaceRoot());
		sb.append(Jndi.getChubbServer());
		sb.append("/");
		return sb.toString();
	}
	/**
	 * Private constructor for singleton
	 *
	 */
	protected ICCLogger() {
		logger = createLogger();
		if (logger != null) {
			try {
				filehandler = createFileHandler();
			} catch (IOException ioe) {
				throw new RuntimeException(
					"IO Exception attempting to get log file for " + logger.getName(), ioe);
			}
			// Send logger output to filehandler.
			if (logger.getHandlers().length == 0) {
				logger.addHandler(filehandler);
			}
		}
	}
	protected Logger createLogger() {
		// Intentionally returning null
		return null;
	}
	/**
	 * When implemented by sub-class, this method
	 * specifies a rotating set of log files, each with a size limit =
	 * n number of bytes. When (approximately) the given limit has been
	 * written to one file, another file will be opened. The output will
	 * cycle through a set of files.
	 * 
	 */
	protected FileHandler createFileHandler() throws IOException {
		// Intentionally returning null
		return null;
	}
	/**
	 * Log a String
	 * @param level
	 * @param msg
	 * @param sourceClassName
	 * @param sourceMethodName
	 */
	public void log(Level level, String msg, String sourceClassName,
			String sourceMethodName) {
		if (isLoggable(level)) {
			LogRecord record = new LogRecord(level, msg);
			if (!(null == sourceClassName)) {
				record.setSourceClassName(sourceClassName);
			}
			if (!(null == sourceMethodName)) {
				record.setSourceMethodName(sourceMethodName);
			}
			filehandler.getFormatter().format(record);
			logger.log(record);
		}
	}
	/**
	 * Serialize and log a ServiceMessageObject
	 * @param level
	 * @param smo
	 * @param sourceClassName
	 * @param sourceMethodName
	 */
	public void log(Level level, ServiceMessageObject smo, String sourceClassName, String sourceMethodName) {
		log(level, (DataObject)smo, sourceClassName, sourceMethodName);
	}
	/**
	 * Serialize and log a DataObject
	 * @param level
	 * @param dataObject
	 * @param sourceClassName
	 * @param sourceMethodName
	 */
	public void log(Level level, DataObject dataObject, String sourceClassName, String sourceMethodName) {
		if (isLoggable(level)) {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			BOXMLSerializer serializer = 
				(BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
			// Print the SDO Data Object for debugging
			try {
				MQHeaderUtility.getInstance().correctHeaderData(dataObject, this);
			} catch (RuntimeException re) {
				//no action needed -- just means we don't have a Header
			}
			try {
				serializer.writeDataObject(dataObject, dataObject.getType().getURI(), dataObject.getType().getName(), baos);
			} catch (Exception e) {
				logger.log(Level.SEVERE, e.getMessage(), e);
			}
			log(level, baos.toString(), sourceClassName, sourceMethodName);
		}
	}

	/**
	 * Logs a message and a Throwable
	 * @param level
	 * @param msg
	 * @param sourceClassName
	 * @param sourceMethodName
	 * @param thrown
	 */
	public void log(Level level, String msg, String sourceClassName, String sourceMethodName, Throwable thrown) {
		if (isLoggable(level)) {
			LogRecord record = new LogRecord(level, msg);
			if (!(null == sourceClassName)) {
				record.setSourceClassName(sourceClassName);
			}
			if (!(null == sourceMethodName)) {
				record.setSourceMethodName(sourceMethodName);
			}
			if (!(null == thrown)) {
				record.setThrown(thrown);
			}
			filehandler.getFormatter().format(record);
			logger.log(record);
		}
	}
	
	/**
	 * Serialize and log a ServiceMessageObject
	 * @param level
	 * @param smo
	 * @param sourceClassName
	 * @param sourceMethodName
	 */
	public void logRequestFromSMO(Level level, ServiceMessageObject smo, String sourceClassName, String sourceMethodName) {
		DataObject body = (DataObject)smo.getBody();
		DataObject operation = body.getDataObject(0);
		DataObject request = operation.getDataObject(0);
		if (request == null) return;
		log(level, request, sourceClassName, sourceMethodName);
	}
	public static ICCLogger getICCLogger() {
		if (null == INSTANCE) {
			INSTANCE = new ICCLogger();
			INSTANCE.logger = Logger.getLogger("ei.core.logger.ICCLogger");
			// Prevents logging to system.out
			INSTANCE.logger.setUseParentHandlers(false);
			try {
				INSTANCE.filehandler = new FileHandler(
					INSTANCE.logLocation() + "logs/icc.log", 2000000, 20);
				INSTANCE.filehandler.setFormatter(new ICCLogMessageFormatter());
			} catch (Exception e) {
				e.printStackTrace();
			}
			// Send logger output to filehandler.
			INSTANCE.logger.addHandler(INSTANCE.filehandler);
			INSTANCE.log(Level.INFO, INSTANCE.logger.getName() + " initialized", "ICCLogger", "getICCLogger");
		}
		return INSTANCE;
	}

	/**
	 * Log a ServiceMessageObject masking data specified in maskXPaths parameter.
	 * @param level 
	 * @param smo
	 * @param sourceClassName
	 * @param sourceMethodName
	 * @param maskXPaths
	 */
	public void logWithMaskedData(Level level, ServiceMessageObject smo, String sourceClassName, String sourceMethodName, String[]maskXPaths){
		String maskedString = XMLStringMask.dataObjectToMaskedString(smo, maskXPaths);
		DataObject dataObject = StringConversions.stringToDataObject(maskedString);
		log(level, dataObject, sourceClassName, sourceMethodName);
	}
	
	public boolean isLoggable(Level level) {
		return logger.isLoggable(level);
	}
	public boolean isLoggableFINE() {
		return logger.isLoggable(Level.FINE);
	}
}
