package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features",
        glue = {"stepDefinitions"},
        plugin = {"json:target/cucumber.json", "pretty",
                "html:target/cucumber-reports.html"},
        tags = "@RegisterFlow",
        monochrome = false, // display the console output in a proper readable format
        dryRun = false, // to check the the mapping is proper between feature file and step def file
        stepNotifications = true //enable step notifications
)
public class Runner {

}
