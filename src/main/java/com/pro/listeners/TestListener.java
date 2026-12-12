
package com.pro.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;

import com.pro.utilities.ScreenshotUtil;

import java.lang.reflect.Field;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("========== TEST FAILURE ==========");
        System.out.println("Failed Test: " + result.getName());

        try {
            Object testInstance = result.getInstance();

            WebDriver driver = null;

            Class<?> clazz = testInstance.getClass();

            while (clazz != null) {

                try {
                    Field field = clazz.getDeclaredField("driver");
                    field.setAccessible(true);

                    driver = (WebDriver) field.get(testInstance);
                    break;

                } catch (NoSuchFieldException e) {
                    clazz = clazz.getSuperclass();
                }
            }

            if (driver == null) {
                System.out.println("ERROR: WebDriver is NULL!");
                return;
            }

            System.out.println("WebDriver found successfully!");

            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(
                            driver,
                            result.getName()
                    );

            System.out.println("Screenshot Path: " + screenshotPath);

        } catch (Exception e) {
            System.out.println("Screenshot capture failed!");
            e.printStackTrace();
        }
    }
}
