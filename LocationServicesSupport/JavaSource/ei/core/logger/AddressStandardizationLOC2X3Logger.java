package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AddressStandardizationLOC2X3Logger extends ICCLogger {
//	 Single instance of class
	private static AddressStandardizationLOC2X3Logger INSTANCE = null;
	public final String MEDIATION_NAME = "LocationServicesLOC2X3Mediation";
	public final String MEDIATION_NAME_M = "LocationServicesLOC2X3MMediation";
	public final String PROCESS_NAME = "LocationServicesLOC2X3Process";
	public final String LOC2X3_STANDARDIZE_ADDRESS_LIST = "LOC2X3.StandardizeAddressList2X3";
	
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
			logLocation() + "AddressStandardizationLOC2X3/logs/loc2x3.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static AddressStandardizationLOC2X3Logger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new AddressStandardizationLOC2X3Logger();
		}
		return INSTANCE;
	}
}
