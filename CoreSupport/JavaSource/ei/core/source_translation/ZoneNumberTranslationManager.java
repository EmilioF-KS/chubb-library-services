package ei.core.source_translation;

public class ZoneNumberTranslationManager extends TranslationManager {

	@Override
	protected String getFilePath() {
		return "ZoneNumberTranslation.xml";
	}

	public synchronized static TranslationManager getInstance() {
		if (INSTANCE == null) {
			INSTANCE = new ZoneNumberTranslationManager();
			INSTANCE.initialize();
		}
		return INSTANCE;
	}


}
