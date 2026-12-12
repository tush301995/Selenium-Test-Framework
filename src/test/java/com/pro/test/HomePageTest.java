package com.pro.test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.sql.SQLException;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.pro.pages.HomePage;
import com.pro.pages.LoginPage;
import com.pro.utilities.DBConnection;
import com.pro.base.BaseClass;


@Test
public class HomePageTest extends BaseClass{

	
	private HomePage homepage;
	private LoginPage loginpage;
	
	
	@BeforeMethod
	public void setupPages()
	{
		loginpage= new LoginPage(getDriver());
		homepage= new HomePage(getDriver());
	}
	
	/*
	
	@Test
	public void customerNameverification() throws SQLException {

	    loginpage.login("Admin", "Myproject@123");
	    staticWait(5);

	    homepage.clickOnPIMTab();

	    Assert.assertTrue(homepage.PIMTabVisible(), "PIM");

	    homepage.employeeSearch("Tushar");

	    String emp_id = "2";

	    Map<String, String> employeeDetails =
	            DBConnection.getEmployeeDetails(emp_id);

	    String emplfname = employeeDetails.get("firstName");
	    String emplmname = employeeDetails.get("middleName");
	    String empllname = employeeDetails.get("LastName");

	    String empFirstAndMiddleName =
	            (emplfname + " " + emplmname).trim();

	    System.out.println("Database First Name: " + emplfname);
	    System.out.println("Database Middle Name: " + emplmname);
	    System.out.println("Expected Name: " + empFirstAndMiddleName);

	    Assert.assertTrue(
	            homepage.verifyEmployeeFirstAndMiddleName(empFirstAndMiddleName),
	            "First and middle name not matching"
	    );
	}*/
	
	
	
	@Test
	public void verifyAdminTabTest()
	{
		loginpage.login("Admin", "Myproject@123");
		staticWait(5);
		homepage.clickonAdminTab();
		staticWait(10);
		
		Assert.assertTrue(homepage.PIMTabVisible(),"PIM");
		
	}
	

	
	
	
	
}
