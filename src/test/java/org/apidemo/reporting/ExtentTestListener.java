package org.apidemo.reporting;

import com.aventstack.extentreports.Status;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

public class ExtentTestListener implements ITestListener, ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        ExtentReportManager.getReporter();
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentReportManager.flushReports();
    }

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.getReporter();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        String testName = result.getTestClass().getRealClass().getSimpleName() + "." + result.getMethod().getMethodName();
        ExtentTestManager.startTest(testName, description);

        Object[] parameters = result.getParameters();
        if (parameters != null && parameters.length > 0) {
            String parameterSummary = Arrays.stream(parameters)
                    .filter(Objects::nonNull)
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));
            if (!parameterSummary.isEmpty()) {
                ExtentTestManager.getTest().info("Data set: " + parameterSummary);
            }
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "Test passed");
        ExtentTestManager.unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            ExtentTestManager.getTest().log(Status.FAIL, throwable.getMessage());
            ExtentTestManager.getTest().fail(asStackTrace(throwable));
        } else {
            ExtentTestManager.getTest().log(Status.FAIL, "Test failed");
        }
        ExtentTestManager.unload();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Throwable throwable = result.getThrowable();
        String reason = throwable == null ? "Test skipped" : throwable.getMessage();
        ExtentTestManager.getTest().log(Status.SKIP, reason);
        ExtentTestManager.unload();
    }

    private String asStackTrace(Throwable throwable) {
        StringWriter stringWriter = new StringWriter();
        throwable.printStackTrace(new PrintWriter(stringWriter));
        return "<pre>" + stringWriter + "</pre>";
    }
}
