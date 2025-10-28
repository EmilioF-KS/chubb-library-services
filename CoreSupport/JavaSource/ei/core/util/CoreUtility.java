package ei.core.util;

import java.util.List;

import commonj.sdo.DataObject;

public class CoreUtility {

	
	//Iterate over errors to figure out what the overall status code should be
	public static String determineStatusCode (List<DataObject> errors){
		
		String statusCode = "";
		boolean errorFound = false;
		boolean warningFound = false;
		boolean infoFound = false;
		boolean successFound = false;
		
		if (errors.isEmpty()){
			statusCode = "S";
		} else {
			for (int i=0; i<errors.size(); i++){
				
				DataObject error = errors.get(i);
				String level = error.getString("ErrorSeverityLevel");
				if (level.equalsIgnoreCase("E"))errorFound = true;
				if (level.equalsIgnoreCase("W"))warningFound = true;
				if (level.equalsIgnoreCase("I"))infoFound = true;
				if (level.equalsIgnoreCase("S"))successFound = true;
				
				if (errorFound){
					statusCode = "E";
				} else if (warningFound){
					statusCode = "W";
				} else if (infoFound){
					statusCode = "S";
				} else if (successFound){
					statusCode = "S";
				}
			}
		}
		
		return statusCode;
	}
}
