package ei.cache.bo;

/**
 * Builds Business Object caches.
 * 
 * @author Michael Sellers
 *
 */
public class BOCacheFactory 
{
	/**
	 * Identifies that we are looking for a cache of corporate table query results.
	 */
	public static final String CORPORATE_CACHE_TYPE = "corporate";
	
	/**
	 * Gets Access to a single Business Object cache.
	 * @param type Type of Cache we are looking for.
	 * @return BusinessObject Cache.
	 */
	public static BOCache getBOCache( final String type )
	{
		return BOCacheImpl.INSTANCE;		
	}
	
}
