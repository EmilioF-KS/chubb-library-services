/**
 * $Log: TranslationFileManager.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.3  2011/02/10 23:06:06  p6248a3
 * Support ICCLogger file lock reduction effort
 *
 * Revision 1.2  2009/10/22 16:05:10  p6248a3
 * Refactored to support extensibility
 *
 */
package ei.core.source_translation;

import java.io.InputStream;
import java.util.logging.Level;

import com.ibm.websphere.bo.BOXMLDocument;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;
import ei.core.logger.SourceTranslationLogger;


/**
 * Read in Source Translation XML for use by TranslationManager
 */

public class TranslationFileManager {

		private static TranslationFileManager INSTANCE = new TranslationFileManager();
		
		public DataObject readTranslationValues(String filePath){
			BOXMLSerializer serializer = 
				(BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
			DataObject root = null;
			InputStream fileStream = null;
			try {
				fileStream = readTranslationValuesStream(filePath);
				BOXMLDocument document = serializer.readXMLDocument(fileStream);
				root = document.getDataObject();
				//serializer.writeDataObject(root, root.getType().getURI(), root.getType().getName(), System.out);
			} catch (java.io.IOException e) {
				SourceTranslationLogger.getLogger().log(
						Level.INFO, 
						"xml file: " + filePath, 
						this.getClass().getSimpleName(),
						Thread.currentThread().getStackTrace()[2].getMethodName());
				SourceTranslationLogger.getLogger().log(
						Level.INFO, 
						"Error occurred reading or deserializing xml file ", 
						this.getClass().getSimpleName(),
						Thread.currentThread().getStackTrace()[2].getMethodName());
				e.printStackTrace();
			} finally {
				try{
					fileStream.close();
				}catch(Exception ex){
					SourceTranslationLogger.getLogger().log(
							Level.INFO, 
							"Error occurred closing xml file stream ", 
							this.getClass().getSimpleName(),
							Thread.currentThread().getStackTrace()[2].getMethodName());
					ex.printStackTrace();
				}
			}
					
			return root;
		}

		private InputStream readTranslationValuesStream(String filePath) {
			InputStream fileStream  = TranslationFileManager.class.getResourceAsStream(filePath);
			if (fileStream == null)
				throw new RuntimeException("Fatal error -- Unable to locate file: " + filePath);
			return fileStream;
		}
		
		public static TranslationFileManager getInstance() {
			if (null == INSTANCE) {
				INSTANCE = new TranslationFileManager();
			}
			return INSTANCE;
		}
	}
