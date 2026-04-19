package base;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import reports.ExtentManager;

public class BaseTest {

    @BeforeSuite
    public void start() {
        ExtentManager.setup();
    }

    @AfterSuite
    public void end() {
        ExtentManager.extent.flush();
    }
}