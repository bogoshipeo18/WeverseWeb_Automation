package testRunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src//test//resources//features", glue = {"stepDefinition", "Hooks"},
plugin = {"pretty","html:target/Cucumber_Reports/report.html"})
public class testRunner extends AbstractTestNGCucumberTests{


}
