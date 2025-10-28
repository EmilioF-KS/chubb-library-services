/**
 * $Log: EndpointRetrievalSCAClient.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.7  2015/02/04 18:54:22  p6248a3
 * Refactoring of CoreSupport classes
 *
 * Revision 1.1  2015/02/04 16:56:32  p62482j
 * 2015-02-04_Q58507 - WR 4506_LossControl_Rel3_DataPower_MPeters
 *
 * Revision 1.5  2014/05/23 12:50:05  p6248a3
 * Add methods to support disabling a service based on Parameter instance
 *
 * Revision 1.4  2014/05/15 19:14:33  p6248a3
 * Add methods to support disabling a service based on Parameter instance
 *
 * Revision 1.3  2014/05/15 18:00:10  p6248a3
 * Add methods to support disabling a service based on Parameter instance
 *
 * Revision 1.2  2014/05/12 20:03:28  p6248a3
 * Add methods to support disabling a service based on Parameter instance
 *
 * Revision 1.1  2013/01/26 16:41:19  p6248a3
 * Support rewrite of EndpointRetrievalSAS809X1
 *
 */
package ei.core.endpoint.caching;

import java.util.List;
import java.util.logging.Level;

import com.chubb.util.Jndi;
import com.ibm.websphere.bo.BOFactory;
import com.ibm.websphere.sca.Service;
import com.ibm.websphere.sca.ServiceManager;
import com.ibm.websphere.sca.scdl.OperationType;
import commonj.sdo.DataObject;

import ei.core.logger.EndpointRetrievalClientLogger;

