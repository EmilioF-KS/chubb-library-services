package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class USMMIRetrievalLOC804X1Logger extends ICCLogger {
	// Single instance of class
	private static USMMIRetrievalLOC804X1Logger INSTANCE = new USMMIRetrievalLOC804X1Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String MEDIATION_NAME = "LocationServices";
	public final String GET_US_MMI_LOC804X1 = "LOC804X1.GetUSMMI";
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
			logLocation() + "USMMIRetrievalLOC804X1/logs/loc804x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static USMMIRetrievalLOC804X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new USMMIRetrievalLOC804X1Logger();
		}
		return INSTANCE;
	}

}