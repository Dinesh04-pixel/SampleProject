package hooks;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import factory.Driverfactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtil;

public class Hooks {
	@Before
	public void setup() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Driverfactory.setDriver(driver);
		System.out.println("HOOK IS RUNNING");
	}
	
	@After
	public void tearDown(Scenario scenario) {
		if(scenario.isFailed()) {
			ScreenshotUtil.capture(Driverfactory.getDriver(), scenario.getName());
		}
		Driverfactory.quitDriver();
	}
}
