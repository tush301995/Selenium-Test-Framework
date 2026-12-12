
package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import com.pro.utilities.ExtentManager;

public class ExtentListener implements ITestListener, ISuiteListener {

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                ExtentManager.getInstance().createTest(
                        result.getMethod().getMethodName());

        extentTest.assignCategory(
                result.getTestClass().getName());

        test.set(extentTest);

        extentTest.log(Status.INFO, "Test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest != null) {
            extentTest.log(Status.PASS, "Test passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest == null) {
            System.out.println("ExtentTest is NULL!");
            return;
        }

        extentTest.log(
                Status.FAIL,
                "Test failed: " + result.getName());

        if (result.getThrowable() != null) {
            extentTest.fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest != null) {

            extentTest.log(Status.SKIP, "Test skipped");

            if (result.getThrowable() != null) {
                extentTest.skip(result.getThrowable());
            }
        }
    }

    @Override
    public void onFinish(ISuite suite) {

        ExtentManager.getInstance().flush();
        test.remove();
    }

    public static ExtentTest getTest() {
        return test.get();
    }
}
