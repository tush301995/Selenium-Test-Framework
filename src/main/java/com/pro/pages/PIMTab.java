package com.pro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.pro.actiondriver.ActionDriver;

public class PIMTab {

	private ActionDriver actiondri;
	
	private By Add =By.xpath("//button[normalize-space()='Add']");
	private By FirstName =By.xpath("//input[@placeholder='First Name']");
	private By MiddleName =By.xpath("//input[@placeholder='Middle Name']");
	private By LastName =By.xpath("//input[@placeholder='Last Name']");
	private By Submit =By.xpath("//button[normalize-space()='Save']");

	
	
	public PIMTab(WebDriver driver)
	{
		this.actiondri= new ActionDriver(driver);
		 
	}
	
	public void newCustomerCreate()
	{
		actiondri.click(Add);
		actiondri.enterText(FirstName,"Asdf789456");
		actiondri.enterText(MiddleName,"Test");
		actiondri.enterText(LastName,"Tester");
		actiondri.click(Submit);
		
	}
	
}
