/**
 * ##[lineageStampBegin]##
 * ##[generatedBy:/CoreLibrary/AccessManagerSAS805X1/AccessManagerSAS805X1.wsdl]##
 * ##[lineageStampEnd]##
 */
package ei.core.access_manager_sas805x1;

import commonj.sdo.DataObject;

import com.ibm.websphere.sca.ServiceBusinessException;

/**
 * @generated (com.ibm.wbit.java.core)
 * An interface used for enabling a static programming model for the service. 
 * The methods provide synchronous invocations of the service operations.
 */
public interface AccessManagerSAS805X1 {
	public static final String PORTTYPE_NAME = "{http://ei/core/access_manager_sas805x1}AccessManagerSAS805X1";

	/**
	 * @generated (com.ibm.wbit.java.core)
	 * The "GetCredentials" operation on WSDL port "ns2:AccessManagerSAS805X1"
	 */
	public DataObject GetCredentials(String environmentName, String systemId,
			String applicationId) throws ServiceBusinessException;

}
