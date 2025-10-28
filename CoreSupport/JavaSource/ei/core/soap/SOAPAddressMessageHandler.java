package ei.core.soap;



import java.util.Set;


import javax.xml.namespace.QName;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPEnvelope;

import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.SOAPMessage;
import javax.xml.ws.handler.MessageContext;
import javax.xml.ws.handler.soap.SOAPHandler;
import javax.xml.ws.handler.soap.SOAPMessageContext;


public class SOAPAddressMessageHandler implements	SOAPHandler<SOAPMessageContext>{
	@Override
	public Set<QName> getHeaders() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void close(MessageContext context) {
		// TODO Auto-generated method stub

	}

	@Override
	public boolean handleFault(SOAPMessageContext context) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean handleMessage(SOAPMessageContext context) {
		// TODO Auto-generated method stub
		Boolean isRequest = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);


		if (isRequest) {

			// SOAPMessage message = smc.getMessage();

			try {
				//    SOAPFactory soapFactory = SOAPFactory.newInstance();
				SOAPMessage soapMsg = context.getMessage();
				SOAPEnvelope soapEnv = soapMsg.getSOAPPart().getEnvelope();
				SOAPHeader soapHeader = soapEnv.getHeader();

				//if no header, add one
				if (soapHeader == null){
					soapHeader = soapEnv.addHeader();
				}

				//Add the "Action" element to the SOAP Header.  
				QName qname = new QName("http://www.w3.org/2005/08/addressing", "Action");
				SOAPHeaderElement soapHeaderElement = soapHeader.addHeaderElement(qname);

				SOAPBody soapBody = soapEnv.getBody();

				String operationName = soapBody.getChildNodes().item(0).getLocalName();
				if(operationName != null){
					soapHeaderElement.addTextNode(operationName);
				}else {

				}

				//Add the "To" element to the SOAP Header.
				SOAPHeaderElement soapHeaderElement2 = soapHeader.addHeaderElement(new QName("http://www.w3.org/2005/08/addressing", "To"));        
				String endpoint = (String)context.get("javax.xml.ws.service.endpoint.address");
				if(endpoint != null){
					soapHeaderElement2.addTextNode(endpoint);
				}
				soapMsg.saveChanges();


			} catch (Exception e) {
				e.printStackTrace();
			}

		} 
		return true;
	}




}
