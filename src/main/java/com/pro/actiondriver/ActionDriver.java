	package com.pro.actiondriver;
	
	import java.time.Duration;
	import java.util.Properties;
	
	import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.ui.ExpectedCondition;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	
	import com.pro.base.BaseClass;
import com.pro.utilities.ExtentManager;
	
	public class ActionDriver {
		 protected WebDriver driver;
		    protected Properties prop;

		    private WebDriverWait wait;

		    public ActionDriver(WebDriver driver) {

		        this.driver = driver;

		        int explicitWait = Integer.parseInt(
		            BaseClass.getProp().getProperty("explicitwait")
		        );

		        this.wait = new WebDriverWait(
		            driver,
		            Duration.ofSeconds(explicitWait)
		        );
		    }

		    // Click element
		    public void click(By by) {

		        WebElement element = wait.until(
		            ExpectedConditions.elementToBeClickable(by)
		        );

		        element.click();
		    }
		    
		 // Enter text
		    public void enterSingleText(By by,String value) {
		        WebElement element = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(by)
		        );

		        element.clear();
		        element.sendKeys(value);
		    }

		    // Enter text
		    public void enterText(By by, String value) {

		        WebElement element = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(by)
		        );

		        element.clear();
		        element.sendKeys(value);
		    }

		    // Compare two texts
		    
		    
		 // Compare two texts
		 // Compare two texts
		  /*  public boolean comparetwotext(By by, String expectedString) {

		        WebElement element = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(by)
		        );

		        String actualText = element.getText().trim();
		        expectedString = expectedString.trim();

		        System.out.println("========== TEXT COMPARISON ==========");
		        System.out.println("Expected Text from DB: [" + expectedString + "]");
		        System.out.println("Actual Text from UI:   [" + actualText + "]");
		        System.out.println("=====================================");

		        return expectedString.equalsIgnoreCase(actualText);
		    }*/
		    
		    
		    
		    public boolean comparetwotext(By by, String expectedString) {

		        WebElement element = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(by)
		        );

		        String actualText = element.getText();

		        return expectedString.equals(actualText);
		    }

		    // Check element visibility
		    public boolean isDisplayed(By by) {

		        try {

		            WebElement element = wait.until(
		                ExpectedConditions.visibilityOfElementLocated(by)
		            );

		            return element.isDisplayed();

		        } catch (org.openqa.selenium.TimeoutException e) {

		            return false;
		        }
		    }

		    // Get text
		    public String getText(By by) {

		        WebElement element = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(by)
		        );

		        return element.getText();
		    }

		    // Wait until clickable
		    public void waitForElementtobeclick(By by) {

		        wait.until(
		            ExpectedConditions.elementToBeClickable(by)
		        );
		    }

		 // Scroll to an element -- Added a semicolon ; at the end of the script string
		    public void scrollToElement(By by) {
		        try {
		           // applyBorder(by, "green");
		            JavascriptExecutor js = (JavascriptExecutor) driver;
		            WebElement element = driver.findElement(by);
		            js.executeScript("arguments[0].scrollIntoView(true);", element);
		        } catch (Exception e) {
		           // applyBorder(by, "red");
		           // Logger.error("Unable to locate element:" + e.getMessage());
		        }
		    }
		    
		 // Method to compare Two text -- changed the return type
		    public boolean compareText(By by, String expectedText) {
		        try {
		            waitForElementToBeVisible(by);
		            String actualText = driver.findElement(by).getText();

		            if (expectedText.equals(actualText)) {
		               // applyBorder(by, "green");
		             //   Logger.info("Texts are Matching:" + actualText + " equals " + expectedText);
		               // ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare Text", "");
		                return true;
		            } else {
		                //applyBorder(by, "red");
		              //  Logger.error("Texts are not Matching:" + actualText + " not equals " + expectedText);
		               // ExtentManager.logFailure(BaseClass.getDriver(), "Text Comparison Failed!", "");
		                return false;
		            }
		        } catch (Exception e) {
		           // applyBorder(by, "red");
		            //Logger.error("Unable to compare Texts:" + e.getMessage());
		        }
				return false;
		    }
		    
		    // Wait until visible
		    public void waitForElementToBeVisible(By by) {

		        wait.until(
		            ExpectedConditions.visibilityOfElementLocated(by)
		        );
		    }
		}