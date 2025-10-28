package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class USGLTerritoryInformationRetrievalLOC810X1Logger extends ICCLogger {
	// Single instance of class
	private static USGLTerritoryInformationRetrievalLOC810X1Logger INSTANCE = new USGLTerritoryInformationRetrievalLOC810X1Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String MEDIATION_NAME = "LocationServices";
	public final String GET_US_GL_TERRITORY_INFO_LOC810X1 = "LOC810X1.GetUSGLTerritoryInformation";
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
			logLocation() + "USGLTerritoryInformationRetrievalLOC810X1/logs/loc810x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static USGLTerritoryInformationRetrievalLOC810X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new USGLTerritoryInformationRetrievalLOC810X1Logger();
		}
		return INSTANCE;
	}

}