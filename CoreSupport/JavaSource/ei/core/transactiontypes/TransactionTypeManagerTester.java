package ei.core.transactiontypes;

import java.util.ArrayList;
import java.util.logging.Level;

import ei.core.logger.TransactionTypeManagerLogger;

public class TransactionTypeManagerTester {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		TransactionTypeManagerTester.test();
	}
	
	public static void test() {
		
		log(TransactionTypeManager.getBookingEntryTypeCode("99","newline"),
			"newline");
		log 
			(TransactionTypeManager.getBookingEntryTypeCode("99","renewal"),
			"renewal");
		log 
			(TransactionTypeManager.getBookingEntryTypeCode("99","cancellation"),
			"cancellation");
		log 
			(TransactionTypeManager.getBookingEntryTypeCode("renewal conv"),
			"renewal conv");
		log 
			(TransactionTypeManager.getBookingEntryTypeCode("no money endt"),
			"no money endt");
		log 
			(TransactionTypeManager.getBookingEntryTypeCode("any old thing"),
			"should not be found");
		
		ArrayList<String> codes = null; 
		
		codes = TransactionTypeManager.getCancellationCodes();
		logCodes(codes, "Cancellation Codes: ");
		codes = TransactionTypeManager.getFullTermCodes();
		logCodes(codes, "Full Term Codes: ");
		codes = TransactionTypeManager.getEndorsementCodes();
		logCodes(codes, "Endorsement Codes: ");
		codes = TransactionTypeManager.getNewTermCodes();
		logCodes(codes, "New Term Codes: ");
		
	}
	
	public static void logCodes(ArrayList<String> codes, String arrayName){
		for (int x=0; x<codes.size(); x++){
			log(arrayName, codes.get(x));
		}
		
	}
	
	public static void log(String str1, String str2){
		TransactionTypeManagerLogger.getLogger().log(
				Level.INFO, 
				"Data returned from TransactionTypeManager: " + str1 + " " +str2, 
				"TransactionTypeManagerTester",
				Thread.currentThread().getStackTrace()[2].getMethodName());

	}
}
