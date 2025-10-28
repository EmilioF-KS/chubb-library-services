package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UKFloodInformationRetrievalLOC802X1Logger extends ICCLogger {
//	 Single instance of class
	private static UKFloodInformationRetrievalLOC802X1Logger INSTANCE = null;
	public final String MEDIATION_NAME = "LocationServices";
	public final String LOC802X1_GET_UK_FLOODINFORMATION = "LOC802X1.GetUKFloodInformation";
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
			logLocation() + "UKFloodInformationRetrievalLOC802X1/logs/loc802x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static UKFloodInformationRetrievalLOC802X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new UKFloodInformationRetrievalLOC802X1Logger();
		}
		return INSTANCE;
	}
}
