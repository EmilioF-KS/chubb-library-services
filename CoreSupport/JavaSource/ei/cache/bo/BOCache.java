package ei.cache.bo;

import commonj.sdo.DataObject;

/**
 * Interface for the Business Object Cache.
 * 
 * @author Michael Sellers
 *
 */
public interface BOCache
{

	/**
	 * Gets a Business Object from the cache.
	 * 
	 * @param boType Cache to get the value from.
	 * @param key    Identifies which element to return from the cache.
	 * @return		 Business Object from the cache, or null if no object was found at the specified key.
	 */
	public DataObject get( final String boType, final String key );
	
	
	
	/**
	 * Checks the cache for a specified value.
	 * @param boType Cache to check.
	 * @param key    Identifies which element you are checking for.
	 * @return		 True if the value was found at the specified key.
	 */
	public boolean contains( final String boType, final String key );
	
	
	/**
	 * Stores a value inside the cache. 
	 * Value will reside in the cache until the whole cache is cleared.
	 * 
	 * @param boType 			Cache to place the value in.
	 * @param key				Key for finding the value.
	 * @param value				Value to put in the cache.
	 */
	public void put( final String boType, final String key, final DataObject value );
	
	
	/**
	 * Stores a value inside the cache. 
	 * Gives it a time the value will be stored in the cache before it is expired.
	 * 
	 * @param boType 			Cache to place the value in.
	 * @param key				Key for finding the value.
	 * @param value				Value to put in the cache.
	 * @param expirationSeconds Expiration time in seconds.
	 */
	public void put( final String boType,
					 final String key,
					 final DataObject value,
					 final int expirationSeconds );
	
	
}
