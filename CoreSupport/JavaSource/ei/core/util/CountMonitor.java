package ei.core.util;

import java.util.concurrent.atomic.AtomicLong;

public class CountMonitor {
	
	  private static long FIRST_FAILURE_TIME = 0; 
	  private static AtomicLong FAILURE_COUNT = new AtomicLong(0); 
	
	  protected static boolean isFirstFailure() {
		  return FIRST_FAILURE_TIME == 0;
	  }
	  
	  protected static void addFirstFailure() {
		  FAILURE_COUNT.set(1);
		  FIRST_FAILURE_TIME = System.currentTimeMillis();
	  }
	  
	  protected static boolean isFailureTimeIntervalExceeded(long failureTimeInterval) {
		  long currentTime = System.currentTimeMillis();
		  return (currentTime - FIRST_FAILURE_TIME) > failureTimeInterval;
	  }
	  
	  protected static void resetFailureStatus(){
		  FAILURE_COUNT.set(0);
		  FIRST_FAILURE_TIME = 0; 
	  }
	  
	  protected static boolean isFailureCountExceeded(int maxFailureCount){
		  return FAILURE_COUNT.get() > maxFailureCount; 
	  }
	  
	  protected static void incrementFailureCount(){
		  FAILURE_COUNT.incrementAndGet();
	  }
	  	  
}
