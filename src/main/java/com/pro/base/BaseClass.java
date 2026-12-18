
package com.pro.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;

public class BaseClass {

    public static Properties prop;
    public WebDriver driver;

    // Load configuration file
    @BeforeSuite
    public void loadconfig() throws IOException {

        prop = new Properties();

        try (FileInputStream fis = new FileInputStream(
                "src/main/resources/config.properties")) {

            prop.load(fis);
        }

        System.out.println("Configuration loaded successfully");
    }

    // Setup browser before every test
    @BeforeMethod
    @Parameters("browser")
    public void setup(@Optional("chrome") String browser)
            throws IOException {

        System.out.println("Setting up webdriver");

        launchBrowser(browser);
        configureBrowser();
        staticWait(2);
    }

    // Launch browser using Local or Selenium Grid
    private void launchBrowser(String browser) throws IOException {

        boolean seleniumGrid = Boolean.parseBoolean(
                prop.getProperty("seleniumGrid", "false"));

        String gridURL = prop.getProperty("gridURL");

        if (seleniumGrid &&
                (gridURL == null || gridURL.trim().isEmpty())) {

            throw new IllegalArgumentException(
                    "Grid URL is missing in config.properties");
        }

        URL remoteURL = seleniumGrid ? new URL(gridURL) : null;

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();

            if (seleniumGrid) {
                driver = new RemoteWebDriver(remoteURL, options);
            } else {
                driver = new ChromeDriver(options);
            }

        } else if (browser.equalsIgnoreCase("firefox")) {

            FirefoxOptions options = new FirefoxOptions();

            if (seleniumGrid) {
                driver = new RemoteWebDriver(remoteURL, options);
            } else {
                driver = new FirefoxDriver(options);
            }

        } else if (browser.equalsIgnoreCase("edge")) {

            EdgeOptions options = new EdgeOptions();

            if (seleniumGrid) {
                driver = new RemoteWebDriver(remoteURL, options);
            } else {
                driver = new EdgeDriver(options);
            }

        } else {

            throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        }

        System.out.println("Browser launched: " + browser);
        System.out.println("Selenium Grid Enabled: " + seleniumGrid);
    }

    // Configure browser
    private void configureBrowser() {

        int implicitwait = Integer.parseInt(
                prop.getProperty("implicitwait"));

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(implicitwait));

        driver.manage().window().maximize();

        driver.get(prop.getProperty("url"));

        System.out.println("Application URL opened successfully");
    }

    // Get WebDriver
    public WebDriver getDriver() {
        return driver;
    }

    // Set WebDriver
    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    // Static wait
    public void staticWait(int seconds) {

        LockSupport.parkNanos(
                TimeUnit.SECONDS.toNanos(seconds));
    }

    // Close browser after every test
    @AfterMethod
    public void teardown() {

        if (driver != null) {

            driver.quit();
            driver = null;

            System.out.println("Browser closed successfully");
        }
    }

    // Get properties
    public static Properties getProp() {
        return prop;
    }
}
