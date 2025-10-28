package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LocationRetrievalLOC3X4Logger extends ICCLogger {

	// Single instance of class
	private static LocationRetrievalLOC3X4Logger INSTANCE = new LocationRetrievalLOC3X4Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String MEDIATION_NAME = "LocationServices";
	public final String GET_LOCATION = "LOC3X4.GetLocation";
	public final String GET_LOCATION_LIST = "LOC3X4.GetLocationList";
	public final String GET_LOCATION_LOC3X4B = "LOC3X4B.GetLocation";
	public final String GET_LOCATION_LIST_LOC3X4B = "LOC3X4B.GetLocationList";
	public final String GET_LOCATION_LOC3X4M = "LOC3X4M.GetLocation";
	public final String GET_LOCATION_LIST_LOC3X4M = "LOC3X4M.GetLocationList";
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
			logLocation() + "LocationRetrievalLOC3X4/logs/loc3x4.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static LocationRetrievalLOC3X4Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new LocationRetrievalLOC3X4Logger();
		}
		return INSTANCE;
	}

}
