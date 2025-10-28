/**
 * ##[lineageStampBegin]##
 * ##[generatedBy:/CoreLibrary/WebDavAccessorSAS806X1/WebDavAccessorSAS806X1.wsdl]##
 * ##[lineageStampEnd]##
 */
package ei.core.webdav_accessor_sas806x1;

import commonj.sdo.DataObject;

import com.ibm.websphere.sca.ServiceBusinessException;

/**
 * @generated (com.ibm.wbit.java.core)
 * An interface used for enabling a static programming model for the service. 
 * The methods provide synchronous invocations of the service operations.
 */
public interface WebDavAccessorSAS806X1 {
	public static final String PORTTYPE_NAME = "{http://ei/core/webdav_accessor_sas806x1}WebDavAccessorSAS806X1";

	/**
	 * @generated (com.ibm.wbit.java.core)
	 * The "GetBytes" operation on WSDL port "{http://ei/core/webdav_accessor_sas806x1}WebDavAccessorSAS806X1"
	 */
	public DataObject GetBytes(String uRL, String systemId)
			throws ServiceBusinessException;

	/**
	 * @generated (com.ibm.wbit.java.core)
	 * The "GetString" operation on WSDL port "{http://ei/core/webdav_accessor_sas806x1}WebDavAccessorSAS806X1"
	 */
	public DataObject GetString(String uRL, String systemId)
			throws ServiceBusinessException;

	/**
	 * @generated (com.ibm.wbit.java.core)
	 * The "PutBytes" operation on WSDL port "{http://ei/core/webdav_accessor_sas806x1}WebDavAccessorSAS806X1"
	 */
	public Integer PutBytes(String uRL, String systemId, byte[] contentBytes,
			String contentTypeCode) throws ServiceBusinessException;

	/**
	 * @generated (com.ibm.wbit.java.core)
	 * The "PutString" operation on WSDL port "{http://ei/core/webdav_accessor_sas806x1}WebDavAccessorSAS806X1"
	 */
	public Integer PutString(String uRL, String systemId, String contentString,
			String contentTypeCode) throws ServiceBusinessException;

}
