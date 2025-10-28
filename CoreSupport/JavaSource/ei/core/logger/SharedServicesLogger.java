package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SharedServicesLogger extends ICCLogger {

	// Single instance of class
	private static SharedServicesLogger INSTANCE = new SharedServicesLogger();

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
		FileHandler filehandler = new FileHandler(logLocation()
				+ "SharedServices/logs/services.log", 2000000,
				20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static SharedServicesLogger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new SharedServicesLogger();
		}
		return INSTANCE;
	}
}
