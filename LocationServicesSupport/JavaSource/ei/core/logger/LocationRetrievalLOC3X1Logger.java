package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LocationRetrievalLOC3X1Logger extends ICCLogger {

	// Single instance of class
	private static LocationRetrievalLOC3X1Logger INSTANCE = new LocationRetrievalLOC3X1Logger();
	public final String MEDIATION_NAME = "LocationServices";
	public final String MODULE_NAME = "LocationServices";
	public final String GET_LOCATION_LIST = "LOC3X1.GetLocationList";
	public final String GET_LOCATION_WITH_TAXING_JURISDICTION = "LOC3X1.GetLocationWithTaxingJurisdictions";
	public final String GET_LOCATION_LIST_LOC3X1B = "LOC3X1B.GetLocationList3X1B";
	public final String GET_LOCATION_WITH_TAXING_JURISDICTION_LOC3X1B = "LOC3X1B.GetLocationWithTaxingJurisdictions3X1B";
	public final String GET_LOCATION_LIST_LOC3X1M = "LOC3X1M.GetLocationList3X1M";
	public final String GET_LOCATION_WITH_TAXING_JURISDICTION_LOC3X1M = "LOC3X1M.GetLocationWithTaxingJurisdictions3X1M";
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
			logLocation() + "LocationRetrievalLOC3X1/logs/loc3x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static LocationRetrievalLOC3X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new LocationRetrievalLOC3X1Logger();
		}
		return INSTANCE;
	}

}
