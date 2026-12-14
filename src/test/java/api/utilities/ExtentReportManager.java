package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter; // Controls the UI, theme, and file location of the HTML report
    public ExtentReports extent;              // Populates common system/environment metadata in the report
    public ExtentTest test;                   // Creates test entries and logs pass/fail/skip statuses

    String repName;

    // Runs once before any test in the suite starts
    @Override
    public void onStart(ITestContext testContext) {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // Generate timestamp for unique report names
        repName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); // Save report inside the project's 'reports' folder

        sparkReporter.config().setDocumentTitle("RestAssuredAutomationProject"); // Browser tab title
        sparkReporter.config().setReportName("Pet Store Users API");             // Header name displayed inside the report
        sparkReporter.config().setTheme(Theme.DARK);                             // Set report UI to dark theme

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter); // Link the Spark UI reporter to ExtentReports

        // Attach environment & user details to the report dashboard
        extent.setSystemInfo("Application", "Pet Store Users API");
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("user", "pavan");
    }

    // Runs automatically whenever a @Test method passes
    @Override
    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getName());                // Create a new entry in the report using the test method name
        test.assignCategory(result.getMethod().getGroups());       // Tag the test with its TestNG group (if any)
        test.createNode(result.getName());                         // Create a sub-node for the test execution
        test.log(Status.PASS, "Test Passed");                      // Log status as PASS
    }

    // Runs automatically whenever a @Test method fails
    @Override
    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getName());                // Create a new entry using the failed test method name
        test.createNode(result.getName());                         // Create a sub-node for the failed test
        test.assignCategory(result.getMethod().getGroups());       // Tag with TestNG group
        test.log(Status.FAIL, "Test Failed");                      // Log status as FAIL
        test.log(Status.FAIL, result.getThrowable().getMessage()); // Log the exact exception/assertion failure message
    }

    // Runs automatically whenever a @Test method is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getName());                // Create a new entry using the skipped test method name
        test.createNode(result.getName());                         // Create a sub-node for the skipped test
        test.assignCategory(result.getMethod().getGroups());       // Tag with TestNG group
        test.log(Status.SKIP, "Test Skipped");                     // Log status as SKIP
        if (result.getThrowable() != null) {                       // Prevent NullPointerException if skipped without an exception
            test.log(Status.SKIP, result.getThrowable().getMessage());
        }
    }

    // Runs once after all tests in the suite finish
    @Override
    public void onFinish(ITestContext testContext) {
        extent.flush(); // Mandatory: writes all buffered logs and generates the final HTML file
    }
}

