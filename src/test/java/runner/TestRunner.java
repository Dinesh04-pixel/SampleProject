package runner;

import org.junit.runner.RunWith;
import org.testng.annotations.DataProvider;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features", glue = {"stepdefinitions","hooks"}, plugin = { "pretty",
		"html:target/cucumber-reports.html","json:target/cucumber.json"}, dryRun = false, monochrome = true,
		tags = ""
		
		)
public class TestRunner extends AbstractTestNGCucumberTests {
@Override
@DataProvider(parallel = true)
public Object[][] scenarios(){
	return super.scenarios();
}

}
