package reports;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    public static ExtentReports extent; // ❗ remove initialization
    public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports setup() {

        if (extent == null) {

            File dir = new File("reports");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss")
                    .format(new Date());

            ExtentSparkReporter spark = new ExtentSparkReporter(
                    "reports/extent-" + timestamp + ".html"
            );

            extent = new ExtentReports();
            extent.attachReporter(spark);

            System.out.println("Extent Report initialized: " + timestamp);
        }

        return extent;
    }
}