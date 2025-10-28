package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class EndpointRetrievalClientLogger extends ICCLogger {

	// Single instance of class
	private static EndpointRetrievalClientLogger INSTANCE = new EndpointRetrievalClientLogger();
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
			logLocation() + "logs/endpointRetrievalClient.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static EndpointRetrievalClientLogger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new EndpointRetrievalClientLogger();
		}
		return INSTANCE;
	}

}
