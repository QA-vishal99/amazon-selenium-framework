package configuration;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.BaseTest;

public class TestListener implements ITestListener {

    private static ExtentReports extent =
            ExtentReportManager.createInstance();

    private static ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test execution started");
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test =
                extent.createTest(result.getMethod().getMethodName());

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = extentTest.get();

        test.log(Status.PASS, "Test Passed");

        attachScreenshot(test, result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = extentTest.get();

        test.log(Status.FAIL, "Test Failed");
        test.log(Status.FAIL, result.getThrowable());

        attachScreenshot(test, result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = extentTest.get();

        if (test != null) {
            test.log(Status.SKIP, "Test Skipped");
        }
    }

    private void attachScreenshot(
            ExtentTest test, ITestResult result) {

        try {
            String screenshotPath =
                    BaseTest.captureScreenshot(
                            result.getMethod().getMethodName());

            test.addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            test.log(Status.INFO,
                    "Screenshot attachment failed: "
                    + e.getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        if (extent != null) {
            extent.flush();
        }

        extentTest.remove();

        System.out.println("Extent report generated");
    }
}
