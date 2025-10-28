package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class FirstFieldFunctionSelectorLogger extends ICCLogger {

	// Single instance of class
	private static FirstFieldFunctionSelectorLogger INSTANCE = new FirstFieldFunctionSelectorLogger();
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
			logLocation() + "logs/firstFieldFunctionSelector.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static FirstFieldFunctionSelectorLogger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new FirstFieldFunctionSelectorLogger();
		}
		return INSTANCE;
	}

}
