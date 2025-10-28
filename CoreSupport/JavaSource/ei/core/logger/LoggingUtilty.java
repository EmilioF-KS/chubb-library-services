package ei.core.logger;

import java.lang.reflect.Method;

public class LoggingUtilty {
	
	/**
	 * <pre>
	 * getLogger
	 * 
	 * This method will return the single instance of the logger specified by the parameter "loggerClassName".
	 * The class represented by "loggerClassName" must implement a static method called "getLogger" that
	 * accepts no parameters.  No exceptions are caught and handled by this method; all are thrown.
	 * 
	 * @param loggerName String
	 * @return Object logger
	 * </pre>
	 */
	public static Object getLogger(String loggerClassName) throws Exception{
		Method method = null;
		Class c = Class.forName(loggerClassName);
		Class arguments[] = new Class[]{};
		method = c.getMethod("getLogger", arguments);
		Object logger = null;
		logger = method.invoke(null, (Object[])arguments);
		return logger;
	}

}
