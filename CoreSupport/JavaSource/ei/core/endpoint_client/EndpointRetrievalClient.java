/**
 * $Log: EndpointRetrievalClient.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.4  2011/02/10 23:06:06  p6248a3
 * Support ICCLogger file lock reduction effort
 *
 * Revision 1.3  2010/01/06 13:24:06  p6248a3
 * Add overloaded method
 *
 * Revision 1.2  2009/11/09 20:07:38  p6248a3
 * Added new method
 *
 */
package ei.core.endpoint_client;

import java.util.logging.Level;

import ei.core.endpoint_information.EndpointInformation;
import ei.core.logger.EndpointRetrievalClientLogger;

public class EndpointRetrievalClient {
	/**
	 * 
	 * @param serviceId
	 * @return
	 */
	public static String getServiceEndpoint(String serviceId) {
		return getServiceEndpoint(serviceId, "HTTP");
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @return
	 */
	public static String getServiceEndpoint(String serviceId, String protocol) {
		return getServiceEndpoint(serviceId, protocol, "");
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * @return
	 */
	public static String getServiceEndpoint(String serviceId, String protocol, String version) {
		String endpoint = "";
		EndpointRetriever epr = new EndpointRetriever("D4", "ITICC");
		try {
			EndpointInformation endpointInformation = epr.retrieveEndpoint(serviceId, protocol, version);
			endpoint = endpointInformation.getEndpointURL();
		} catch (Exception e) {
			EndpointRetrievalClientLogger.getLogger().log(Level.SEVERE, 
					"Exception retrieving endpoint: " + e.getMessage(), "EndpointRetrievalClient", "getServiceEndpoint");
		}
		return endpoint;
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * @param environment
	 * @return
	 */
	public static String getServiceEndpoint(String serviceId, String protocol, String version, String environment) {
		String endpoint = "";
		EndpointRetriever epr = new EndpointRetriever("D4", "ITICC");
		try {
			EndpointInformation endpointInformation = epr.retrieveEndpoint(serviceId, protocol, version, environment);
			endpoint = endpointInformation.getEndpointURL();
		} catch (Exception e) {
			EndpointRetrievalClientLogger.getLogger().log(Level.SEVERE, 
					"Exception retrieving endpoint: " + e.getMessage(), "EndpointRetrievalClient", "getServiceEndpoint");
		}
		return endpoint;
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * @return
	 */
	public static EndpointInformation getServiceEndpointInformation(String serviceId, String protocol, String version) {
		EndpointInformation endpointInformation = null;
		EndpointRetriever epr = new EndpointRetriever("D4", "ITICC");
		try {
			endpointInformation = epr.retrieveEndpoint(serviceId, protocol, version);
		} catch (Exception e) {
			EndpointRetrievalClientLogger.getLogger().log(Level.SEVERE, 
					"Exception retrieving endpoint: " + e.getMessage(), "EndpointRetrievalClient", "getServiceEndpoint");
		}
		return endpointInformation;
	}
}
