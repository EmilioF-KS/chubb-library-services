/**
 * $Log: Environment.java,v $
 * Revision 1.1  2015/09/01 17:46:55  p6248a3
 * Initial share to repository for BPM v8.5.6
 *
 * Revision 1.6  2008/11/13 16:14:19  p6248a3
 * Return ICCLogPath without Chubb/Server value
 *
 * Revision 1.5  2008/11/13 13:53:29  p6248a3
 * Continued support for ICCLogPath
 *
 */
package ei.core.environment;

import javax.naming.Context;
import javax.naming.InitialContext;

/**
 * @author P62240B
 *
 */
public class Environment {
	
	private static Environment INSTANCE = new Environment();
	private static String CHUBB_LEVEL_LOOKUP_KEY = "cell/persistent/Chubb/Level";
	private static String CHUBB_SERVER_LOOKUP_KEY = "Chubb/Server";
	private static String ICC_LOG_PATH_LOOKUP_KEY = "thisNode/persistent/Chubb/AppWorkspaceRoot";

	private String chubbLevel=null;
	private String serverName=null;
	private String ICCLogPath=null;
	
	/**
	 * getEnvironmentName - Static Method
	 * Invoked from various parnters to obtain JNDI environment values
	 * @throws NamingException
	 */
	public static String getEnvironmentName() {
		return INSTANCE.getEnvironmentNameValue();
	 }

	public static String getChubbServerName(){
		return INSTANCE.getChubbServerNameValue();
	}

	public static String getICCLogPath(){
		return INSTANCE.getICCLogPathValue();
	}
	
	/**
	 * @param prefix1 String The Service Type usually "WPS"
	 * @param prefix2 String The Interface Name, e.g. "SAS803X1"
	 * @return
	 * Helper method to concatenate environment (dev,test,model,prod) and the server id (cci6) 
	 * to input parameters and return the string "WPS SAS803X1 dev cci6"
	 */
	public static String buildSource(String prefix1, String prefix2){
		StringBuffer sb = new StringBuffer();
		sb.append(prefix1);
		sb.append(" ");
		sb.append(prefix2);
		sb.append(" ");
		sb.append(getEnvironmentName());
		sb.append(" ");
		sb.append(getChubbServerName());
			
		return sb.toString();
	}
	
	private String getEnvironmentNameValue(){
		if (chubbLevel!=null)
			return chubbLevel;
		else
			return getEnvironmentNameJndi();
	}
	
	private synchronized String getEnvironmentNameJndi(){
		try {
			Context  ctx = new InitialContext();
			String lookupValue = (String)ctx.lookup(CHUBB_LEVEL_LOOKUP_KEY);
			chubbLevel = lookupValue;
		} catch (javax.naming.NamingException ne) {
			throw new RuntimeException("Exception occurred trying to get Chubb/Level setting" + ne); 
		}
		System.out.println("Chubb Level from JNDI lookup: " + chubbLevel);
		return chubbLevel;
		
	}
	
	private String getChubbServerNameValue(){
		if (serverName != null)
			return serverName;
		else
			return getChubbServerNameJndi();	
	}
	
	private synchronized String getChubbServerNameJndi() {

		try {
			Context  ctx = new InitialContext();
			String lookupValue = (String)ctx.lookup(CHUBB_SERVER_LOOKUP_KEY);			
			serverName=lookupValue;
		} catch (javax.naming.NamingException ne) {
			throw new RuntimeException("Naming exception occurred trying to get Chubb/Level setting" + ne); 
		}
		System.out.println("ei.core.environment.Environment using Chubb Server: " + serverName);
		return serverName;
		//return "cci6";
	}

	private String getICCLogPathValue(){
		if (ICCLogPath != null)
			return ICCLogPath;
		else
			return getICCLogPathJndi();	
	}
	
	private synchronized String getICCLogPathJndi(){

		try {
			Context ctx = new InitialContext();			
			String lookupValue = (String)ctx.lookup(ICC_LOG_PATH_LOOKUP_KEY);			
			ICCLogPath=lookupValue;
		} catch (javax.naming.NamingException ne) {
			throw new RuntimeException("Naming exception occurred trying to get ICC Log Path setting " + ne); 
		}		
		return ICCLogPath;		
	}
}