package reports;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {


    public static ExtentReports extent = new ExtentReports();
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports setup() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }
}