package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AUFloodInformationRetrievalLOC805X1Logger extends ICCLogger {
//	 Single instance of class
	private static AUFloodInformationRetrievalLOC805X1Logger INSTANCE = null;
	public final String MEDIATION_NAME = "LocationServices.Mediation";
	public final String LOC805X1_GET_AU_FLOODINFORMATION = "LOC805X1.GetAUFloodInformation";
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
			logLocation() + "AUFloodInformationRetrievalLOC805X1/logs/loc805x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static AUFloodInformationRetrievalLOC805X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new AUFloodInformationRetrievalLOC805X1Logger();
		}
		return INSTANCE;
	}
}
