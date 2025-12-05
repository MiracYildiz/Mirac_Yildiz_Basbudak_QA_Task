package utility;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ReportManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        if (description == null || description.isEmpty()) {
            description = "Test: " + testName;
        }
        ReportManager.createTest(testName, description);
        ReportManager.getTest().log(Status.INFO, "Test started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = ReportManager.getTest();
        if (test != null) {
            test.log(Status.PASS, "Test passed: " + result.getMethod().getMethodName());
            
            // Add screenshot on success if driver is available
            Object testInstance = result.getInstance();
            try {
                java.lang.reflect.Field driverField = testInstance.getClass().getDeclaredField("driver");
                driverField.setAccessible(true);
                org.openqa.selenium.WebDriver driver = (org.openqa.selenium.WebDriver) driverField.get(testInstance);
                if (driver != null) {
                    ReportManager.addScreenshot(driver, "Success Screenshot");
                }
            } catch (Exception e) {
                // Screenshot capture is optional, continue if it fails
            }
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ReportManager.getTest();
        if (test != null) {
            test.log(Status.FAIL, "Test failed: " + result.getMethod().getMethodName());
            test.log(Status.FAIL, "Error: " + result.getThrowable().getMessage());
            
            // Add screenshot on failure
            Object testInstance = result.getInstance();
            try {
                java.lang.reflect.Field driverField = testInstance.getClass().getDeclaredField("driver");
                driverField.setAccessible(true);
                org.openqa.selenium.WebDriver driver = (org.openqa.selenium.WebDriver) driverField.get(testInstance);
                if (driver != null) {
                    ReportManager.addScreenshot(driver, "Failure Screenshot");
                }
            } catch (Exception e) {
                test.log(Status.WARNING, "Could not capture screenshot: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = ReportManager.getTest();
        if (test != null) {
            test.log(Status.SKIP, "Test skipped: " + result.getMethod().getMethodName());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ReportManager.flush();
    }
}

