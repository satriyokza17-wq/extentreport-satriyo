package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.saucedemo.reports.ExtentManager;
import com.saucedemo.tests.BaseTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static ThreadLocal<ExtentTest> extentTestThreadLocal = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        // Initialize ExtentReports
        ExtentManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();
        if (description == null) {
            description = "";
        }
        // Append class name to distinguish tests
        String className = result.getTestClass().getRealClass().getSimpleName();
        ExtentTest test = ExtentManager.getInstance().createTest(className + " - " + testName, description);
        extentTestThreadLocal.set(test);
        test.log(Status.INFO, "Started test: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = extentTestThreadLocal.get();
        if (test != null) {
            test.log(Status.PASS, "Test Passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = extentTestThreadLocal.get();
        if (test != null) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            Object testClassInstance = result.getInstance();
            if (testClassInstance instanceof BaseTest) {
                String screenshotPath = ((BaseTest) testClassInstance).takeScreenshot(result.getMethod().getMethodName());
                if (screenshotPath != null) {
                    test.fail("Screenshot on failure:", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = extentTestThreadLocal.get();
        if (test != null) {
            test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getInstance().flush();
    }
}
