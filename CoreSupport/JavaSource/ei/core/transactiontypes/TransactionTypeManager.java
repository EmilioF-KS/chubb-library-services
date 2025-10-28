package ei.core.transactiontypes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

import commonj.sdo.DataObject;

import ei.core.logger.TransactionTypeManagerLogger;
/**
 * @author Anita Verniero
 * October 14, 2008
 * Create a two tiered map using the system source code as the outer tier whose value is a map of
 * booking entry type names to booking entry codes (i.e. "Newline" --> "010").
 * Provide static api's for simple invocation.
 * 
 * amv 08.06.09  Modified for thread-safety
 *
 */
public class TransactionTypeManager {

	private static TransactionTypeManager INSTANCE = null;
	private static String TRANSACTION_TYPE_NAME = "TransactionTypeName";
	private static String BOOKING_ENTRY_TYPE_CODE = "BookingEntryTypeCode";
	private static String COMMISSION_TRANSACTION_TYPE_NAME = "CommissionTransactionTypeName";
	private static TransactionTypeManagerLogger logger = TransactionTypeManagerLogger.getLogger();
		
	private Map<String,String> sourceTransactionTypeMap = new HashMap<String, String>(); //key: "NEWLINE" Value: "010"
	private Map<String,String> commissionTransactionTypeMap = new HashMap<String, String>(); //key: "NEWLINE" Value: "010"
	private ArrayList<String> cancellationCodes = new ArrayList<String>();
	private ArrayList<String> fullTermCodes = new ArrayList<String>();
	private ArrayList<String> newTermCodes = new ArrayList<String>();
	private ArrayList<String> endorsementCodes = new ArrayList<String>();
	
	private synchronized static TransactionTypeManager getInstance() {
		if (null == INSTANCE) {
			INSTANCE = new TransactionTypeManager();
			INSTANCE.initialize();
		}
		return INSTANCE;
	}

	private void initialize(){
		readSourceTransactionTypeMap();
		log(Level.INFO, "Initialized TransactionTypeManager");				
	}

	private Map<String,String> getSourceTransactionTypeMap() {
		return sourceTransactionTypeMap;
	}
	
	private Map<String,String> getCommissionTransactionTypeMap() {
		return commissionTransactionTypeMap;
	}
	
	public static ArrayList<String> getEndorsementCodes() {
		return getInstance().endorsementCodes;
	}
	
	public static ArrayList<String> getCancellationCodes() {
		return getInstance().cancellationCodes;
	}
	
	public static ArrayList<String> getFullTermCodes() {
		return getInstance().fullTermCodes;
	}
	
	public static ArrayList<String> getNewTermCodes() {
		return getInstance().newTermCodes;
	}
	
	public static boolean isFullTerm(String transactionName){
		if (transactionName!=null){
			String code = getEntryCode(transactionName);
			return getFullTermCodes().contains(code);
		}
		return false;
	}
	
	public static boolean isNewTerm(String transactionName){
		if (transactionName!=null){
			String code = getEntryCode(transactionName);
			return getNewTermCodes().contains(code);
		}
		return false;
	}
	
	private synchronized static String getEntryCode(String transactionName){
		if (transactionName != null){
			String uppercaseName = transactionName.toUpperCase();
			String code =  getInstance().getSourceTransactionTypeMap().get(uppercaseName);
			log(Level.FINE,	"Leaving TransactionTypeManager with transaction type code:" + code + " for key "+ transactionName);
			return code;
			}
		return null;
	}
	
	public static boolean isCodeFullTerm(String code){
		return getFullTermCodes().contains(code);
			
	}	
	
	public static boolean isCodeNewTerm(String code){
		return getNewTermCodes().contains(code);
			
	}
//left this in for backward compatibility.  we no longer key on system source
	public static String getBookingEntryTypeCode(String aSystemSourceId, String aTransactionType) {
		return getEntryCode(aTransactionType);
	 }

	public static String getBookingEntryTypeCode(String aTransactionType) {
		return getEntryCode(aTransactionType);
	 }

	public static String getCommissionTransactionTypeName(String aSourceSystemTransactionType) {
		if (aSourceSystemTransactionType != null){
			String uppercaseName = aSourceSystemTransactionType.toUpperCase();
			String code =  getInstance().getCommissionTransactionTypeMap().get(uppercaseName);
			log(Level.FINE,	"Leaving TransactionTypeManager with commission transaction type:" + code + " for key "+ aSourceSystemTransactionType);
			return code;
			}
		return null;
	}
	
	private void readSourceTransactionTypeMap(){
		List<DataObject> transactionTypes = INSTANCE.readSourceTransactionTypes();
		INSTANCE.loadMap(transactionTypes);
	}
	
	private List<DataObject> readSourceTransactionTypes(){
		return TransactionTypeFileManager.getTransactionTypes();
	}
	
	private void loadMap(List<DataObject> transactionTypes){
		for (int x=0; x<transactionTypes.size(); x++){
			DataObject transactionTypeDataObj = transactionTypes.get(x);
			transactionTypeDataObj.getString(BOOKING_ENTRY_TYPE_CODE);
			sourceTransactionTypeMap.put(
					transactionTypeDataObj.getString(TRANSACTION_TYPE_NAME),
					transactionTypeDataObj.getString(BOOKING_ENTRY_TYPE_CODE));
			if (transactionTypeDataObj.getString(COMMISSION_TRANSACTION_TYPE_NAME) != null) {
				commissionTransactionTypeMap.put(
						transactionTypeDataObj.getString(TRANSACTION_TYPE_NAME),
						transactionTypeDataObj.getString(COMMISSION_TRANSACTION_TYPE_NAME));
				}
			}
			cancellationCodes.addAll(TransactionTypeFileManager.getTermCodes("CancellationBookingEntryTypeCodes"));
			fullTermCodes.addAll(TransactionTypeFileManager.getTermCodes("FullTermBookingEntryTypeCodes"));
			newTermCodes.addAll(TransactionTypeFileManager.getTermCodes("NewTermBookingEntryTypeCodes"));
			endorsementCodes.addAll(TransactionTypeFileManager.getTermCodes("EndorsementBookingEntryTypeCodes"));

		}
	
	private static void log(Level level, String msg){
		logger.log(level, msg, "TransactionTypeManager", Thread.currentThread().getStackTrace()[2].getMethodName());
	}

}