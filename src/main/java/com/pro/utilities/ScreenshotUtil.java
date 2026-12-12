package com.pro.utilities;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {


public static String captureScreenshot(WebDriver driver, String testName) {

    try {
        String timestamp = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        java.nio.file.Path folder = java.nio.file.Paths.get("screenshots");
        java.nio.file.Files.createDirectories(folder);

        String fileName = testName + "_" + timestamp + ".png";

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        java.nio.file.Path destination = folder.resolve(fileName);

        java.nio.file.Files.copy(source.toPath(), destination);

        String absolutePath = destination.toAbsolutePath().toString();

        System.out.println("Screenshot saved: " + absolutePath);

        return absolutePath;

    } catch (Exception e) {
        System.out.println("Screenshot capture failed!");
        e.printStackTrace();
        return null;
    }
}

}
