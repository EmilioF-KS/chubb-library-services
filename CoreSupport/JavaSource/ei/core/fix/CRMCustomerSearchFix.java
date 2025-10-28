package ei.core.fix;

import java.util.List;

import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import com.ibm.wsspi.sibx.mediation.MediationBusinessException;
import com.ibm.wsspi.sibx.mediation.MediationConfigurationException;
import commonj.sdo.DataObject;

/**
 * WebSphere ESB Mediation Custom Mediation Support Class Fix Customer Search empty response
 * 
 * Used in result mediation to handle case when no customer is found and no result was returned by CSF.
 * 
 * @author NPGM019 Gary Gershon
 * 
 * @date March 9, 2008
 */

public class CRMCustomerSearchFix {
	
	private static CRMCustomerSearchFix INSTANCE = new CRMCustomerSearchFix();
	
	/**
	 * Analyze Header - Static Method
	 * Invoked from Custom Mediation for response messages containing Chubb Header
	 * @param smo ServiceMessageObject
	 * @throws MediationConfigurationException
	 * @throws MediationBusinessException
	 */
	public static void analyzeHeader(ServiceMessageObject smo) {
		 
		INSTANCE.analyzeSmo(smo);
	 }
	
	/**
	 * Analyze SMO
	 * @param smo ServiceMessageObject
	 */
	public void analyzeSmo(ServiceMessageObject smo) {
		DataObject body = (DataObject)smo.get("/body");
		analyzeBody(body);
	}
	
	/**
	 * Analyze Body of SMO, which is the response message
	 * @param body DataObject
	 */
	public void analyzeBody(DataObject body) {
		
		// The body is  the /body element which is a duplicately-named parent of the actual response
		List properties = body.getInstanceProperties();
		if (properties.isEmpty()) {
			// Create missing children of body
//			DataObject response = body.createDataObject("NameSearchByAllPrimaryNamesResponse");
			
		}

	}
}
		
