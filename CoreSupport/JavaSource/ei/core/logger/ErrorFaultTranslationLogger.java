package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class ErrorFaultTranslationLogger extends ICCLogger {

	// Single instance of class
	private static ErrorFaultTranslationLogger INSTANCE = new ErrorFaultTranslationLogger();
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
			logLocation() + "logs/errorFaultTranslation.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static ErrorFaultTranslationLogger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new ErrorFaultTranslationLogger();
		}
		return INSTANCE;
	}

}
