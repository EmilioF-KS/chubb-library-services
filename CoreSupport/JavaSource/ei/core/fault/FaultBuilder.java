/*
 * $Log: FaultBuilder.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.7  2011/02/10 23:06:06  p6248a3
 * Support ICCLogger file lock reduction effort
 *
 * Revision 1.6  2009/05/14 15:39:03  p625002
 * Cuesta - for Creating Simple Faults Visually
 *
 * Revision 1.5  2008/12/11 20:16:21  p62211f
 * WR21687 - EC - CSI ARP II - Add helper method
 *
 * Revision 1.4  2008/11/25 17:17:09  p62240b
 * Refactored extraction of soap fault string for use with jdbc adapter errors that are returned as strings instead of xml soap faults
 *
 * Revision 1.3  2008/11/19 21:46:09  p62211f
 * EC - Add CVS Log tag
 *
 */
package ei.core.fault;

import java.util.logging.Level;

import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import commonj.sdo.DataObject;
import ei.core.logger.FaultBuilderLogger;


/**
 * <pre>
 * FaultBuilder
 * 
 * As of November 2008, there is an unresolved issue with WESB in that WESB does not provide an API or other mechanism to return
 * a standard unmodelled SOAP Fault to the service consumer.  Until that issue is resolved (by IBM), the work-around is to 
 * return a modelled fault (i.e. a fault that is defined in the interface) to the consumer.  This class provides helper methods to 
 * create a modelled fault (SimpleFault).
 * 
 * @author p62211f
 * </pre>
 */

public class FaultBuilder {
	
	//Single instance of class
	private static FaultBuilder INSTANCE;	
	
	/**
	 * <pre>
	 * getFaultBuilder
	 * 
	 * This method will return the single instance of FaultBuilder.
	 * 
	 * @return FaultBuilder
	 * </pre>
	 */	
	public static synchronized FaultBuilder getFaultBuilder() {
		if (null == INSTANCE) {
			INSTANCE = new FaultBuilder();
		}
		return INSTANCE;
	}
	
	/**
	 * <pre>
	 * Private constructor method
	 * </pre>
	 */	
	private FaultBuilder(){
		//private constructor
	}
	
	/**
	 * <pre>
	 * clone
	 * 
	 * Override super class behavior to prevent more than one instance.
	 * </pre>
	 */	
	public Object clone() throws CloneNotSupportedException {
		throw new CloneNotSupportedException();
	}
	
	/*
	 * Extract the failure string from the smo context and return it
	 */
	public String getBasicFaultString(ServiceMessageObject smo) {
		return smo.getContext().getFailInfo().getFailureString();	
	}
	/**
	 * <pre>
	 * getFaultString
	 * 
	 * This method will extract a SOAP fault from the smo parameter and return its faultstring.
	 * If an exception occurs during processing, the exception message will be returned.
	 * 
	 * @param smo ServiceMessageObject
	 * @return String
	 * </pre>
	 */	
	public String getFaultString(ServiceMessageObject smo) {
		
		//Get a DocumentBuilder
		javax.xml.parsers.DocumentBuilderFactory factory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
		javax.xml.parsers.DocumentBuilder builder = null;
		try {
			builder = factory.newDocumentBuilder();
		} catch (Exception e){
			FaultBuilderLogger logger = FaultBuilderLogger.getLogger();
			String exceptionMessage = "Exception caught while trying to create DocumentBuilder: " + e.getMessage();			
			logger.log(Level.WARNING, exceptionMessage, this.getClass().getName(), "getFaultString");
			return exceptionMessage;
		}
		
		//Get the SOAP fault from the smo and create an XML Document from it 
		String soapFault = getBasicFaultString(smo);
		java.io.ByteArrayInputStream inputStream = new java.io.ByteArrayInputStream(soapFault.getBytes());
		org.w3c.dom.Document document = null;
		try {    
			document = builder.parse(inputStream);
		} catch (Exception e) {
			FaultBuilderLogger logger = FaultBuilderLogger.getLogger();
			String exceptionMessage = "Exception caught while trying to parse byte array input stream: " + e.getMessage();			
			logger.log(Level.WARNING, exceptionMessage, this.getClass().getName(), "getFaultString");
			return exceptionMessage;
		}
		
		//Get faultstring 
		return document.getElementsByTagName("faultstring").item(0).getChildNodes().item(0).getNodeValue();
	}
	
