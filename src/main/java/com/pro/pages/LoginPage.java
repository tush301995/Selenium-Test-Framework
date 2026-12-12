package com.pro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.pro.actiondriver.ActionDriver;

public class LoginPage {

	
	
	private ActionDriver actiondri;
	
	
	private By userNameField = By.name("username");
	private By passwordField =By.cssSelector("input[type='password']");
	private By loginButton =By.xpath("//button[normalize-space()='Login']");
	private By errorMessage=By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
	
	
	public LoginPage(WebDriver driver)
	{
		this.actiondri= new ActionDriver(driver);
		 
	}
	
	
	//method to perform login
	public void login(String userName, String password)
	{
		actiondri.enterText(userNameField, userName);
		actiondri.enterText(passwordField, password);
		actiondri.click(loginButton);
	}
	
	//method to perform error check message
	public boolean isErrordisplayed()
	{
		return actiondri.isDisplayed(errorMessage);
	}
	
	public String getError()
	{
		return actiondri.getText(errorMessage);
	}
	
	 public boolean verifyErrorMessage(String expectedError) {
	        return actiondri.comparetwotext(
	                errorMessage, expectedError);
	    }
	
}
