package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/Feature",
        glue = {"StepDefinitions"},
        plugin = {"pretty","html:target/cucumber-reports"},
        tags = "@Regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
