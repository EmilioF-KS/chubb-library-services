package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AddressStandardizationLOC2X1Logger extends ICCLogger {
	//Single instance of class
	private static AddressStandardizationLOC2X1Logger INSTANCE = null;
	public final String MODULE_NAME = "LocationServices";
	public final String LOC2X1_StandardizeUSAddress = "LOC2X1.StandardizeUSAddress";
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
			logLocation() + "AddressStandardizationLOC2X1/logs/loc2x1.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static AddressStandardizationLOC2X1Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new AddressStandardizationLOC2X1Logger();
		}
		return INSTANCE;
	}
}
