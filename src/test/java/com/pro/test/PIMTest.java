package com.pro.test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.pro.base.BaseClass;
import com.pro.pages.HomePage;
import com.pro.pages.LoginPage;
import com.pro.pages.PIMTab;
import com.pro.utilities.ExcelReaderUtility;
import com.pro.utilities.ScreenshotUtil;

public class PIMTest extends BaseClass{

	
	private LoginPage loginpage;
    private HomePage homepage;
    private PIMTab PIMtabpage;
	
	@BeforeMethod
	public void setupPages()
	{
		 loginpage = new LoginPage(getDriver());
	     homepage = new HomePage(getDriver());
	     PIMtabpage = new PIMTab(getDriver());
	}
	
	
	@Test
	public void addPIMemployee()
	{
		loginpage.login("Admin", "Myproject@123");
		staticWait(5);
		homepage.clickonAdminTab();
		staticWait(5);
		PIMtabpage.newCustomerCreate();
		//ScreenshotUtil.captureScreenshot(driver, "Login_Success");
		        staticWait(5);
		
	}
	    
	
}
