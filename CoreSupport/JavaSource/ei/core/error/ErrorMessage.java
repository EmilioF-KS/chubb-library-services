package ei.core.error;

/**
 * 
 * @author Jeff Hatlestad
 * 
 * Modified by Anita Verniero July 2, 2008 to add constructor and helper methods
 */

public class ErrorMessage {
	private String errorLevel;
	private String errorCode;
	private String errorMessage;


	public ErrorMessage(String errorLevel, String errorCode, String errorMessage) {
		super();
		this.errorLevel = errorLevel;
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorLevel() {
		return errorLevel;
	}
	public void setErrorLevel(String errorLevel) {
		this.errorLevel = errorLevel;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public String errorInformation(){
		StringBuffer sb = new StringBuffer();
		sb.append("Error Level: ");
		sb.append(getErrorLevel());
		sb.append(" Error Code: ");
		sb.append(getErrorCode());
		sb.append(" Error Message: ");
		sb.append(getErrorMessage());
		return sb.toString();
	}

}
