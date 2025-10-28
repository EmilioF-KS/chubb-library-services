package ei.core.source_translation;

public class EnterpriseOwnershipCodeTranslationManager extends TranslationManager {

	@Override
	protected String getFilePath() {
		return "EnterpriseOwnershipCodeTranslation.xml";
	}

	public synchronized static TranslationManager getInstance() {
		if (INSTANCE == null) {
			INSTANCE = new EnterpriseOwnershipCodeTranslationManager();
			INSTANCE.initialize();
		}
		return INSTANCE;
	}


}
