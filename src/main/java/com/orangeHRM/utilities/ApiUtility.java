package com.orangeHRM.utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiUtility {
	
	public static Response sendGetResponse(String endpoint) {
		return RestAssured.get(endpoint);
		
	}
	
	public static Response sendPostResponse(String endpoint,String payload) {
		return RestAssured.given().header("Content-Type","application/json")
						   .body(payload)
						   .post();
		
	}
	
	public static boolean verifyStatusCode(Response response,int statuscode) {
		return response.getStatusCode()==statuscode;
		
	}
	
	public static String getJsonValue(Response response,String value) {
		return response.jsonPath().getString(value);
	}
}
