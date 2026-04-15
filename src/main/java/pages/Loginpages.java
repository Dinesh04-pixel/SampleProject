package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpages {
	private WebDriver driver;

	private By usernameInput = By.id("user-name");
	private By passwordInputBy = By.id("password");
	private By loginBtn = By.id("login-button");
	private By productPage = By.xpath("//span[text()='Products']");
	private By openMenu = By.xpath("//button[text()='Open Menu']");
	private By logoutBtn = By.xpath("//a[text()='Logout']");

	public Loginpages(WebDriver driver) {
		this.driver = driver;

	}

	public void enterUsername(String user) {
		WebElement userInput = driver.findElement(usernameInput);
		userInput.sendKeys(user);
	}

	public void enterPassword(String pass) {
		WebElement passInput = driver.findElement(passwordInputBy);
		passInput.sendKeys(pass);
	}

	public void clickLogin() {
		WebElement loginButton = driver.findElement(loginBtn);
		loginButton.click();
	}

	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
	}

	public boolean checkProduct() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(productPage));
		return driver.findElement(productPage).isDisplayed();
	}

	public void clickLogout() {
		driver.findElement(openMenu).click();
		driver.findElement(logoutBtn).click();
	}

	public String getHomeUrl() {
		String homePageUrl = driver.getCurrentUrl();
		return homePageUrl;
	}
}
