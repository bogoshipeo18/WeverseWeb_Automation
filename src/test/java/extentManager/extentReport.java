package extentManager;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentReport {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/Extent_Reports/Weverse.html");
            spark.config().setDocumentTitle("Weverse Automation");
            spark.config().setReportName("Weverse Test Execution");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}
