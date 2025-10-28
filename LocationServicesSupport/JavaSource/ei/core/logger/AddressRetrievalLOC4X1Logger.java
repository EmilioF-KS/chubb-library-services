package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AddressRetrievalLOC4X1Logger extends ICCLogger {

	// Single instance of class
	private static AddressRetrievalLOC4X1Logger INSTANCE = new AddressRetrievalLOC4X1Logger();
	public final String MODULE_NAME = "LocationServices";
	public final String LOC4X1_GetAddressList = "LOC4X1.GetAddressList";
	public final String LOC803X1_GetUKAddressList = "LOC803X1.GetUKAddressList";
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
			logLocation() + "AddressRetrievalLOC4X1/logs/loc4X1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static AddressRetrievalLOC4X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new AddressRetrievalLOC4X1Logger();
		}
		return INSTANCE;
	}

}