public class EndpointRetrievalSCAClient {
	private static BOFactory factory = (BOFactory) new ServiceManager().locateService("com/ibm/websphere/bo/BOFactory");
	private static String environment = Jndi.getChubbLevel();
	/**
	 * 
	 * @param serviceId
	 * Defaults to HTTP, no variation, current environment
	 * @return endpointURL String
	 */
	public static String getServiceEndpoint(String serviceId) {
		return getServiceEndpoint(serviceId, "HTTP", "", environment);
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * Defaults to no variation, current environment
	 * @return endpointURL String
	 */
	public static String getServiceEndpoint(String serviceId, String protocol) {
		return getServiceEndpoint(serviceId, protocol, "", environment);
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * Defaults to current environment
	 * @return endpointURL String
	 */
	public static String getServiceEndpoint(String serviceId, String protocol, String version) {
		return getServiceEndpoint(serviceId, protocol, version, environment);
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * @param environment
	 * @return endpointURL String
	 */
	public static String getServiceEndpoint(String serviceId, String protocol, String version, String environment) {
		String endpoint = "";
		DataObject endpointInformationBo = getServiceEndpointInformation(serviceId, protocol, version, environment);;
		if (endpointInformationBo != null) {
			endpoint = endpointInformationBo.getString("EndpointURL");
		}
		return endpoint;
	}
	/**
	 * 
	 * @param serviceId
	 * Defaults to HTTP, no variation, current environment
	 * @return EndpointInformation DataObject
	 */
	public static DataObject getServiceEndpointInformation(String serviceId) {
		return getServiceEndpointInformation(serviceId, "HTTP", "", environment);
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * Defaults to no variation, current environment
	 * @return EndpointInformation DataObject
	 */
	public static DataObject getServiceEndpointInformation(String serviceId, String protocol) {
		return getServiceEndpointInformation(serviceId, protocol, "", environment);
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * Defaults to current environment
	 * @return EndpointInformation DataObject
	 */
	public static DataObject getServiceEndpointInformation(String serviceId, String protocol, String version) {
		return getServiceEndpointInformation(serviceId, protocol, version, environment);
	}
	/**
	 * 
	 * @param serviceId
	 * @param protocol
	 * @param version
	 * @param environment
	 * @return EndpointInformation DataObject
	 */
	public static DataObject getServiceEndpointInformation(String serviceId, String protocol, String version, String environment) {
		DataObject getEndpointListBo = null;
		DataObject getEndpointListRequestBo = null;
		DataObject serviceInformationBo = null;
		DataObject getEndpointListResponseBo = null;
		DataObject getEndpointListReplyBo = null;
		DataObject endpointInformationBo = null;
		OperationType getEndpointListOperation = null;
		ServiceManager serviceManager = null;
		Service service = null;
		try {
			serviceManager = new ServiceManager();
			service = (Service)serviceManager.locateService("EndpointRetrievalSAS809X1Partner");				
			getEndpointListOperation = service.getReference().getOperationType("GetEndpointList");
			getEndpointListBo = factory.createByType(getEndpointListOperation.getInputType());
			getEndpointListBo.setString("SystemId", "C4");
			getEndpointListBo.setString("UserId", "ITICC");
			getEndpointListRequestBo = factory.createByType(getEndpointListOperation.getInputType().getProperty("GetEndpointListRequest").getType());
			getEndpointListBo.set("GetEndpointListRequest", getEndpointListRequestBo);				
			serviceInformationBo = factory.createByType(getEndpointListRequestBo.getType().getProperty("ServiceInformation").getType());
			serviceInformationBo.setString("ServiceInterfaceName", serviceId);
			serviceInformationBo.setString("TransportProtocol", protocol);
			serviceInformationBo.setString("ServiceVersionNumber", version);
			serviceInformationBo.setString("EnvironmentName", environment);
			getEndpointListRequestBo.getList("ServiceInformation").add(serviceInformationBo);
			getEndpointListResponseBo = (DataObject)service.invoke("GetEndpointList", getEndpointListBo);
			getEndpointListReplyBo = getEndpointListResponseBo.getDataObject("GetEndpointListReply");
			int size = getEndpointListReplyBo.getList("EndpointInformation").size();
			if (size > 0) {
				endpointInformationBo = (DataObject)getEndpointListReplyBo.getList("EndpointInformation").get(0);
			}
		} catch (Exception e) {
			EndpointRetrievalClientLogger.getLogger().log(Level.SEVERE, 
					"Exception retrieving endpoint: " + e.getMessage(), EndpointRetrievalSCAClient.class.getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName());
		}
		return endpointInformationBo;
	}
	/**
	 * 
	 * @param EndpointInformation DataObject
	 * @param parameterName String
	 * @param parameterValue String
	 * Answers if the EndpointInformation Parameter list has a specific Parameter name/value pair
	 * @return boolean
	 */
	public static boolean assertParameterValue(DataObject endpointInformation, String parameterName, String parameterValue) {
		if (endpointInformation == null) return false;
		List<DataObject> parameterList = endpointInformation.getList("Parameter");
		for (DataObject parameter : parameterList) {
			String name = parameter.getString("Name");
			if (parameterName.equalsIgnoreCase(name)) {
				String value = (String)parameter.get(0);
				if (parameterValue.equalsIgnoreCase(value)) return true;
			}
		}
		return false;
	}
	/**
	 * 
	 * @param EndpointInformation DataObject
	 * Answers if the service has been disabled by checking Parameter list
	 * @return boolean
	 */
	public static boolean isServiceDisabled(DataObject endpointInformation) {
		return assertParameterValue(endpointInformation, "ServiceAvailableIndicator", "false");
	}
	/**
	 * @return String "EICS0002"
	 */
	public static String getServiceDisabledCode() {
		return "EICS0002";
	}
	/**
	 * @return String "The service is unavailable for processing at this time.  Please resubmit later."
	 */
	public static String getServiceDisabledDescription() {
		return "The service is unavailable for processing at this time.  Please resubmit later.";
	}
	/**
	 * @return String "The service is unavailable for processing at this time.  Please resubmit later."
	 */
	public static DataObject getServiceDisabledStatusInformation(String errorSourceIdentifier) {
		DataObject error = factory.create("http://ei/core/error","Error");
		error.setString("ErrorCode", getServiceDisabledCode());
		error.setString("ErrorDescription", getServiceDisabledDescription());
		error.setString("ErrorSeverityLevel", "I");
		error.setString("ErrorSourceIdentifier", errorSourceIdentifier);
		DataObject statusInformation = factory.create("http://ei/core/status_informationx1","StatusInformation");
		statusInformation.setString("StatusCode", "E");
		statusInformation.getList("Error").add(error);
		return statusInformation;
	}
}
