package ei.core.endpoint;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

import javax.naming.NamingException;

import commonj.sdo.DataObject;

import ei.core.environment.Environment;
import ei.core.logger.EndpointManagerLogger;
import ei.core.properties.PropertiesManager;

/**
 * @author Anita Verniero May 15, 2008
 * 
 * amv 08.06.09  Modified for thread-safety
 *
 */
public class EndpointManager {

	private static EndpointManager INSTANCE = null;
	private static String SERVICE_IDENTIFIER_KEY = "ServiceIdentifier";
	private static String ENVIRONMENT_KEY = "Environment";
	private static String ENDPOINT_KEY = "Endpoint";
	private static String USERID_KEY = "UserId";
	private static String PASSWORD_KEY = "Password";
	private Map<String,DataObject> endpointMap = new HashMap<String, DataObject>(); //key: "CMR1X1" Value: DataObject with attributest for "http//localhost:9082//..., et.al."
	
	private synchronized static EndpointManager getInstance() {
		if (null == INSTANCE) {
			INSTANCE = new EndpointManager();
			INSTANCE.initialize();
		}
		return INSTANCE;
	}
	
	private void initialize(){
		readEndpoints();
		EndpointManagerLogger.getLogger().log(
				Level.INFO, 
				"Initialized EndpointManager", 
				this.getClass().getSimpleName(),
				Thread.currentThread().getStackTrace()[2].getMethodName());
	}
	
	private Map<String,DataObject> getEndpointMap() {
		return endpointMap;
	}
	
	/**
	 * getEnvironmentName - Static Method
	 * Invoked from various parnters to obtain JNDI environment values
	 * @throws NamingException
	 */
	public static String getServiceEndpoint(String serviceId) {
		return getMapValue(ENDPOINT_KEY, serviceId);
	}
	
	public static String getUserId(String serviceId) {
		return getMapValue(USERID_KEY, serviceId);
	 }
	
	public static String getPassword(String serviceId) {
		return getMapValue(PASSWORD_KEY, serviceId);
	}	
	
	private synchronized static String getMapValue(String mapKey, String serviceId){
		DataObject dObj = getInstance().getEndpointMap().get(serviceId);
		if (dObj != null)
			return dObj.getString(mapKey);
		else
			return null;
	}
	
	/*
	 * Cache only the mappings for this environment 
	 */
	private void readEndpoints(){
		List<DataObject> endpts = PropertiesManager.getEndpoints();
		String envName = Environment.getEnvironmentName();
		for (int x=0; x<endpts.size(); x++){
			DataObject endpointDataObj = endpts.get(x);
			if (envName.equalsIgnoreCase(endpointDataObj.getString(ENVIRONMENT_KEY))){
				endpointMap.put(
						endpointDataObj.getString(SERVICE_IDENTIFIER_KEY),
						endpointDataObj);
			}
		}
	}

}