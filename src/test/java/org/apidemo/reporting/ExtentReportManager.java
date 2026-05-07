package org.apidemo.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apidemo.exceptions.FrameworkException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ExtentReportManager {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private static ExtentReports extentReports;
    private static String reportPath;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getReporter() {
        if (extentReports == null) {
            reportPath = createReportPath();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("API Demo Automation Report");
            sparkReporter.config().setReportName("API Regression");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Framework", "Playwright API + TestNG");
            extentReports.setSystemInfo("Environment", System.getProperty("reqres.environment", "default"));
        }
        return extentReports;
    }

    public static synchronized void flushReports() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    public static String getReportPath() {
        return reportPath;
    }

    private static String createReportPath() {
        try {
            Path reportDirectory = Paths.get("target", "extent-report");
            Files.createDirectories(reportDirectory);
            return reportDirectory.resolve("ExtentReport_" + LocalDateTime.now().format(FORMATTER) + ".html").toString();
        } catch (IOException exception) {
            throw new FrameworkException("Failed to create Extent report directory", exception);
        }
    }
}
