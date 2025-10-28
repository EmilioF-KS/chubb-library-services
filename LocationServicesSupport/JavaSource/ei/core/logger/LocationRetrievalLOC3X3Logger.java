package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LocationRetrievalLOC3X3Logger extends ICCLogger {

	// Single instance of class
	private static LocationRetrievalLOC3X3Logger INSTANCE = new LocationRetrievalLOC3X3Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String MEDIATION_NAME = "LocationServices";
	public final String GET_LOCATION = "LOC3X3.GetLocation";
	public final String GET_LOCATION_LIST = "LOC3X3.GetLocationList";
	public final String GET_LOCATION_LOC3X3B = "LOC3X3B.GetLocation";
	public final String GET_LOCATION_LIST_LOC3X3B = "LOC3X3B.GetLocationList";
	public final String GET_LOCATION_LOC3X3M = "LOC3X3M.GetLocation";
	public final String GET_LOCATION_LIST_LOC3X3M = "LOC3X3M.GetLocationList";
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
			logLocation() + "LocationRetrievalLOC3X3/logs/loc3x3.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static LocationRetrievalLOC3X3Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new LocationRetrievalLOC3X3Logger();
		}
		return INSTANCE;
	}

}