	/**
	 * <pre>
	 * buildSimpleFault
	 * 
	 * This method will create a ServiceMessageObject using the messageNamespace and messageName parameters and to its
	 * body add a SimpleFault.  The SimpleFault's FaultMessageText will be valued to whatever is passed in the 
	 * parameter messageText. 
	 * 
	 * @param messageNamespace String
	 * @param messageName String
	 * @param messageText String
	 * @return ServiceMessageObject smo
	 * </pre>
	 */	
	public ServiceMessageObject buildSimpleFaultUsingMessageText(String messageNamespace, String messageName, String messageText) {
			
		//Create a SimpleFaultReplyMsg
		javax.xml.namespace.QName qName = new javax.xml.namespace.QName(messageNamespace, messageName);		
		com.ibm.websphere.sibx.smobo.ServiceMessageObjectFactory smoFactory = com.ibm.websphere.sibx.smobo.ServiceMessageObjectFactory.eINSTANCE; 
		com.ibm.websphere.sibx.smobo.ServiceMessageObject smo = smoFactory.createServiceMessageObject(qName);
					
		//Create a SimpleFault
		com.ibm.websphere.bo.BOFactory boFactory = (com.ibm.websphere.bo.BOFactory)com.ibm.websphere.sca.ServiceManager.INSTANCE.locateService("com/ibm/websphere/bo/BOFactory");
		commonj.sdo.DataObject simpleFault = boFactory.create("http://ei/core/simplefault","SimpleFault");
		
		//Set the fault's message text
		simpleFault.setString("FaultMessageText", messageText);
					
		//Attach the SimpleFault to the response SMO
		commonj.sdo.DataObject body = (commonj.sdo.DataObject)smo.getBody();
		body.setDataObject("SimpleFaultReply", simpleFault);
		
		return smo;
	}
	
	/**
	 * <pre>
	 * buildSimpleFault
	 * 
	 * This method will create a SimpleFault from a SOAP fault and return it in a smo created using the parameters
	 * messageNamespace and messageName.  The value in the SOAP fault's faultstring is used in the SimpleFault's 
	 * FaultMessageText. 
	 * 
	 * @param smo ServiceMessageObject
	 * @param messageNamespace String
	 * @param messageName String
	 * @return ServiceMessageObject responseSMO
	 * </pre>
	 */	
	public ServiceMessageObject buildSimpleFault(ServiceMessageObject smo, String messageNamespace, String messageName) {
		
		String faultString = getFaultString(smo);
		ServiceMessageObject responseSMO = buildSimpleFaultUsingMessageText(messageNamespace, messageName, faultString);
		return responseSMO;
		
	}
	
	public ServiceMessageObject buildSimpleFaultMinusFirst37(ServiceMessageObject smo, String messageNamespace, String messageName) {
		
		String faultString = getFaultString(smo);
		if (faultString.startsWith("java.rmi.RemoteException")){
			//Remove "java.rmi.RemoteException" as well as the 10 character error code that prefaces
			//the actual text we're interested in
			faultString = faultString.substring(37);
		}

		ServiceMessageObject responseSMO = buildSimpleFaultUsingMessageText(messageNamespace, messageName, faultString);
		return responseSMO;
		
	}
	
	/**
	 * <pre>
	 * createSimpleFaultAsDataObject
	 * 
	 * This method will create and return a SimpleFault as a DataObject.
	 * 
	 * @return DataObject simpleFault
	 * </pre>
	 */	
	public DataObject createSimpleFaultAsDataObject() {
		
		//Create a SimpleFault
		com.ibm.websphere.bo.BOFactory boFactory = (com.ibm.websphere.bo.BOFactory)com.ibm.websphere.sca.ServiceManager.INSTANCE.locateService("com/ibm/websphere/bo/BOFactory");
		commonj.sdo.DataObject simpleFault = boFactory.create("http://ei/core/simplefault","SimpleFault");
		return simpleFault;
		
	}	
	
}
