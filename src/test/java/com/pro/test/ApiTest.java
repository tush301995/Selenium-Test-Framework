package com.pro.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pro.utilities.ApiUtility;
import com.pro.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class ApiTest {
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void verifyGetUserAPI()
	{
		//Define API endpoint
		String endpoint = "https://jsonplaceholder.typicode.com/users/1";

	
	System.out.println(endpoint);
	

	Response response=ApiUtility.sendGetRequest(endpoint);

	System.out.println(response);
	
	boolean isStatusCodeValid= ApiUtility.validateResponseCode(response, 200);
	
	Assert.assertTrue(isStatusCodeValid,"Satus code validation passed");
	
	String userName = ApiUtility.getJsonValue(response, "username");
	
	boolean isUserNameValid= "Bret".equals(userName);
	
	Assert.assertTrue(isUserNameValid,"Ussername is not valid");
	
	String userEmail = ApiUtility.getJsonValue(response, "email");
	
	boolean isEmailValid= "Sincere@april.biz".equals(userEmail);
	
	Assert.assertTrue(isEmailValid,"Email is not valid");
	
	
	
	
	
}
	
	
	
	}


