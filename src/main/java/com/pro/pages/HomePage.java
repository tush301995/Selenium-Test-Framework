package com.pro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.pro.actiondriver.ActionDriver;

public class HomePage {

	private ActionDriver actiondri;
	
			private By adminTab =By.xpath("//span[normalize-space()='PIM']");
			private By UserIdbutton =By.cssSelector(".oxd-icon.bi-caret-down-fill.oxd-userdropdown-icon");
			private By LogoutButton =By.xpath("//a[text()='Logout']");
			private By Logo =By.xpath("//div[@class='oxd-brand-banner']//img");
			private By PIMTitle= By.xpath("//h6[normalize-space()='PIM']");
			private By pimTab = By.xpath("//span[text()='PIM']");
			
			private By emplFirstAndMiddleName = By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/input[1]");
			private By emplLastName = By.xpath("//div[@class='oxd-table-card']/div/div[4]");
			private By employeeSearch = By.xpath("//label[text()='Employee Name']/following::input[1]");
			private By searchButton = By.xpath("//button[normalize-space()='Search']");
			
			public HomePage(WebDriver driver)
			{
				this.actiondri= new ActionDriver(driver);
				 
			}
			
			public boolean PIMTabVisible()
			{
				return actiondri.isDisplayed(PIMTitle);
			}
			
			public boolean HRMLogovisible()
			{
				return 
						actiondri.isDisplayed(Logo);
			}
	
			public void clickonLogout()
			{
				actiondri.click(UserIdbutton);
				actiondri.click(LogoutButton);
			}
			
			//Method to Navigate to PIM tab
			public void clickOnPIMTab() {
			    actiondri.click(pimTab);
			}

			public boolean verifyEmployeeFirstAndMiddleName(String empfandmname) {
			    return actiondri.compareText(emplFirstAndMiddleName, empfandmname);
			}
			
			public boolean verifyEmployeeLastName(String emplname) {
			    return actiondri.compareText(emplLastName, emplname);
			}

			
			/*
			//Employee Search
			public void employeeSearch(String value) {
				actiondri.enterText(employeeSearch, value);
				actiondri.click(searchButton);
				actiondri.scrollToElement(emplFirstAndMiddleName);
			}
			*/
			
			public void employeeSearch(String value) {
			    actiondri.enterText(employeeSearch, value);
			    actiondri.click(searchButton);
			    actiondri.scrollToElement(emplFirstAndMiddleName);
			}
			public void clickonAdminTab()
			{
				actiondri.click(adminTab);
			
			}
			
}
