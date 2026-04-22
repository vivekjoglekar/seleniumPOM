package com.vivek.util;

import java.io.File;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtil {

    // Global report object
    public static ExtentReports extent;

    // ThreadLocal for parallel execution
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // CREATE REPORT INSTANCE
    public static ExtentReports getReportInstance() {

        if (extent == null) {

            // Create Reports folder
            String dir = System.getProperty("user.dir") + "/Reports/";
            new File(dir).mkdirs();

            String path = dir + "ExtentReport.html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            reporter.config().setReportName("Automation Report - Vivek");
            reporter.config().setDocumentTitle("Test Results");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Tester", "Vivek");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }

        return extent;
    }

    // CREATE TEST
    public static void createtest(String testName) {
        test.set(getReportInstance().createTest(testName));
    }

    // GET CURRENT TEST
    public static ExtentTest getTest() {
        if (test.get() == null) {
            throw new RuntimeException("ExtentTest is NULL. Listener not working properly.");
        }
        return test.get();
    }

    // LOG METHODS
    public static void info(String message) {
        getTest().info(message);
    }

    public static void pass(String message) {
        getTest().pass(message);
    }

    public static void fail(String message) {
        getTest().fail(message);
    }

    public static void addScreenshots(String path) {
        try {
            getTest().addScreenCaptureFromPath(path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VERY IMPORTANT
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}