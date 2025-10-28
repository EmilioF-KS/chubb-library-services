package ei.core.marshall;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

import com.ibm.websphere.bo.BOXMLDocument;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;

public class Marshall {
	public Marshall(){
		super();
		
	}
	
	public String marshallXML(DataObject inputDataObject) {

		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		BOXMLSerializer serializer = 
				(BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
		try {
			serializer.writeDataObject(inputDataObject, inputDataObject.getType().getURI(), inputDataObject.getType().getName(), baos);
		} catch (Exception e) {

		}
		String reply = baos.toString();
		//remove <?xml version="1.0" encoding="UTF-8"?>
		int i = reply.indexOf(">")+ 1;
		reply = reply.substring(i);
		i = reply.indexOf("<");
		i++;
		int y = reply.indexOf(" ", i);
		String subString = reply.substring(i-1,y);
		i = reply.indexOf(">");
		reply = subString + reply.substring(i);

		return reply;
	}

	public DataObject unmarshallString(String inputXMLString){



		BOXMLSerializer serializer = (BOXMLSerializer)new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
		BOXMLDocument document;
		try {
			document = serializer.readXMLDocument(new ByteArrayInputStream(inputXMLString.getBytes("UTF-8")));
			commonj.sdo.DataObject myDataObject =document.getDataObject();
			return myDataObject;

		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			System.out.println("There was a error");
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("There was a error");
			e.printStackTrace();
		}
		return null;
	}

}
