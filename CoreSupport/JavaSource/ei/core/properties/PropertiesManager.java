package ei.core.properties;

import java.io.InputStream;
import java.util.List;

import com.ibm.websphere.bo.BOXMLDocument;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;

public class PropertiesManager {

	private static PropertiesManager INSTANCE = new PropertiesManager();
	private static String CORE_PROPERTIES_FILE_NAME = "CoreSupportProperties.xml";
	private DataObject coreProperties;
	
	
	public DataObject getCoreProperties() {
		if (coreProperties==null){
			coreProperties = readCoreProperties();
		}
		return coreProperties;
	}

	public void setCoreProperties(DataObject coreProperties) {
		this.coreProperties = coreProperties;
	}

	public static List getEndpoints(){
		return INSTANCE.getCoreProperties().getList("Endpoint");
	}
	
	private DataObject readCoreProperties(){
		BOXMLSerializer serializer = 
			(BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
		DataObject root=null;
		try {
			InputStream fileStrm = readCorePropertiesStream();
			BOXMLDocument document = serializer.readXMLDocument(fileStrm);
			root = document.getDataObject();
			//serializer.writeDataObject(root, root.getType().getURI(), root.getType().getName(), System.out);
		} catch (java.io.IOException e) {
			e.printStackTrace();
		}
		return root;
	}
	/**
	 * Answer the root directory path in URL format for the metadata with a ending slash
	 * This is the runtime equivalent to C:\\wsad projects\\NeoMetadata\\Source
	 * The root directory must contain a file called NeoMetadataAnchor.txt!
	 * @return String
	 */
	public InputStream readCorePropertiesStream() {
		InputStream fileStrm  = PropertiesManager.class.getResourceAsStream(CORE_PROPERTIES_FILE_NAME);
		if (fileStrm == null)
			throw new RuntimeException("Fatal error -- Unable to locate Core Properties file: " + CORE_PROPERTIES_FILE_NAME);
		return fileStrm;
	}
}
