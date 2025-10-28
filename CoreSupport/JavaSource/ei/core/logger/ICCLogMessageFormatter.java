package ei.core.logger;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.MessageFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class ICCLogMessageFormatter extends Formatter {

	private static final MessageFormat messageFormat = new MessageFormat(
			"[{0,date,yyyy-MM-dd'T'HH:mm:ss.SSSZ} {1}|ThreadId {2}|{3}|{4}] {5} {6} {7}");

	private static final String lineSep = System.getProperty("line.separator");

	public ICCLogMessageFormatter() {
		super();
	}

	@Override
	public String format(LogRecord record) {
		Object[] arguments = new Object[8];
		arguments[0] = new Date(record.getMillis());
		arguments[1] = record.getLevel();
		arguments[2] = Thread.currentThread().getId();
		arguments[3] = record.getSourceClassName();
		arguments[4] = record.getSourceMethodName();
		arguments[5] = record.getMessage();
		arguments[6] = printStackTrace(record.getThrown());
		arguments[7] = lineSep;
		return messageFormat.format(arguments);

	}
	
	private String printStackTrace(Throwable thrown) {
		
		if (thrown == null)
			return "";
		
		StringWriter stringWriter = new StringWriter();
		PrintWriter printWriter = new PrintWriter(stringWriter);
		thrown.printStackTrace(printWriter);
		
		return stringWriter.toString();
		
	}
}
