package ei.core.transactiontypes;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.logging.Level;

import com.ibm.websphere.bo.BOXMLDocument;
import com.ibm.websphere.bo.BOXMLSerializer;
import com.ibm.websphere.sca.ServiceManager;
import commonj.sdo.DataObject;

import ei.core.logger.TransactionTypeManagerLogger;

/**
 * @author Anita Verniero
 * October 14, 2008
 * Read in SourceTransactionTypeTranslation.xml for use by TransactionTypeManager in the booking flow
 * to translate booking entry type names into booking entry codes (i.e. "Newline" --> "010") using
 * the booking entry type names known to each system
 *
 */

public class TransactionTypeFileManager {

		private static TransactionTypeFileManager INSTANCE = new TransactionTypeFileManager();
		private static TransactionTypeManagerLogger logger = TransactionTypeManagerLogger.getLogger(); 
		private static String TRANSACTION_TYPES_FILE_NAME = "TransactionTypes.xml";
		private DataObject bookingTransactionTypeValues;
		

		public DataObject getBookingTransactionTypeValues(){
			if (bookingTransactionTypeValues==null){
				bookingTransactionTypeValues = readBookingTransactionTypeValues();
			}
			return bookingTransactionTypeValues;
		}
		
		public static List getTransactionTypes(){
			return getInstance().getBookingTransactionTypeValues().getList("TransactionTypes/TransactionType");
		}
		
		public static List getTermCodes(String listName){
			return getInstance().getBookingTransactionTypeValues().getList(listName);
		}
		
		private DataObject readBookingTransactionTypeValues(){
			BOXMLSerializer serializer = (BOXMLSerializer) new ServiceManager().locateService("com/ibm/websphere/bo/BOXMLSerializer");
			DataObject root=null;
			InputStream fileStrm=null;
			try {
				fileStrm = readBookingTransactionTypeValuesStream();
				BOXMLDocument document = serializer.readXMLDocument(fileStrm);
				root = document.getDataObject();
				//serializer.writeDataObject(root, root.getType().getURI(), root.getType().getName(), System.out);
			} catch (java.io.IOException e) {
				logger.log(Level.INFO, "xml file: " + parseISToString(fileStrm), 
						this.getClass().getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName());
				logger.log(Level.INFO, "Error occurred reading or deserializing xml file ", 
						this.getClass().getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName());
				e.printStackTrace();
			} finally {
				try{
					fileStrm.close();
				}catch(Exception ex){
					logger.log(Level.INFO, "Error occurred closing xml file stream ", 
							this.getClass().getSimpleName(), Thread.currentThread().getStackTrace()[2].getMethodName());
					ex.printStackTrace();
				}
			}
					
			return root;
		}

		public String parseISToString(java.io.InputStream is){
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

		public InputStream readBookingTransactionTypeValuesStream() {
			InputStream fileStrm  = TransactionTypeFileManager.class.getResourceAsStream(TRANSACTION_TYPES_FILE_NAME);
			if (fileStrm == null)
				throw new RuntimeException("Fatal error -- Unable to locate file: " + TRANSACTION_TYPES_FILE_NAME);
			return fileStrm;
		}
		
		public static TransactionTypeFileManager getInstance() {
			if (null == INSTANCE) {
				INSTANCE = new TransactionTypeFileManager();
			}
			return INSTANCE;
		}
	}
