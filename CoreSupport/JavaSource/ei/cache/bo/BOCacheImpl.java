package ei.cache.bo;

import java.util.Calendar;
import java.util.GregorianCalendar;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.ibm.websphere.bo.BOCopy;
import com.ibm.websphere.cache.DistributedMap;
import com.ibm.websphere.cache.EntryInfo;
import com.ibm.websphere.sca.ServiceManager;

import commonj.sdo.DataObject;

/**
 * Implementation of the Business Cache. 
 * Expires old data based on a per entry invalidation time,
 *  if no expiration time is given the value is expired at midnight..
 * 
 * @author Michael Sellers
 *
 */
public class BOCacheImpl implements BOCache
{
	/**
	 * Single instance of the class. 
	 * Package protected because we really want this class to be accessed using the {@link BOCacheFactory}. 
	 */
	static final BOCacheImpl INSTANCE = new BOCacheImpl();
	
	private static final char KEY_SEPARATOR = ':';
	
	//TODO : This probably should be read in from a configuration file.
	/**
	 * The default WebSphere Dynamic Cache instance.
	 */
	private static final String DISTRIBUTED_MAP_JNDI_NAME = "services/cache/distributedmap";
	
	/**
	 * Backing map that stores the values. 
	 */
	protected DistributedMap m_distributedMap;

	private static BOCopy copyService = (BOCopy)new ServiceManager().locateService("com/ibm/websphere/bo/BOCopy");
	/**
	 * Singleton. 
	 * This really should only be accessed from the {@link ei.cache.bo.BOCacheFactory}.	
	 */
	protected BOCacheImpl() 
	{
		try
		{
			InitialContext ic = new InitialContext();
			m_distributedMap = (DistributedMap)ic.lookup( DISTRIBUTED_MAP_JNDI_NAME );
		}
		catch( NamingException ne )
		{
			final String message = "BOCache was not properly installed. Distributed map '" 
								   + DISTRIBUTED_MAP_JNDI_NAME + "' was not found."; 
			RuntimeException re = new RuntimeException( message, ne );
			throw re;			 	
		}		
	}

	
	/**
	 * Checks the cache for a specified value.
	 * @param boType Cache to check.
	 * @param key    Identifies which element you are checking for.
	 * @return		 True if the value was found at the specified key.
	 */
	public boolean contains(String boType, String key)
	{	
		return m_distributedMap.containsKey( buildKey(boType, key ) );
	}

	
	
	/**
	 * Gets a Business Object from the cache.
	 * 
	 * @param boType Cache to get the value from.
	 * @param key    Identifies which element to return from the cache.
	 * @return		 Business Object from the cache, or null if no object was found at the specified key.
	 */
	public synchronized DataObject get(String boType, String key) 
	{	
		DataObject cachedObject = (DataObject)m_distributedMap.get( buildKey( boType, key ) );
		if (cachedObject == null) return null;
		DataObject newCopy = copyService.copy(cachedObject);
		return newCopy;
	}

	
	/**
	 * Stores a value inside the cache. 
	 * Gives it a time the value will be stored in the cache before it is expired.
	 * Value will be expired at midnight at the latest.
	 * 
	 * @param boType 			Cache to place the value in.
	 * @param key				Key for finding the value.
	 * @param value				Value to put in the cache.
	 * @param expirationSeconds Expiration time in seconds.
	 */
	public void put(String boType, String key, DataObject value, int expirationSeconds) 
	{	
		
		int secondsToMidnight = secondsToMidnight();
		int expirationTime = expirationSeconds;
		
		// Can't store the value forever(0) in the cache.
		if( expirationSeconds < 1 )
		{
			expirationTime = secondsToMidnight;
		} 	
		else if( secondsToMidnight < expirationSeconds )
		{
			expirationTime = secondsToMidnight;	
		}
		
		
		putObjectInDistributedMap( boType, key, value, expirationTime );		
	}

	/**
	 * Stores a value inside the cache. 
	 * Value will reside in the cache until the whole cache is cleared. 
	 * The cache is cleared atleast once a day at midnight.
	 * 
	 * @param boType 			Cache to place the value in.
	 * @param key				Key for finding the value.
	 * @param value				Value to put in the cache.
	 */
	public void put(String boType, String key, DataObject value) 
	{
		putObjectInDistributedMap( boType, key, value, secondsToMidnight() );
	}

	
	
	
	// Private Helper Methods 
	// ----------------------------------------------------------------------------------
	
	
	/**
	 * This should be the only way to insert values into a Distributed map.
	 * 
	 * @param boType 			Cache to place the value in.
	 * @param key				Key for finding the value.
	 * @param value				Value to put in the cache.
	 * @param expirationSeconds Expiration time in seconds.
	 */
	private void putObjectInDistributedMap( String boType, String key, DataObject value, int expirationSeconds )
	{
		DataObject newCopy = copyService.copy(value);
		m_distributedMap.put( buildKey( boType, key),
	  			  newCopy,
	  			  0,
	  			  expirationSeconds,
	  			  EntryInfo.NOT_SHARED,
	  			  null );	
	}
	
	
	/** 
	 * Builds the key, used for locating a DataObject in the cache.
	 * @param type Name of the service.
	 * @param key  Identifies the DataObject.
	 * @return     Key composed of the type and the key.
	 */
	private String buildKey( final String type, final String key )
	{
		StringBuffer toReturn = new StringBuffer(type);
		toReturn.append(KEY_SEPARATOR).append(key);
		return toReturn.toString();		 
	}
	
	/**
	 * Calculates the time from the current time to midnight in seconds.
	 * @return Number of seconds from the current time till midnight.
	 */
	private static final int secondsToMidnight()
	{
		Calendar calendar = new GregorianCalendar();
		long currentTime = calendar.getTimeInMillis();
		
		int year = calendar.get( Calendar.YEAR );
		int month = calendar.get( Calendar.MONTH );
		int day = calendar.get( Calendar.DAY_OF_MONTH );
		
		Calendar nextDay = new GregorianCalendar(year, month, day );
		nextDay.add(Calendar.DATE, 1);							
		long expirationTime = nextDay.getTimeInMillis() - currentTime;	
		
		return (int )expirationTime / 1000;		
	}
	
	
	
}
