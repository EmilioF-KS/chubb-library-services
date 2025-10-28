package ei.core.jms;

import commonj.connector.runtime.FunctionSelector;
import commonj.connector.runtime.SelectorException;

public class JMSFunctionSelector implements FunctionSelector {

	public String generateEISFunctionName(Object[] arg0)
			throws SelectorException {
		return "handleMessage";
	}

}
