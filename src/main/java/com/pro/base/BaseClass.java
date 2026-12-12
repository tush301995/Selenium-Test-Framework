package com.pro.base;

import java.io.FileInputStream;
import io.opentelemetry.api.logs.Logger;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.pro.utilities.ExtentManager;
import com.pro.utilities.LggerManager;
import org.apache.logging.log4j.LogManager;

import io.opentelemetry.api.logs.Logger;

import org.testng.annotations.AfterMethod;
import org.apache.hc.core5.util.Timeout;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.GeckoDriverInfo;

public class BaseClass {

	
	public static Properties prop;
	public WebDriver driver;
	//public static final Logger logger= LggerManager.getlogger(BaseClass.class);
	
	@BeforeSuite
	public void loadconfig() throws IOException
	{
		prop=new Properties();
		FileInputStream fis=new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
	//	ExtentManager.getReporter();
	}
	
	
	

	@BeforeMethod
	public void setup() throws IOException
	{
		//Load configuration file
		System.out.println("Setting up webdriver");
		launchBrowser();
		configureBrowser();
		staticWait(2);
		
	}
	
	
	/*
	public void launchBrowser()
	{
		String browser =prop.getProperty("browser");
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();	
		}
		else
		{
			throw new IllegalArgumentException("Browser not supported"+browser);
			
		}
		
		
	}*/
	
	private void configureBrowser()
	{

		//Implicat wait
		int implicitwait= Integer.parseInt(prop.getProperty("implicitwait"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitwait));
		
		//maximize driver Navigate to url
		try {
			driver.get(prop.getProperty("url"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//logger.info("Config is loading");
	}
	
	

	
	private void launchBrowser()
	{
	    String browser = prop.getProperty("browser");

	    if(browser.equalsIgnoreCase("chrome"))
	    {
	        driver = new ChromeDriver();
	    }
	    else if(browser.equalsIgnoreCase("firefox"))
	    {
	        driver = new FirefoxDriver();
	    }
	    else if(browser.equalsIgnoreCase("edge"))
	    {
	        driver = new EdgeDriver();
	    }
	    else
	    {
	        throw new IllegalArgumentException("Unsupported browser: " + browser);
	    }

	    System.out.println("Browser launched: " + driver);
	}
	
	public WebDriver getDriver()
	{
		return driver;
	}
	public void setDriver(WebDriver driver)
	{
		this.driver=driver; 
	}
	
	public void staticWait(int seconds)
	{
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
	
	@AfterMethod
	public void teardown()
	{
		if(driver!=null)
		{
			driver.quit();
		}
	}







	public static Properties getProp() {
		// TODO Auto-generated method stub
		return prop;
	}
	
}
