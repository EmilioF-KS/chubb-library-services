package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class USFloodInformationRetrievalLOC807X1Logger extends ICCLogger {
	// Single instance of class
	private static USFloodInformationRetrievalLOC807X1Logger INSTANCE = new USFloodInformationRetrievalLOC807X1Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String MEDIATION_NAME = "LocationServices";
	public final String GET_US_FLOOD_INFO_LOC807X1 = "LOC807X1.GetUSFloodInformation";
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
			logLocation() + "USFloodInformationRetrievalLOC807X1/logs/loc807x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static USFloodInformationRetrievalLOC807X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new USFloodInformationRetrievalLOC807X1Logger();
		}
		return INSTANCE;
	}

}