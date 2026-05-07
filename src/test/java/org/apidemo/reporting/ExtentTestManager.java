package org.apidemo.reporting;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestManager {
    private static final ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();

    private ExtentTestManager() {
    }

    public static synchronized ExtentTest startTest(String testName, String description) {
        ExtentTest test = ExtentReportManager.getReporter().createTest(testName);
        if (description != null && !description.trim().isEmpty()) {
            test.assignCategory(description);
        }
        EXTENT_TEST.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return EXTENT_TEST.get();
    }

    public static void unload() {
        EXTENT_TEST.remove();
    }
}
