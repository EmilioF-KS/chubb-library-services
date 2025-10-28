package ei.core.body;

import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import com.ibm.wsspi.sibx.mediation.MediationBusinessException;
import com.ibm.wsspi.sibx.mediation.MediationConfigurationException;
import commonj.sdo.DataObject;


public class BodyAnalyzer {
private static BodyAnalyzer INSTANCE = new BodyAnalyzer();
	
	/**
	 * Analyze Header - Static Method
	 * Invoked from Custom Mediation for response messages containing Chubb Header
	 * @param smo ServiceMessageObject
	 * @throws MediationConfigurationException
	 * @throws MediationBusinessException
	 */
	public static void analyzeBody(ServiceMessageObject smo) {
		
		INSTANCE.analyzeSmo(smo);
	 }
	
	/**
	 * Analyze SMO
	 * @param smo ServiceMessageObject
	 * If the smo does not contain a /body, a RuntimeException is thrown with a 
	 * ClassCastException message.  Catch the runtime error and provide this info.
	 */
	public void analyzeSmo(ServiceMessageObject smo){
		
		DataObject body=null;
		try {
			body = (DataObject)smo.getDataObject("context");
			
			}
		catch (Exception ex){
			System.out.println("Exception caught in analyzeSmo method of BodyAnalyzer: " + ex + ex.getMessage());
			throw new RuntimeException("ServiceMessageObject does not contain a properly formed /body");
		}
		
		//analyzeBodyContents(body);
		DataObject fault = body.getDataObject("failInfo");
		String faultString = fault.getString("failureString");
		
		
		int pos = faultString.indexOf("RemoteException");
		
		int pos2 = faultString.indexOf("</faultstring");
		
		String sub = faultString.substring( pos, pos2 );
		System.out.println(sub);
		
		String messageDesc = sub.substring(43);
		System.out.println(messageDesc);
		String messageNum = sub.substring(20, 26);
		System.out.println(messageNum);
		String messageSev = sub.substring(26,27);
		System.out.println(messageSev);
		com.ibm.websphere.bo.BOFactory factory = (com.ibm.websphere.bo.BOFactory) new com.ibm.websphere.sca.ServiceManager().locateService("com/ibm/websphere/bo/BOFactory");
		DataObject CP01P1MSGREPLY = factory.create("http://ei/corporate/cp01p1msgreply", "CP01P1MSGREPLY");
		System.out.println("Built reply");
		CP01P1MSGREPLY.setString("CP01P1_ERR_CODE", messageNum);
		CP01P1MSGREPLY.setString("CP01P1_ERR_SVRTY_LVL_CODE", messageSev);
		CP01P1MSGREPLY.setString("CP01P1_ERR_DESC", messageDesc);
		
		smo.setBody(CP01P1MSGREPLY);
		
		
	}
	public void analyzeBodyContents(DataObject body){
		
		
		DataObject fault = body.getDataObject("failInfo");
		String faultString = fault.getString("failureString");
		
		
		int pos = faultString.indexOf("RemoteException");
		
		int pos2 = faultString.indexOf("</faultstring");
		
		String sub = faultString.substring( pos, pos2 );
		System.out.println(sub);
		
		//String faultString = fault.getString("faultString");
		//System.out.println(faultString);
		//StringTokenizer st = new StringTokenizer(faultString, "Code:");
		//while(st.hasMoreTokens()){
		//	String message = st.nextToken();
		//	System.out.println(message + "message received");
		//	parseMessage(message);
		//}
	//com.ibm.websphere.bo.BOFactory factory = (com.ibm.websphere.bo.BOFactory) new com.ibm.websphere.sca.ServiceManager().locateService("com/ibm/websphere/bo/BOFactory");
	//factory.createByElement("", "handleMessage");
	
	}
	public void parseMessage(String message){
		String appName = message.substring(17,3);
		String messageNum = message.substring(20,6);
		String messageSev = message.substring(26,1);
		com.ibm.websphere.bo.BOFactory factory = (com.ibm.websphere.bo.BOFactory) new com.ibm.websphere.sca.ServiceManager().locateService("com/ibm/websphere/bo/BOFactory");
		DataObject CP01P1MSGREPLY = factory.create("http://ei/corporate/cp01p1msgreply", "CP01P1MSGREPLY");
		CP01P1MSGREPLY.setString("CP01P1_ERR_CODE", messageNum);
		CP01P1MSGREPLY.setString("CP01P1_ERR_SVRTY_LVL_CODE", messageSev);
		CP01P1MSGREPLY.setString("CP01P1_ERR_DESC", appName);
		
	}
}
