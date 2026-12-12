package com.pro.utilities;



import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {
    }

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "src/test/resources/ExtentReport/ExtentReport.html");

            spark.config().setDocumentTitle(
                    "Automation Test Report");
            spark.config().setReportName(
                    "Selenium Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo(
                    "Operating System",
                    System.getProperty("os.name"));
            extent.setSystemInfo(
                    "Java Version",
                    System.getProperty("java.version"));
            extent.setSystemInfo(
                    "Tester", "QA Automation");
            extent.setSystemInfo(
                    "Framework", "Selenium + TestNG");
            
            
        }

        return extent;
    }
    
    
}
