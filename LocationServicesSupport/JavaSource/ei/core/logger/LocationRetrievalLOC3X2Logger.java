package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LocationRetrievalLOC3X2Logger extends ICCLogger {

	// Single instance of class
	private static LocationRetrievalLOC3X2Logger INSTANCE = new LocationRetrievalLOC3X2Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String LOC3X2_GetLocation = "LOC3X2.GetLocation";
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
		FileHandler filehandler = new FileHandler(
			logLocation() + "LocationRetrievalLOC3X2/logs/loc3x2.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static LocationRetrievalLOC3X2Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new LocationRetrievalLOC3X2Logger();
		}
		return INSTANCE;
	}

}
