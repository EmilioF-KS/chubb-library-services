package ei.core.logger;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

public class SourceTranslationLogger extends ICCLogger {

	// Single instance of class
	private static SourceTranslationLogger INSTANCE = new SourceTranslationLogger();
	@Override
	protected Logger createLogger() {
		Logger logger = Logger.getLogger(this.getClass().getName());
		// Prevents logging to system.out
		logger.setUseParentHandlers(false);
		return logger;
	}

	@Override
	protected FileHandler createFileHandler() throws IOException {
		if (logger.getHandlers().length > 0) {
			return (FileHandler) logger.getHandlers()[0];
		}
		FileHandler filehandler = new FileHandler(
			logLocation() + "logs/sourceTranslation.log", 2000000, 20);
		filehandler.setFormatter(new ICCLogMessageFormatter());
		return filehandler;
	}

	public static SourceTranslationLogger getLogger() {
		if (null == INSTANCE) {
			INSTANCE = new SourceTranslationLogger();
		}
		return INSTANCE;
	}

}
