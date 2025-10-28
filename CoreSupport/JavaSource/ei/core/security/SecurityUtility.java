package ei.core.security;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.resource.spi.security.PasswordCredential;
import javax.security.auth.Subject;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;

import com.ibm.websphere.security.NotImplementedException;
import com.ibm.wsspi.security.auth.callback.WSMappingCallbackHandlerFactory;

public class SecurityUtility {
	
	private static String DEFAULT_AUTH_ALIAS_PACKAGE_KEY = "com.ibm.mapping.authDataAlias";
	public static String DEFAULT_AUTH_ALIAS_NAME = "Dmgr/WPSUser";
	public static String ICC_SOAPUser_AUTH_ALIAS_NAME = "Dmgr/ICC_SOAPUser";
	public static String ICC_GetPolicy_AUTH_ALIAS_NAME = "Dmgr/ICC_CPI_SOIDetailsUser";
	public static String ICC_SALESFORCE_AUTH_ALIAS_NAME = "Dmgr/ICC_SalesforceUser";
	
	public static String formatBasicAuthEncodedUserNamePassword(String authAliasName) throws Exception
	{
		Map<String, String> credentialInfo = new HashMap<String, String>();
		credentialInfo.put(DEFAULT_AUTH_ALIAS_PACKAGE_KEY, authAliasName);
		PasswordCredential passwordCredential = getCredentials(getCallBackHandler(credentialInfo));
		
		return createEncodedUserNamePassword(passwordCredential);
	
	}
	
	//Method created to support ICC SalesForce Service - Mani (NPGM76N)
	public static PasswordCredential getJ2CAuthDetails(String authAliasName) throws Exception
	{
		Map<String, String> credentialInfo = new HashMap<String, String>();		
		credentialInfo.put(DEFAULT_AUTH_ALIAS_PACKAGE_KEY, authAliasName);		
		PasswordCredential passwordCredential = getCredentials(getCallBackHandler(credentialInfo));
		
		return passwordCredential;
	
	}
	
	private static CallbackHandler getCallBackHandler(Map<String, String> credentialInfo)throws NotImplementedException
	{
		try
		{
			CallbackHandler callbackHandler = null;
			callbackHandler = WSMappingCallbackHandlerFactory.getInstance().getCallbackHandler(credentialInfo, null);
		
			return callbackHandler;
		}
		catch (Exception e)
		{
			throw new NotImplementedException("Exception caught in SecurityUtility.getCallbackHandler: ", e);
		}
	}
	
	
	private static PasswordCredential getCredentials(CallbackHandler callbackHandler) throws LoginException
	{
		try
		{
			LoginContext loginContext = null;
			loginContext = new LoginContext("DefaultPrincipalMapping", callbackHandler);
			loginContext.login();
		
			Subject subject = loginContext.getSubject();
			Set<Object> credentials = subject.getPrivateCredentials();
			PasswordCredential passwordCredential = (PasswordCredential) credentials.iterator().next();
			
			return passwordCredential;
		}
		catch (Exception e)
		{
			throw new LoginException("Exception caught in SecurityUtility.getCredentials: " + e);
		}
		
	}
	
	private static String createEncodedUserNamePassword(PasswordCredential passwordCredential)
	{
		String password = new String(passwordCredential.getPassword());
		String username = passwordCredential.getUserName();
		String usernamePassword = username + ":" + password;
		String encodedUsernamePassword = com.ibm.xml.enc.dom.Base64.encode(usernamePassword.getBytes());
		
		return encodedUsernamePassword;

	}
}
