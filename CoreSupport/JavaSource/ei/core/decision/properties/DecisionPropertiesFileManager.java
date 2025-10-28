package ei.core.decision.properties;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.logging.Level;

import com.ibm.websphere.bo.BOXMLDocument;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;

import ei.core.logger.ICCLogger;

/**
 * Reads in DecisionProperties XML for use by DecisionPropertiesManager
 */

public class DecisionPropertiesFileManager {

		private DataObject decisionPropertiesValues;
		private ICCLogger logger;

		protected DecisionPropertiesFileManager(String fileName, ICCLogger logger) {
			this.logger = logger;
			this.decisionPropertiesValues = readDecisionPropertiesValues(fileName);
		}
		
		public DataObject getDecisionPropertiesValues(){
			return decisionPropertiesValues;
		}
		
		protected DataObject readDecisionPropertiesValues(String fileName){
			BOXMLSerializer serializer = (BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
			DataObject root = null;
			InputStream fileStrm = null;
			try {
				fileStrm = readDecisionPropertiesValuesStream(fileName);
				BOXMLDocument document = serializer.readXMLDocument(fileStrm);
				root = document.getDataObject();
			} catch (java.io.IOException e) {
				logger.log(Level.INFO, "xml file: " + parseISToString(fileStrm), 
						this.getClass().getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName(), e);
				logger.log(Level.INFO, "Error occurred reading or deserializing xml file ", 
						this.getClass().getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName(), e);
			} finally {
				try{
					if (fileStrm != null) fileStrm.close();
				} catch(Exception ex) {
					logger.log(Level.INFO, "Error occurred closing xml file stream ", 
							this.getClass().getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName(), ex);
				}
			}
					
			return root;
		}

		protected String parseISToString(java.io.InputStream is){
			BufferedReader br = new BufferedReader(new InputStreamReader(is));
			StringBuffer sb = new StringBuffer();
			try{
				String line = null;
				while((line=br.readLine()) != null){
					sb.append(line+"\n");
				}
			} catch(Exception ex){
				ex.getMessage();
			}
			return sb.toString();
		}

		protected InputStream readDecisionPropertiesValuesStream(String fileName) {
			InputStream fileStrm  = DecisionPropertiesFileManager.class.getResourceAsStream(fileName);
			if (fileStrm == null)
				throw new RuntimeException("Fatal error -- Unable to locate file: " + fileName);
			return fileStrm;
		}
		
	}
