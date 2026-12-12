package com.pro.utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;

//import io.restassured.Restassured;

public class ApiUtility {

	//method to send GET request
	public static Response sendGetRequest(String endpoint) 
	{
		return RestAssured.get(endpoint);
	}
	
	//post request
	public static void sendPostRequest(String endpoint, String payload)
	{
		RestAssured.given().header("Content-Type","application/json").body(payload).post();
		
	}
	//validate the response
	public static boolean validateResponseCode(Response response,int statuscode)
	{
		return response.getStatusCode() == statuscode;
	}
	
	//extract json
	public static String getJsonValue(Response response, String value)
	{
		return response.jsonPath().getString(value);
	}
	
	
}
