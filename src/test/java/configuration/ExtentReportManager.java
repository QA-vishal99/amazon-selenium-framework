package configuration;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports createInstance() {

        if (extent == null) {

            String reportPath = System.getProperty("user.dir")
                    + "/test-output/ExtentReport.html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle(
                    "Amazon Test Automation Report");

            sparkReporter.config().setReportName(
                    "Amazon Functional Testing Results");

            sparkReporter.config().setTheme(Theme.DARK);

            // Embed report assets instead of loading external CDN resources
            sparkReporter.config().setOfflineMode(true);

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Application", "Amazon Web App");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Operating System",
                    System.getProperty("os.name"));
            extent.setSystemInfo("User",
                    System.getProperty("user.name"));
        }

        return extent;
    }
}
