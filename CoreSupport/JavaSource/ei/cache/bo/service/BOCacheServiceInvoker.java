package ei.cache.bo.service;

import com.ibm.websphere.bo.BOCopy;
import com.ibm.websphere.bo.BOFactory;
import com.ibm.websphere.sca.Service;
import com.ibm.websphere.sca.ServiceManager;
import com.ibm.websphere.sca.scdl.OperationType;
import commonj.sdo.DataObject;
import ei.core.logger.BusinessObjectCachingSAS812X1Logger;

public class BOCacheServiceInvoker {

	private static final ServiceManager serviceManager = new ServiceManager();
	private static final BOFactory factory = (BOFactory) serviceManager
			.locateService("com/ibm/websphere/bo/BOFactory");
	private static final Service service = (Service) serviceManager
			.locateService("BusinessObjectCachingSAS812X1Partner");
	private static final BOCopy copyService = (BOCopy) serviceManager
			.locateService("com/ibm/websphere/bo/BOCopy");

	public static DataObject getBusinessObjectFromCache(String cacheName,
			String serviceType, String objectKey) {
		DataObject getBusinessObjectFromCacheBo = null;
		DataObject getBusinessObjectFromCacheResponseBo = null;
		DataObject getBusinessObjectFromCacheRequestBo = null;
		OperationType getBusinessObjectFromCacheOp = null;
		BusinessObjectCachingSAS812X1Logger logger = BusinessObjectCachingSAS812X1Logger
				.getLogger();
		try {
			getBusinessObjectFromCacheOp = service.getReference()
					.getOperationType("GetBusinessObjectFromCache");
			getBusinessObjectFromCacheBo = factory
					.createByType(getBusinessObjectFromCacheOp.getInputType());
			getBusinessObjectFromCacheRequestBo = factory
					.createByType(getBusinessObjectFromCacheOp.getInputType()
							.getProperty("GetBusinessObjectRequest").getType());
			getBusinessObjectFromCacheBo.set("GetBusinessObjectRequest",
					getBusinessObjectFromCacheRequestBo);
			getBusinessObjectFromCacheRequestBo.setString("CacheName",
					cacheName);
			getBusinessObjectFromCacheRequestBo.setString("ServiceAndDataSourceDescription",
					serviceType);
			getBusinessObjectFromCacheRequestBo.setString("CacheKeyText",
					objectKey);
			logger.log(logger.INFO, "Getting object from following cache: "
					+ cacheName, logger.MODULE_NAME,
					logger.SAS812X1_GetBusinessObjectFromCache);
			logger.log(logger.FINE, getBusinessObjectFromCacheRequestBo,
					logger.MODULE_NAME,
					logger.SAS812X1_GetBusinessObjectFromCache);
			getBusinessObjectFromCacheResponseBo = (DataObject) service.invoke(
					"GetBusinessObjectFromCache",
					getBusinessObjectFromCacheRequestBo);
		} catch (Exception ex) {
			logger.log(logger.INFO,
					"Exception when invoking BusinessObjectCachingSAS812X1."  + ex.toString(),
					logger.MODULE_NAME,
					logger.SAS812X1_GetBusinessObjectFromCache);
			return null;
		}
		if (null == getBusinessObjectFromCacheResponseBo
				.getDataObject("GetBusinessObjectResponse"))
			return null;		
		logger.log(logger.INFO, "Object returned from cache "
				+ cacheName, logger.MODULE_NAME,
				logger.SAS812X1_GetBusinessObjectFromCache);
		logger.log(logger.FINE, getBusinessObjectFromCacheResponseBo,
				logger.MODULE_NAME,
				logger.SAS812X1_GetBusinessObjectFromCache);
		
		return getBusinessObjectFromCacheResponseBo;
	}

	public static void putBusinessObjectIntoCache(String cacheName,
			String serviceType, String objectKey, DataObject businessObject) {

		DataObject putBusinessObjectIntoCacheBo = null;
		DataObject putBusinessObjectIntoCacheRequestBo = null;
		OperationType putBusinessObjectIntoCacheOp = null;
		BusinessObjectCachingSAS812X1Logger logger = BusinessObjectCachingSAS812X1Logger
				.getLogger();
		try {
			putBusinessObjectIntoCacheOp = service.getReference()
					.getOperationType("PutBusinessObjectIntoCache");
			putBusinessObjectIntoCacheBo = factory
					.createByType(putBusinessObjectIntoCacheOp.getInputType());
			putBusinessObjectIntoCacheRequestBo = factory
					.createByType(putBusinessObjectIntoCacheOp.getInputType()
							.getProperty("PutBusinessObjectRequest").getType());
			putBusinessObjectIntoCacheBo.set("PutBusinessObjectRequest",
					putBusinessObjectIntoCacheRequestBo);
			putBusinessObjectIntoCacheRequestBo.setString("CacheName",
					cacheName);
			putBusinessObjectIntoCacheRequestBo.setString("ServiceAndDataSourceDescription",
					serviceType);
			putBusinessObjectIntoCacheRequestBo.setString("CacheKeyText",
					objectKey);
			DataObject newCopy = copyService.copy(businessObject);
			putBusinessObjectIntoCacheRequestBo.setDataObject("BusinessObjectXML",
					newCopy);
			logger.log(logger.INFO, "Putting object into following cache: "
					+ cacheName, logger.MODULE_NAME,
					logger.SAS812X1_PutBusinessObjectIntoCache);
			logger.log(logger.FINE, putBusinessObjectIntoCacheBo,
					logger.MODULE_NAME,
					logger.SAS812X1_PutBusinessObjectIntoCache);
			service.invoke("PutBusinessObjectIntoCache",
					putBusinessObjectIntoCacheRequestBo);
		} catch (Exception ex) {
			logger.log(logger.INFO,
					"Exception when invoking BusinessObjectCachingSAS812X1." + ex.toString(),
					logger.MODULE_NAME,
					logger.SAS812X1_PutBusinessObjectIntoCache);
		}
	}
}