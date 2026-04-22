
package com.vivek.util;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.vivek.testbase.BaseClass;

public class ExtentListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentReportUtil.getReportInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentReportUtil.createtest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportUtil.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportUtil.fail("Test Failed: " + result.getThrowable());

        String path = ScreenshotUtil.capture(
                result.getMethod().getMethodName(),
                BaseClass.getDriver()
        );

        ExtentReportUtil.addScreenshots(path);
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportUtil.flushReport();
    }
}