/**
 * $Log: TranslationManager.java,v $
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

import commonj.sdo.DataObject;
import ei.core.logger.SourceTranslationLogger;

/**
 * Generic simple source value translation
 */
public abstract class TranslationManager {

	protected static TranslationManager INSTANCE = null;
	private static String SOURCE_VALUE = "SourceValue";
	private static String TRANSLATION_CODE = "TranslationCode";
	private Map<String,String> translationMap = new HashMap<String, String>(); //key: "DECLINED" Value: "0060"
	
	protected void initialize(){
		loadSourceTranslationMap();
		log(Level.INFO, this.getClass().getSimpleName() + " - Initialization complete");				
	}

	private Map<String,String> getTranslationMap() {
		return translationMap;
	}
	
	private String getCode(String sourceName){
		if (sourceName != null){
			String uppercaseName = sourceName.toUpperCase();
			String code =  getTranslationMap().get(uppercaseName);
			log(Level.INFO,	"Returning with translation code: " + code + " for key "+ sourceName);
			return code;
		}
		return null;
	}
	
	public String getTranslationCode(String sourceName) {
		return getCode(sourceName);
	 }

	private void loadSourceTranslationMap(){
		List<DataObject> transactionTypes = readSourceTranslationEntries();
		loadMap(transactionTypes);
	}
	
	private List<DataObject> readSourceTranslationEntries(){
		return getTranslationValues().getList("TranslationEntry");
	}
	
	private void loadMap(List<DataObject> translationEntries){
		for (DataObject translationEntry : translationEntries) {
			String sourceValue = translationEntry.getString(SOURCE_VALUE);
			String translationCode = translationEntry.getString(TRANSLATION_CODE);
			translationMap.put(sourceValue, translationCode);
		}
	}
	
	private DataObject getTranslationValues(){
		return TranslationFileManager.getInstance().readTranslationValues(getFilePath());
	}

	protected abstract String getFilePath();
	
	private static void log(Level level, String msg){
		SourceTranslationLogger.getLogger().log(
			level, 
			msg, 
			INSTANCE.getClass().getSimpleName(),
			Thread.currentThread().getStackTrace()[3].getMethodName());
	}
}