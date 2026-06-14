package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

    public static ExtentReports GenrateReport() {

        String path = System.getProperty("user.dir")
                + "/reports/index.html";

        ExtentSparkReporter reporter =
                new ExtentSparkReporter(path);

        reporter.config().setReportName("Anand Automation Report");
        reporter.config().setDocumentTitle("Selenium Test Results");

        ExtentReports   extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Anand");
        extent.setSystemInfo("Framework", "Selenium + TestNG");

        return extent;
    }
}
