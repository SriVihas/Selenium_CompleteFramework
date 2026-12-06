package com.hybrid.utils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class TestListener implements ITestListener{
    private static final ExtentReports extent = ExtentReportManager.getInstance();
    private static final ThreadLocal<ExtentTest> testThread=new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        String testTitle = (description != null && !description.isEmpty()) ? description : methodName;
        ExtentTest test = extent.createTest(testTitle);
        // Auto-tag tests as UI or API based on their package name!
        String className = result.getTestClass().getName();
        if (className.contains(".ui.")) {
            test.assignCategory("UI Automation (Selenium)");
        } else if (className.contains(".api.")) {
            test.assignCategory("API Automation (Rest Assured)");
        }
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().log(Status.PASS, "Test Passed Successfully");
    }
    @Override
    public void onTestFailure(ITestResult result) {
        testThread.get().log(Status.FAIL, "Test Failed");
        testThread.get().fail(result.getThrowable());
        WebDriver driver = DriverManager.getDriver();
        if(driver!=null){
            String scrnshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
            testThread.get().addScreenCaptureFromBase64String(scrnshot,"Failure screenshot");
        }
    }
    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().log(Status.SKIP, "Test Skipped");
        if (result.getThrowable() != null) {
            testThread.get().skip(result.getThrowable());
        }
    }
    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }

}
