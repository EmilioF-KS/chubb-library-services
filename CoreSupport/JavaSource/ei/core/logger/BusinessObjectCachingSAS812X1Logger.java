package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BusinessObjectCachingSAS812X1Logger extends ICCLogger {

	// Single instance of class
	private static BusinessObjectCachingSAS812X1Logger INSTANCE = new BusinessObjectCachingSAS812X1Logger();
	public final String MODULE_NAME = "CoreServices";
	public final String SAS812X1_BUSINESS_OBJECT_CACHING = "SAS812X1.BusinessObjectCaching";
	public final String SAS812X1_GetBusinessObjectFromCache = "SAS812X1.GetBusinessObjectFromCache";
	public final String SAS812X1_PutBusinessObjectIntoCache = "SAS812X1.PutBusinessObjectIntoCache";
	public final String SAS812X1_GetCacheLookupValue = "SAS812X1.GetCacheLookupValue";
	public Level FINE = Level.FINE;
	public Level INFO = Level.INFO;
	public Level SEVERE = Level.SEVERE;

	@Override
	protected Logger createLogger() {
		Logger logger = Logger.getLogger(this.getClass().getName());
		// Prevents logging to system.out
		logger.setUseParentHandlers(false);
		return logger;
	}

	@Override
	protected FileHandler createFileHandler() throws IOException {
		FileHandler filehandler = new FileHandler(logLocation()
				+ "BusinessObjectCachingSAS812X1/logs/sas812x1.log", 2000000,
				20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static BusinessObjectCachingSAS812X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new BusinessObjectCachingSAS812X1Logger();
		}
		return INSTANCE;
	}
}
