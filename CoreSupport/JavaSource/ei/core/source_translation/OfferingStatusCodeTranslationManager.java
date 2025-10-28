/**
 * $Log: OfferingStatusCodeTranslationManager.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.1  2009/10/22 16:05:09  p6248a3
 * Refactored to support extensibility
 *
 */
package ei.core.source_translation;

public class OfferingStatusCodeTranslationManager extends TranslationManager {

	@Override
	protected String getFilePath() {
		return "OfferingStatusCodeSourceTranslation.xml";
	}

	public synchronized static TranslationManager getInstance() {
		if (INSTANCE == null) {
			INSTANCE = new OfferingStatusCodeTranslationManager();
			INSTANCE.initialize();
		}
		return INSTANCE;
	}

}
