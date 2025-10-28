package ei.core.header;

import java.util.List;

import com.ibm.websphere.http.headers.HTTPHeader;
import com.ibm.websphere.http.headers.HeadersFactory;
import com.ibm.websphere.sibx.smobo.HTTPHeaderType;
import com.ibm.websphere.sibx.smobo.ServiceMessageObject;
import com.ibm.websphere.sibx.smobo.ServiceMessageObjectFactory;
import commonj.sdo.DataObject;

public class HttpHeaderUtility {
	
	// Single instance of class
	private static HttpHeaderUtility INSTANCE = new HttpHeaderUtility();
	
	public static void createBasicAuthHeader(ServiceMessageObject smo, String encodedUsernamePassword){
		HTTPHeaderType httpHeaderType = smo.getHeaders().getHTTPHeader();
		
		if (httpHeaderType == null){
			httpHeaderType = ServiceMessageObjectFactory.eINSTANCE.createHTTPHeaderType();
			smo.getHeaders().setHTTPHeader(httpHeaderType);
		}
		
		List<HTTPHeader> headers = httpHeaderType.getHeader();
		
		HTTPHeader header = HeadersFactory.eINSTANCE.createHTTPHeader();
		header.setName("Authorization");
		header.setValue("Basic " + encodedUsernamePassword);
		
		headers.add(header);
		
	}
	
	public ServiceMessageObject removeHTTPHeader(ServiceMessageObject smo) {
		DataObject smoDO = (DataObject)smo;
		try {
			smoDO.setDataObject("headers/HTTPHeader", null);
		} catch (NullPointerException npe){
			//no action needed -- just means we don't have an HTTPHeader
		}
		return smo;
	}	

	public static HttpHeaderUtility getInstance() {
		if (null == INSTANCE) {
			INSTANCE = new HttpHeaderUtility();
		}
		return INSTANCE;
	}
}
