package com.vivekSpringBootRest.exception;

import java.util.Map;

public class CustomException extends RuntimeException{

	private Map<String, String> erMap;
	
	public CustomException(String message,Map<String, String> errorMap) {
		
		super(message);
		
		this.erMap= errorMap;
	}
	
	public Map<String, String> getErMap() {
		
		return erMap;
	}
	
}
