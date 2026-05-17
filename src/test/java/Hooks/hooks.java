package Hooks;

import io.cucumber.java.*;
import com.aventstack.extentreports.*;
import ScreenShot.capture;          
import extentManager.extentReport;

import java.nio.file.Paths;

public class hooks {

    private static ExtentReports extent = extentReport.getInstance();
    public static ExtentTest test;

    // RUNS BEFORE EVERY SCENARIO
    @Before
    public void beforeScenario(Scenario scenario) {
        test = extent.createTest(scenario.getName());
    }

    // RUNS AFTER EVERY STEP
    @AfterStep
    public void afterStep(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                //test.fail("Step Failed");
                test.fail("Step Failed in Scenario: " + scenario.getName());

                String screenshotName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
                capture.screenShot(screenshotName);

                // ATTACHES SCREENSHOT TO THE EXTENT REPORT
                String screenshotPath = Paths.get("target/ScreenShot", screenshotName + ".png").toString();
                test.addScreenCaptureFromPath(screenshotPath);

            } else {
                //test.pass("Step Passed");
                test.pass("Step Passed in Scenario: " + scenario.getName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // RUNS AFTER EVERY SCENARIO
    @After
    public void afterScenario() {
        extent.flush(); // WRITES EVERYTHING TO THE REPORT
    }
}
