package com.pro.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.pro.base.BaseClass;
import com.pro.pages.HomePage;
import com.pro.pages.LoginPage;
import com.pro.utilities.DataProviders;
import com.pro.utilities.ExcelReaderUtility;
import com.pro.utilities.RetryAnalyzer;

public class LoginPageTest extends BaseClass{
	
	
		private LoginPage loginpage;
		private HomePage homepage;
		
		@BeforeMethod
		public void setupPages()
		{
			loginpage= new LoginPage(getDriver());
			homepage= new HomePage(getDriver());
		}
		//first test case 
		
		
		@Test(dataProvider = "validLoginData", dataProviderClass = DataProviders.class,retryAnalyzer = RetryAnalyzer.class)
		public void verifyLoginTest(String uername, String password)
		{
			   
		            loginpage.login(uername, password);
					//Assert.assertTrue(homepage.PIMTabVisible(),"Dashboard");
					homepage.clickonLogout();
					staticWait(5);
					
		}		
		@Test(dataProvider = "invalidLoginData", dataProviderClass = DataProviders.class, retryAnalyzer = RetryAnalyzer.class)
		public void verifyInvalidLoginTest(String uername, String password) {
		    loginpage.login(uername, password);
		    String expectedMsg = "Invalid credentials";
		    Assert.assertTrue(
		        loginpage.verifyErrorMessage(expectedMsg),
		        "Invalid credentials"
		    );
		}
		/*
		
		@Test(priority = 3)
		public void verifyInvalidLoginTestpass() {
		    loginpage.login("Admin", "adminddd7");

		    String expectedMsg = "Invalid credentials";

		    Assert.assertTrue(
		        loginpage.verifyErrorMessage(expectedMsg),
		        "Invalid credentials"
		    );
		}*/

		
}
