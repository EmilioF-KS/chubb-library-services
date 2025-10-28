package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class USControlZoneInformationRetrievalLOC808X1Logger extends ICCLogger {
	// Single instance of class
	private static USControlZoneInformationRetrievalLOC808X1Logger INSTANCE = new USControlZoneInformationRetrievalLOC808X1Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String MEDIATION_NAME = "LocationServices";
	public final String GET_US_CONTROL_ZONE__INFO_LOC808X1 = "LOC808X1.GetUSControlZoneInformation";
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
			logLocation() + "USControlZoneInformationRetrievalLOC808X1/logs/loc808x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static USControlZoneInformationRetrievalLOC808X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new USControlZoneInformationRetrievalLOC808X1Logger();
		}
		return INSTANCE;
	}

}