package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AddressStandardizationLOC2X2Logger extends ICCLogger {
//	 Single instance of class
	private static AddressStandardizationLOC2X2Logger INSTANCE = null;
	public final String MEDIATION_NAME = "LocationServices";
	public final String LOC2X2_STANDARDIZE_US_ADDRESS = "LOC2X2.StandardizeUSAddress2X2";
	public final String LOC2X2_STANDARDIZE_OSUS_ADDRESS = "LOC2X2.StandardizeOSUSAddress2X2";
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
			logLocation() + "AddressStandardizationLOC2X2/logs/loc2x2.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static AddressStandardizationLOC2X2Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new AddressStandardizationLOC2X2Logger();
		}
		return INSTANCE;
	}
}
