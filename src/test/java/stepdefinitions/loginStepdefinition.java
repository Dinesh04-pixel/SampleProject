package stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.Driverfactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Loginpages;

public class loginStepdefinition {
	private WebDriver driver;
	private Loginpages loginpages;

	@Given("user is on login page")
	public void user_is_on_login_page() {
		driver = Driverfactory.getDriver();
		driver.get("https://www.saucedemo.com/");
		loginpages = new Loginpages(driver);
	}

	@When("user enters valid credentials")
	public void user_enters_valid_credentials() {
		loginpages.enterUsername("standard_user");
		loginpages.enterPassword("secret_sauce");
	}

	@And("user clicks the login button")
	public void user_clicks_the_login_button() {
		loginpages.clickLogin();
	}

	@Then("user should see inventory page")
	public void user_should_see_inventory_page() {
		Assert.assertTrue(loginpages.checkProduct());
	}

	@Then("user redirect to login page")
	public void user_redirect_to_login_page() {
		loginpages.clickLogout();
		driver.getCurrentUrl();
		Assert.assertTrue(loginpages.getHomeUrl().contains("saucedemo"));
	}
	
	@When("I entered invalid {string} and {string}")
	public void I_entered_invalid_and(String username, String password) {
		loginpages.login(username, password);
	}
	
	@Then("I see the error message indicating {string}")
	public void user_redirect_to_login_page(String string) {
		Assert.assertEquals(driver.findElement(By.xpath("//h3[contains(text(),'Epic sadface')]")).isDisplayed(), true);
	}
}
